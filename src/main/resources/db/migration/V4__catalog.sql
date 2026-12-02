-- Module catalog (ADR 0012) : articles, déclinaisons par taille, types de pièce, recherche sans accents.

create extension if not exists unaccent;
create extension if not exists pg_trgm;

-- unaccent() n'est pas IMMUTABLE (il dépend d'un dictionnaire) : enveloppe déclarée IMMUTABLE, dictionnaire
-- qualifié explicitement, pour pouvoir l'utiliser dans une colonne calculée et un index.
-- Si les règles du dictionnaire changent, reconstruire l'index product_search_trgm_idx.
create function skim_unaccent(text) returns text
    language sql immutable parallel safe strict
    return public.unaccent('public.unaccent'::regdictionary, $1);

create table product (
    id              uuid         primary key,
    retailer        varchar(10)  not null,
    external_ref    varchar(100) not null,
    brand           varchar(100) not null,
    name            varchar(200) not null,
    category        varchar(16)  not null,
    gender          varchar(8)   not null,
    price_cents     integer      not null,
    image_url       varchar(500) not null,
    retailer_url    varchar(500) not null,
    try_on_eligible boolean      not null,
    published_at    timestamptz  not null,
    created_at      timestamptz  not null,
    updated_at      timestamptz  not null,
    search_text     text generated always as (lower(skim_unaccent(name || ' ' || brand || ' ' || retailer))) stored,
    constraint product_retailer_ck check (retailer in ('ASOS', 'ZARA', 'UNIQLO')),
    constraint product_category_ck check (category in ('TOPS', 'BOTTOMS', 'SHOES', 'ACCESSORIES', 'DRESSES', 'SKIRTS')),
    constraint product_gender_ck   check (gender in ('WOMEN', 'MEN', 'UNISEX')),
    constraint product_price_ck    check (price_cents >= 0),
    -- Référence chez l'enseigne : clé de rapprochement de la future collecte du catalogue.
    constraint product_external_uk unique (retailer, external_ref)
);

create index product_search_trgm_idx on product using gin (search_text gin_trgm_ops);
create index product_published_idx on product (published_at desc, id);
create index product_category_idx on product (category, gender);

create table product_variant (
    product_id   uuid        not null references product (id) on delete cascade,
    position     smallint    not null,
    size         varchar(10) not null,
    availability varchar(12) not null,
    checked_at   timestamptz,
    primary key (product_id, size),
    constraint product_variant_availability_ck check (availability in ('AVAILABLE', 'UNAVAILABLE', 'UNKNOWN'))
);

create table product_garment_type (
    product_id   uuid        not null references product (id) on delete cascade,
    garment_type varchar(16) not null,
    primary key (product_id, garment_type),
    constraint product_garment_type_ck check (garment_type in
        ('SKIRT', 'DRESS', 'SHORTS', 'CROP_TOP', 'SUIT', 'LEGGINGS', 'TANK_TOP', 'HEELS', 'TURTLENECK', 'HOODIE'))
);
