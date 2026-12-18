-- Module team (ADR 0019) : demandes de Premium, envoyées par l'abonné, traitées par un administrateur.

create table premium_request (
    id            uuid        primary key,
    subscriber_id uuid        not null references app_user (id) on delete cascade,
    status        text        not null check (status in ('PENDING', 'GRANTED', 'REFUSED')),
    requested_at  timestamptz not null,
    decided_at    timestamptz,
    decided_by    uuid        references app_user (id),
    check ((status = 'PENDING') = (decided_at is null))
);

-- Une seule demande en attente par abonné, même avec deux envois simultanés.
create unique index premium_request_pending_idx on premium_request (subscriber_id) where status = 'PENDING';

-- Dernière demande d'un abonné.
create index premium_request_subscriber_idx on premium_request (subscriber_id, requested_at desc);
