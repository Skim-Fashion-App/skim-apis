-- Module team (ADR 0009, 0010) : attribution des abonnés Premium aux curateurs, et son historique.

create table curator_assignment (
    subscriber_id uuid        primary key references app_user (id) on delete cascade,
    curator_id    uuid        not null references app_user (id),
    assigned_at   timestamptz not null,
    assigned_by   uuid        not null references app_user (id)
);

create index curator_assignment_curator_idx on curator_assignment (curator_id);

-- Historique des attributions et réattributions ; curator_id nul = attribution retirée.
create table curator_assignment_event (
    id            uuid        primary key,
    subscriber_id uuid        not null references app_user (id) on delete cascade,
    curator_id    uuid        references app_user (id),
    changed_at    timestamptz not null,
    changed_by    uuid        not null references app_user (id)
);

create index curator_assignment_event_subscriber_idx on curator_assignment_event (subscriber_id, changed_at desc);
