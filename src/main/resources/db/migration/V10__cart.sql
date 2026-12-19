-- Panier de l'abonné (ADR 0023) : lignes article/taille, choix de livraison par enseigne.
create table cart_line (
    id            uuid        primary key,
    subscriber_id uuid        not null references app_user (id) on delete cascade,
    product_id    uuid        not null references product (id) on delete cascade,
    size          varchar(20) not null,
    source        varchar(10) not null check (source in ('CATALOG', 'DROP', 'OCCASION')),
    added_at      timestamptz not null,
    unique (subscriber_id, product_id, size)
);
create index cart_line_subscriber on cart_line (subscriber_id, added_at);

-- Les modes et points de retrait sont des données de référence du code (ShippingOffer) : pas de clé étrangère.
create table cart_shipping_choice (
    subscriber_id   uuid        not null references app_user (id) on delete cascade,
    retailer        varchar(10) not null,
    mode            varchar(20) not null,
    pickup_point_id uuid,
    primary key (subscriber_id, retailer)
);
