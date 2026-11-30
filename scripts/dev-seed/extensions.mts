/**
 * Attributions et drops de démonstration (modules team et drops).
 * Inès : drop en cours et historique du client (c'est ce qu'elle voit dans son application, ADR 0015).
 * Autres abonnés : historique et drops de la semaine du back office.
 * Un drop est inséré en brouillon, ses articles ajoutés, puis il est publié : les déclencheurs de la base
 * refusent tout ajout d'article à un drop déjà publié. Chaque drop n'est créé qu'une fois.
 */
type Ctx = {
  people: any; curation: any; explanations: any; clientDrops: any;
  emit: (sql: string) => void; q: (s: string | null | undefined) => string;
  ids: { product: (id: string) => string; user: (id: string) => string; drop: (k: string) => string; dropItem: (k: string) => string };
};

export default async function extensions(ctx: Ctx): Promise<void> {
  const { people, curation, explanations, clientDrops, emit, q, ids } = ctx;
  const staffName = (id: string | null) => people.STAFF.find((s: any) => s.id === id)?.firstName ?? 'Léa';
  const EXPLANATIONS: Record<string, string> = explanations.EXPLANATIONS;
  const fallback = (pid: string) => EXPLANATIONS[pid] ?? 'Une pièce choisie pour compléter votre garde-robe, dans vos tailles et votre budget.';

  emit('\n-- Attributions aux curateurs');
  for (const c of people.PREMIUM_CUSTOMERS) {
    if (!c.curatorId) continue;
    emit(`insert into curator_assignment (subscriber_id, curator_id, assigned_at, assigned_by)
values (${q(ids.user(c.id))}, ${q(ids.user(c.curatorId))}, now() - interval '${c.createdDaysAgo} days', ${q(ids.user('stf_cedric'))})
on conflict do nothing;`);
  }

  /** Lundi de la semaine (fuseau de Skim) il y a n semaines. */
  const monday = (weeksAgo: number) =>
    `(date_trunc('week', now() at time zone 'Europe/Paris')::date - ${7 * weeksAgo})`;
  /** Publication le lundi à 8 h, jamais dans le futur. */
  const publishedAt = (weeksAgo: number) =>
    `least((${monday(weeksAgo)} + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour')`;

  function drop(subscriber: string, curatorId: string | null, key: string, intro: string,
                items: [string, string][], status: 'PUBLISHED' | 'DRAFT', weeksAgo: number, removed: string[] = []) {
    const dropId = ids.drop(`${subscriber}:${key}`);
    const lines = items.map(([pid, explanation], i) =>
      `    insert into drop_item (id, drop_id, position, product_id, explanation) values (${q(ids.dropItem(`${subscriber}:${key}:${pid}`))}, ${q(dropId)}, ${i + 1}, ${q(ids.product(pid))}, ${q(explanation)});`);
    const publish = status === 'PUBLISHED'
      ? `    update curated_drop set status = 'PUBLISHED', week_of = ${monday(weeksAgo)}, curator_name = ${q(staffName(curatorId))},
           published_by = ${q(ids.user(curatorId ?? 'stf_lea'))}, published_at = ${publishedAt(weeksAgo)}, updated_at = ${publishedAt(weeksAgo)}
     where id = ${q(dropId)};`
      : '';
    const removals = removed.map((pid) =>
      `    insert into drop_item_removal (drop_item_id, removed_at) values (${q(ids.dropItem(`${subscriber}:${key}:${pid}`))}, ${publishedAt(weeksAgo)} + interval '1 day');`);
    emit(`do $$ begin
  if not exists (select 1 from curated_drop where id = ${q(dropId)}) then
    insert into curated_drop (id, subscriber_id, status, intro, version, created_at, updated_at)
    values (${q(dropId)}, ${q(ids.user(subscriber))}, 'DRAFT', ${q(intro)}, 0, ${publishedAt(weeksAgo)} - interval '2 days', ${publishedAt(weeksAgo)});
${lines.join('\n')}
${publish}
${removals.join('\n')}
  end if;
end $$;`);
  }

  emit('\n-- Drops d\'Inès (repris du client) : en cours, puis 3 semaines d\'historique');
  for (const seed of clientDrops.DROPS) {
    drop('usr_demo', 'stf_lea', `client-${seed.id}`, seed.intro, seed.women, 'PUBLISHED', seed.weeksAgo,
      seed.weeksAgo === 0 ? [] : seed.removedInDemo.filter((pid: string) => seed.women.some(([id]: [string]) => id === pid)));
  }

  emit('\n-- Historique des autres abonnés (repris du back office)');
  for (const c of people.PREMIUM_CUSTOMERS) {
    if (c.id === 'usr_demo') continue;
    for (const seed of curation.PAST_DROPS[c.id] ?? []) {
      drop(c.id, c.curatorId, `past-${seed.weeksAgo}`, seed.intro, seed.items.map((pid: string) => [pid, fallback(pid)]),
        'PUBLISHED', seed.weeksAgo, seed.removed);
    }
  }

  emit('\n-- Drops de la semaine : Hugo publié, brouillons de Nora (une explication manque) et de Léonie');
  for (const [subscriber, seed] of Object.entries<any>(curation.WEEK_DROPS)) {
    const customer = people.PREMIUM_CUSTOMERS.find((c: any) => c.id === subscriber);
    const items: [string, string][] = seed.items.map((i: any) => [i.productId, i.explanation ?? fallback(i.productId)]);
    drop(subscriber, customer.curatorId, 'week-0', seed.intro, items, seed.status, 0);
  }
}
