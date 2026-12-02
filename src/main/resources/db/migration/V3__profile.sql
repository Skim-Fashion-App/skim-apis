-- Module profile (ADR 0011) : profil de style, adresse de livraison, données de référence du quiz.

-- Une colonne jsonb par section du quiz ; null tant que l'étape n'est pas enregistrée.
create table style_profile (
    user_id         uuid        primary key references app_user (id) on delete cascade,
    onboarding_step smallint    not null default 0,
    morphology      jsonb,
    sizes           jsonb,
    deal_breakers   jsonb,
    tastes          jsonb,
    lifestyle       jsonb,
    budget          jsonb,
    brands          jsonb,
    updated_at      timestamptz not null,
    constraint style_profile_step_ck check (onboarding_step between 0 and 7)
);

create table shipping_address (
    user_id     uuid         primary key references app_user (id) on delete cascade,
    full_name   varchar(100) not null,
    line1       varchar(200) not null,
    line2       varchar(200),
    postal_code varchar(5)   not null,
    city        varchar(100) not null,
    updated_at  timestamptz  not null,
    constraint shipping_address_postal_code_ck check (postal_code ~ '^[0-9]{5}$')
);

-- Données de référence (tous environnements) : tenues de l'étape « Goûts », marques suggérées.
create table quiz_outfit (
    id        varchar(20)  primary key,
    image_url varchar(500) not null,
    position  smallint     not null unique
);

create table brand_suggestion (
    name     varchar(60) primary key,
    position smallint    not null unique
);

insert into quiz_outfit (id, image_url, position) values
    ('o01', '/mock/outfits/o01.svg', 1),
    ('o02', '/mock/outfits/o02.svg', 2),
    ('o03', '/mock/outfits/o03.svg', 3),
    ('o04', '/mock/outfits/o04.svg', 4),
    ('o05', '/mock/outfits/o05.svg', 5),
    ('o06', '/mock/outfits/o06.svg', 6),
    ('o07', '/mock/outfits/o07.svg', 7),
    ('o08', '/mock/outfits/o08.svg', 8),
    ('o09', '/mock/outfits/o09.svg', 9),
    ('o10', '/mock/outfits/o10.svg', 10),
    ('o11', '/mock/outfits/o11.svg', 11),
    ('o12', '/mock/outfits/o12.svg', 12),
    ('o13', '/mock/outfits/o13.svg', 13),
    ('o14', '/mock/outfits/o14.svg', 14),
    ('o15', '/mock/outfits/o15.svg', 15),
    ('o16', '/mock/outfits/o16.svg', 16),
    ('o17', '/mock/outfits/o17.svg', 17),
    ('o18', '/mock/outfits/o18.svg', 18),
    ('o19', '/mock/outfits/o19.svg', 19),
    ('o20', '/mock/outfits/o20.svg', 20);

insert into brand_suggestion (name, position) values
    ('Zara', 1),
    ('Uniqlo', 2),
    ('ASOS DESIGN', 3),
    ('Mango', 4),
    ('COS', 5),
    ('Arket', 6),
    ('H&M', 7),
    ('Massimo Dutti', 8),
    ('Sézane', 9),
    ('& Other Stories', 10),
    ('Levi''s', 11),
    ('Nike', 12),
    ('Adidas', 13),
    ('Weekday', 14),
    ('Monki', 15),
    ('Bershka', 16),
    ('Pull&Bear', 17),
    ('Sandro', 18),
    ('Maje', 19),
    ('Jules', 20),
    ('Celio', 21),
    ('Kiabi', 22);
