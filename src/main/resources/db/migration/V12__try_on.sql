-- Essayages des abonnés (ADR 0025) : seul le décompte du quota est conservé, jamais la photo.
create table try_on (
    id            uuid        primary key,
    subscriber_id uuid        not null references app_user (id) on delete cascade,
    -- Un article retiré du catalogue ne rend pas l'essai : le quota reste décompté.
    product_id    uuid        references product (id) on delete set null,
    created_at    timestamptz not null
);
create index try_on_subscriber on try_on (subscriber_id, created_at);
