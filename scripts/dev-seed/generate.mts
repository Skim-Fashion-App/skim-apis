/**
 * Génère src/main/resources/db/dev/afterMigrate.sql (données de démonstration du profil dev, ADR 0015)
 * à partir des données des deux fronts, pour que les trois applications racontent la même histoire.
 *
 *   npx --yes tsx@4.21.0 scripts/dev-seed/generate.mts ../skim-mvp ../skim-backoffice-mvp
 *
 * Identifiants : UUID v5 dérivés des identifiants des démos (stables d'une génération à l'autre).
 * Dates : relatives au premier chargement (now() - interval …).
 */
import { createHash } from 'node:crypto';
import { readFileSync, writeFileSync } from 'node:fs';
import { resolve } from 'node:path';
import { pathToFileURL } from 'node:url';

const [clientRepo = '../skim-mvp', backofficeRepo = '../skim-backoffice-mvp'] = process.argv.slice(2);
const load = (repo: string, file: string) => import(pathToFileURL(resolve(repo, file)).href);

const catalogData = await load(clientRepo, 'src/services/mock/seed/catalog.data.ts');
const demo = await load(clientRepo, 'src/services/mock/seed/demo.ts');
const clientDrops = await load(clientRepo, 'src/services/mock/seed/drops.ts');
const people = await load(backofficeRepo, 'src/services/mock/seed/people.ts');
const curation = await load(backofficeRepo, 'src/services/mock/seed/curation.ts');
const explanations = await load(backofficeRepo, 'src/services/mock/seed/explanations.ts');

// ───── Outils ─────

/** Espace de noms des UUID v5 de démonstration (UUID v5 de « https://skim.app/dev-seed » dans l'espace URL). */
const NAMESPACE = uuidv5('https://skim.app/dev-seed', '6ba7b811-9dad-11d1-80b4-00c04fd430c8');

function uuidv5(name: string, namespace: string = NAMESPACE): string {
  const ns = Buffer.from(namespace.replace(/-/g, ''), 'hex');
  const hash = createHash('sha1').update(Buffer.concat([ns, Buffer.from(name, 'utf8')])).digest();
  hash[6] = (hash[6]! & 0x0f) | 0x50;
  hash[8] = (hash[8]! & 0x3f) | 0x80;
  const hex = hash.subarray(0, 16).toString('hex');
  return `${hex.slice(0, 8)}-${hex.slice(8, 12)}-${hex.slice(12, 16)}-${hex.slice(16, 20)}-${hex.slice(20, 32)}`;
}

const q = (s: string | null | undefined) => (s == null ? 'null' : `'${String(s).replace(/'/g, "''")}'`);
const json = (v: unknown) => (v == null ? 'null' : `${q(JSON.stringify(v))}::jsonb`);
const ago = (days: number, minutes = 0) => `now() - interval '${days} days ${minutes} minutes'`;

export const ids = {
  product: (id: string) => uuidv5(`product:${id}`),
  user: (id: string) => uuidv5(`user:${id}`),
  drop: (key: string) => uuidv5(`drop:${key}`),
  dropItem: (key: string) => uuidv5(`drop-item:${key}`),
};

/** Empreinte bcrypt de « skim1234 », mot de passe public des comptes de démonstration (déjà documenté par les fronts). */
const DEMO_PASSWORD_HASH = '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm';

const out: string[] = [];
const emit = (sql: string) => out.push(sql);

emit(`-- Généré par scripts/dev-seed/generate.mts : ne pas modifier à la main.
-- Données de démonstration (profil dev uniquement, ADR 0015). Rejoué à chaque démarrage : idempotent.
`);

// ───── Catalogue ─────

const RETAILER_URLS: Record<string, string> = {
  ASOS: 'https://www.asos.com/fr/',
  ZARA: 'https://www.zara.com/fr/',
  UNIQLO: 'https://www.uniqlo.com/fr/',
};
const TRY_ON = ['TOPS', 'BOTTOMS', 'DRESSES', 'SKIRTS'];
/** Types de pièce : correspondance du back office (forme du visuel), complétée à la main. */
const SHAPE_TO_GARMENT: Record<string, string> = {
  skirt: 'SKIRT', 'skirt-mini': 'SKIRT', dress: 'DRESS', 'dress-long': 'DRESS', shorts: 'SHORTS', tank: 'TANK_TOP', hoodie: 'HOODIE',
};
const MANUAL_GARMENTS: Record<string, string[]> = { z05: ['TURTLENECK'], z16: ['HEELS'], z14: ['SKIRT', 'SHORTS'] };

emit('-- Catalogue : 60 articles (20 par enseigne)');
for (const [id, retailer, brand, name, category, gender, price, sizes, daysAgo, shape] of catalogData.CATALOG) {
  const pid = ids.product(id);
  const published = ago(daysAgo, Number(id.slice(1)));
  emit(`insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values (${q(pid)}, ${q(retailer)}, ${q(id)}, ${q(brand)}, ${q(name)}, ${q(category)}, ${q(gender)}, ${price}, ${q(`/mock/products/${id}.svg`)}, ${q(RETAILER_URLS[retailer])}, ${TRY_ON.includes(category)}, ${published}, ${published}, now())
on conflict (retailer, external_ref) do nothing;`);
  (sizes as string).split(' ').forEach((s, i) => {
    const availability = s.startsWith('-') ? 'UNAVAILABLE' : 'AVAILABLE';
    emit(`insert into product_variant (product_id, position, size, availability, checked_at) values (${q(pid)}, ${i}, ${q(s.replace(/^-/, ''))}, '${availability}', now()) on conflict do nothing;`);
  });
  const garments = MANUAL_GARMENTS[id] ?? (SHAPE_TO_GARMENT[shape] ? [SHAPE_TO_GARMENT[shape]] : []);
  for (const g of garments) emit(`insert into product_garment_type (product_id, garment_type) values (${q(pid)}, '${g}') on conflict do nothing;`);
}

// ───── Comptes et profils ─────

type Profile = Record<string, unknown> & { onboardingStep: number };

function account(id: string, email: string, firstName: string, role: string, plan: string | null, tester: boolean, createdDaysAgo: number, onboarded: boolean) {
  emit(`insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values (${q(ids.user(id))}, ${q(email.toLowerCase())}, ${q(DEMO_PASSWORD_HASH)}, ${q(firstName)}, '${role}', ${q(plan)}, ${tester}, 'fr', ${onboarded}, ${ago(createdDaysAgo)}, now())
on conflict do nothing;`);
}

function profile(id: string, p: Profile) {
  emit(`insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values (${q(ids.user(id))}, ${p.onboardingStep}, ${json(p.morphology)}, ${json(p.sizes)}, ${json(p.dealBreakers)}, ${json(p.tastes)}, ${json(p.lifestyle)}, ${json(p.budget)}, ${json(p.brands)}, now())
on conflict do nothing;`);
}

emit('\n-- Équipe (mot de passe commun : skim1234)');
for (const s of people.STAFF) account(s.id, s.email, s.firstName, s.role, null, false, 60, false);

emit('\n-- Abonnés Premium (dont 2 testeurs) ; Inès est le compte de démonstration du client (demo@skim.app)');
for (const c of people.PREMIUM_CUSTOMERS) {
  account(c.id, c.email, c.firstName, 'USER', 'PREMIUM', c.isTester, c.createdDaysAgo, true);
  profile(c.id, c.profile);
}

emit('\n-- Comptes gratuits');
for (const c of people.FREE_CUSTOMERS) {
  account(c.id, c.email, c.firstName, 'USER', 'FREE', false, c.createdDaysAgo, true);
  profile(c.id, c.profile);
}

// Les sections suivantes (attributions, drops) sont ajoutées avec les modules team et drops.
export const context = { people, curation, explanations, clientDrops, demo, emit, q, ago, ids };
const extensions = await import('./extensions.mts');
await extensions.default(context);

emit('\n-- Inspirations (module editorial, ADR 0021) : visuels SVG, acceptés par la base seulement');
const { INSPIRATIONS } = await import('./inspirations.mts');
for (const [index, i] of INSPIRATIONS.entries()) {
  const id = uuidv5(`inspiration:${i.id}`);
  const svg = readFileSync(resolve(import.meta.dirname, 'inspirations', `${i.id}.svg`)).toString('base64');
  const published = i.publishedDaysAgo == null ? 'null' : ago(i.publishedDaysAgo);
  emit(`insert into inspiration (id, title, excerpt, body, status, image_content, image_type, image_updated_at, created_by, created_at, updated_at, published_at)
values (${q(id)}, ${q(i.title)}, ${q(i.excerpt)}, ${q(i.body)}, '${i.status}', decode('${svg}', 'base64'), 'image/svg+xml', ${ago(30)}, ${q(ids.user('stf_lea'))}, ${ago(30)}, ${i.publishedDaysAgo == null ? ago(index) : published}, ${published})
on conflict do nothing;`);
  i.productIds.forEach((pid, position) => emit(`insert into inspiration_product (inspiration_id, position, product_id)
values (${q(id)}, ${position + 1}, ${q(ids.product(pid))}) on conflict do nothing;`));
}

emit('\n-- Demandes sur occasion (module occasions, ADR 0022), reprises du back office ; sans photos (ses visuels sont des SVG)');
const editorial = await load(backofficeRepo, 'src/services/mock/seed/editorial.ts');
for (const o of editorial.OCCASIONS) {
  const id = uuidv5(`occasion:${o.id}`);
  const r = o.response;
  emit(`insert into occasion_request (id, subscriber_id, type, occasion_date, budget, description, created_at, answer_message, answered_by, curator_name, answered_at)
values (${q(id)}, ${q(ids.user(o.subscriberId))}, '${o.type}', current_date + ${o.dateInDays}, ${o.budget}, ${q(o.description)}, ${ago(o.createdDaysAgo)}, ${r ? q(r.message) : 'null'}, ${r ? q(ids.user('stf_lea')) : 'null'}, ${r ? q(r.curatorName) : 'null'}, ${r ? ago(r.answeredDaysAgo) : 'null'})
on conflict do nothing;`);
  if (!r) continue;
  emit(`insert into occasion_option (occasion_id, position, title) values (${q(id)}, 1, '') on conflict do nothing;`);
  r.productIds.forEach((pid: string, position: number) => emit(`insert into occasion_option_product (occasion_id, option_position, position, product_id)
values (${q(id)}, 1, ${position + 1}, ${q(ids.product(pid))}) on conflict do nothing;`));
}

const target = resolve(import.meta.dirname, '../../src/main/resources/db/dev/afterMigrate.sql');
writeFileSync(target, out.join('\n') + '\n');
console.log(`${target} : ${out.length} instructions`);
