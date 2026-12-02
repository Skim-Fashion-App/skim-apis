-- Module identity (ADR 0005, 0007, 0008, 0009) : comptes, identités Google, jetons à usage unique.

create table app_user (
    id                   uuid         primary key,
    email                varchar(254) not null,
    password_hash        varchar(255),
    first_name           varchar(60)  not null,
    role                 varchar(16)  not null,
    plan                 varchar(16),
    is_tester            boolean      not null default false,
    language             varchar(2)   not null,
    onboarding_completed boolean      not null default false,
    created_at           timestamptz  not null,
    updated_at           timestamptz  not null,
    version              bigint       not null default 0,
    constraint app_user_role_ck      check (role in ('USER', 'CURATOR', 'ADMIN')),
    constraint app_user_plan_ck      check (plan in ('FREE', 'PREMIUM')),
    constraint app_user_language_ck  check (language in ('fr', 'en')),
    -- Un forfait n'existe que pour un abonné ; un compte de l'équipe n'en a pas.
    constraint app_user_plan_role_ck check ((role = 'USER') = (plan is not null)),
    -- Le Premium offert (testeur) suppose le Premium.
    constraint app_user_tester_ck    check (not is_tester or plan = 'PREMIUM'),
    constraint app_user_email_ck     check (email = lower(email))
);

create unique index app_user_email_uk on app_user (email);
create index app_user_role_idx on app_user (role);

create table oauth_identity (
    id         uuid         primary key,
    user_id    uuid         not null references app_user (id) on delete cascade,
    provider   varchar(20)  not null,
    subject    varchar(255) not null,
    created_at timestamptz  not null,
    constraint oauth_identity_provider_ck check (provider in ('GOOGLE')),
    constraint oauth_identity_subject_uk  unique (provider, subject),
    constraint oauth_identity_user_uk     unique (user_id, provider)
);

-- Jetons de réinitialisation et d'invitation : seule l'empreinte SHA-256 (hexadécimal) est stockée.
create table account_token (
    id         uuid        primary key,
    user_id    uuid        not null references app_user (id) on delete cascade,
    purpose    varchar(20) not null,
    token_hash varchar(64) not null,
    expires_at timestamptz not null,
    used_at    timestamptz,
    created_at timestamptz not null,
    constraint account_token_purpose_ck check (purpose in ('PASSWORD_RESET', 'INVITATION')),
    constraint account_token_hash_uk    unique (token_hash)
);

create index account_token_user_idx on account_token (user_id, purpose);
