-- Commandes (ADR 0024) : panier figé au paiement (fictif), puis suivi par enseigne.
create sequence customer_order_number;

create table customer_order (
    id             uuid         primary key,
    number         varchar(20)  not null unique,
    subscriber_id  uuid         not null references app_user (id),
    created_at     timestamptz  not null,
    items_subtotal integer      not null check (items_subtotal >= 0),
    shipping_total integer      not null check (shipping_total >= 0),
    service_fee    integer      not null check (service_fee >= 0),
    total          integer      not null check (total = items_subtotal + shipping_total + service_fee),
    full_name      varchar(100) not null,
    line1          varchar(200) not null,
    line2          varchar(200),
    postal_code    varchar(5)   not null,
    city           varchar(100) not null
);
create index customer_order_subscriber on customer_order (subscriber_id, created_at desc);
create index customer_order_created on customer_order (created_at desc);

-- Une commande par enseigne ; ses étapes sont datées dans l'ordre.
create table retailer_order (
    order_id              uuid         not null references customer_order (id) on delete cascade,
    retailer              varchar(10)  not null,
    subtotal              integer      not null check (subtotal >= 0),
    shipping_mode         varchar(20)  not null,
    pickup_point_id       uuid,
    pickup_point_name     varchar(100),
    pickup_point_address  varchar(200),
    shipping_cost         integer      not null check (shipping_cost >= 0),
    status                varchar(10)  not null check (status in ('TO_PLACE', 'PLACED', 'SHIPPED', 'DELIVERED')),
    retailer_order_number varchar(50),
    placed_at             timestamptz,
    placed_by             uuid         references app_user (id),
    placed_by_name        varchar(100),
    shipped_at            timestamptz,
    delivered_at          timestamptz,
    primary key (order_id, retailer),
    check ((pickup_point_id is null) = (pickup_point_name is null) and (pickup_point_id is null) = (pickup_point_address is null)),
    check ((status = 'TO_PLACE') = (placed_at is null)),
    check ((placed_at is null) = (retailer_order_number is null) and (placed_at is null) = (placed_by_name is null)),
    check ((status in ('SHIPPED', 'DELIVERED')) = (shipped_at is not null)),
    check ((status = 'DELIVERED') = (delivered_at is not null))
);

-- Article tel qu'il était au paiement.
create table order_line (
    id         uuid         primary key,
    order_id   uuid         not null,
    retailer   varchar(10)  not null,
    position   integer      not null,
    product_id uuid         not null references product (id),
    brand      varchar(100) not null,
    name       varchar(200) not null,
    image_url  varchar(500) not null,
    price      integer      not null check (price >= 0),
    size       varchar(20)  not null,
    unique (order_id, retailer, position),
    foreign key (order_id, retailer) references retailer_order (order_id, retailer) on delete cascade
);
