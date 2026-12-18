-- Module editorial (ADR 0021) : inspirations de l'accueil, rédigées par l'équipe, lues par les abonnés.

create table inspiration (
    id               uuid        primary key,
    title            text        not null check (length(title) between 1 and 120),
    excerpt          text        not null check (length(excerpt) between 1 and 240),
    body             text        not null check (length(body) <= 5000),
    status           text        not null check (status in ('DRAFT', 'PUBLISHED')),
    -- Image : le SVG n'est accepté que par les données de démonstration, jamais par la route d'envoi.
    image_content    bytea,
    image_type       text        check (image_type in ('image/jpeg', 'image/png', 'image/webp', 'image/svg+xml')),
    image_updated_at timestamptz,
    created_by       uuid        not null references app_user (id),
    created_at       timestamptz not null,
    updated_at       timestamptz not null,
    published_at     timestamptz,
    check ((status = 'PUBLISHED') = (published_at is not null)),
    check ((image_content is null) = (image_type is null) and (image_type is null) = (image_updated_at is null)),
    check (status = 'DRAFT' or image_content is not null)
);

-- Inspirations publiées, de la plus récente à la plus ancienne.
create index inspiration_published_idx on inspiration (published_at desc) where status = 'PUBLISHED';

create table inspiration_product (
    inspiration_id uuid not null references inspiration (id) on delete cascade,
    position       int  not null check (position between 1 and 12),
    product_id     uuid not null references product (id),
    primary key (inspiration_id, position),
    unique (inspiration_id, product_id)
);
