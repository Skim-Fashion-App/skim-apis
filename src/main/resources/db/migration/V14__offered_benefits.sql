-- Module identity (ADR 0029) : avantages offerts par un code promo, avec leur date de fin.

-- Fin du Premium offert ; null pour un Premium attribué par un administrateur (sans fin) ou un compte gratuit.
alter table app_user add column premium_ends_at timestamptz;
alter table app_user add constraint app_user_premium_ends_at_ck check (premium_ends_at is null or plan = 'PREMIUM');
create index app_user_premium_ends_at_idx on app_user (premium_ends_at) where premium_ends_at is not null;

-- Fonctionnalités offertes une à une ; une ligne par compte et par fonctionnalité.
create table feature_grant (
    user_id uuid        not null references app_user (id) on delete cascade,
    feature text        not null check (feature in ('DROPS', 'OCCASIONS', 'TRY_ON', 'NO_SERVICE_FEE')),
    ends_at timestamptz not null,
    primary key (user_id, feature)
);

-- Expiration (tâche planifiée).
create index feature_grant_ends_at_idx on feature_grant (ends_at);
