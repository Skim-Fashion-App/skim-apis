-- Module occasions (ADR 0022) : demandes sur occasion des abonnés Premium, réponses de l'équipe.

create table occasion_request (
    id             uuid        primary key,
    subscriber_id  uuid        not null references app_user (id) on delete cascade,
    type           text        not null check (type in ('WEDDING', 'JOB_INTERVIEW', 'PARTY', 'TRIP', 'CEREMONY', 'DATE', 'OTHER')),
    occasion_date  date        not null,
    budget         int         not null check (budget between 1 and 1000000),
    description    text        not null check (length(description) between 10 and 1000),
    created_at     timestamptz not null,
    -- Réponse, écrite une seule fois ; le prénom du curateur est figé à la réponse, comme pour un drop.
    answer_message text        check (length(answer_message) between 1 and 2000),
    answered_by    uuid        references app_user (id),
    curator_name   varchar(60),
    answered_at    timestamptz,
    check ((answered_at is null) = (answer_message is null)
       and (answered_at is null) = (answered_by is null)
       and (answered_at is null) = (curator_name is null))
);

create index occasion_request_subscriber_idx on occasion_request (subscriber_id, created_at desc);

create table occasion_photo (
    id            uuid        primary key,
    occasion_id   uuid        not null references occasion_request (id) on delete cascade,
    position      int         not null check (position between 1 and 5),
    content       bytea       not null,
    content_type  text        not null check (content_type in ('image/jpeg', 'image/png', 'image/webp')),
    created_at    timestamptz not null,
    unique (occasion_id, position)
);

create table occasion_option (
    occasion_id uuid not null references occasion_request (id) on delete cascade,
    position    int  not null check (position between 1 and 5),
    title       text not null check (length(title) <= 80),
    primary key (occasion_id, position)
);

create table occasion_option_product (
    occasion_id     uuid not null,
    option_position int  not null,
    position        int  not null check (position between 1 and 12),
    product_id      uuid not null references product (id),
    primary key (occasion_id, option_position, position),
    unique (occasion_id, option_position, product_id),
    foreign key (occasion_id, option_position) references occasion_option (occasion_id, position) on delete cascade
);
