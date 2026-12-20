-- Module team (ADR 0029) : codes promo créés par un administrateur, utilisés par les abonnés.

create table promo_code (
    id               uuid        primary key,
    code             text        not null unique check (code = upper(code)),
    kind             text        not null check (kind in ('PREMIUM', 'FEATURES')),
    features         text[]      not null,
    duration_months  integer     not null check (duration_months between 1 and 24),
    expires_at       timestamptz,
    max_redemptions  integer     check (max_redemptions > 0),
    sign_up_only     boolean     not null,
    active           boolean     not null,
    redemption_count integer     not null default 0,
    created_at       timestamptz not null,
    created_by       uuid        not null references app_user (id),
    check ((kind = 'PREMIUM') = (cardinality(features) = 0)),
    check (max_redemptions is null or redemption_count <= max_redemptions)
);

create index promo_code_created_idx on promo_code (created_at desc, id);

-- Un compte n'utilise un même code qu'une fois (clé primaire).
create table promo_redemption (
    promo_code_id uuid        not null references promo_code (id),
    user_id       uuid        not null references app_user (id) on delete cascade,
    redeemed_at   timestamptz not null,
    primary key (promo_code_id, user_id)
);

-- Le curateur est retiré automatiquement à la fin d'un avantage offert : changed_by nul = expiration (ADR 0029).
alter table curator_assignment_event alter column changed_by drop not null;
