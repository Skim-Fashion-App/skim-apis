-- Module drops (ADR 0013) : brouillons, drops publiés, retraits. Un drop publié n'est jamais modifié.

create table curated_drop (
    id            uuid        primary key,
    subscriber_id uuid        not null references app_user (id),
    status        varchar(10) not null,
    week_of       date,
    curator_name  varchar(60),
    intro         text        not null default '',
    version       bigint      not null default 0,
    created_at    timestamptz not null,
    updated_at    timestamptz not null,
    published_at  timestamptz,
    published_by  uuid        references app_user (id),
    constraint curated_drop_status_ck    check (status in ('DRAFT', 'PUBLISHED')),
    constraint curated_drop_published_ck check (
        (status = 'PUBLISHED') = (published_at is not null and week_of is not null and curator_name is not null))
);

-- Au plus un brouillon ouvert par abonné.
create unique index curated_drop_one_draft_uk on curated_drop (subscriber_id) where status = 'DRAFT';
create index curated_drop_published_idx on curated_drop (subscriber_id, published_at desc) where status = 'PUBLISHED';

create table drop_item (
    id          uuid     primary key,
    drop_id     uuid     not null references curated_drop (id),
    position    smallint not null,
    product_id  uuid     not null references product (id),
    explanation text     not null default '',
    constraint drop_item_position_ck check (position between 1 and 20),
    constraint drop_item_position_uk unique (drop_id, position) deferrable initially deferred,
    constraint drop_item_product_uk  unique (drop_id, product_id)
);

-- Retrait d'un article par l'abonné : un signal de goût, enregistré à part du drop, qui reste intact.
create table drop_item_removal (
    drop_item_id uuid        primary key references drop_item (id),
    removed_at   timestamptz not null
);

-- Défense en profondeur : la base refuse toute modification d'un drop publié et de ses articles.
create function forbid_published_drop_change() returns trigger
    language plpgsql as $$
begin
    if old.status = 'PUBLISHED' then
        raise exception 'Un drop publié ne peut être ni modifié ni supprimé (%)', old.id using errcode = 'P0001';
    end if;
    return case when tg_op = 'DELETE' then old else new end;
end $$;

create trigger curated_drop_immutable
    before update or delete on curated_drop
    for each row execute function forbid_published_drop_change();

create function forbid_published_drop_item_change() returns trigger
    language plpgsql as $$
begin
    if exists (select 1 from curated_drop d
               where d.status = 'PUBLISHED'
                 and d.id in (case when tg_op = 'INSERT' then null else old.drop_id end,
                              case when tg_op = 'DELETE' then null else new.drop_id end)) then
        raise exception 'Les articles d''un drop publié ne peuvent pas changer' using errcode = 'P0001';
    end if;
    return case when tg_op = 'DELETE' then old else new end;
end $$;

create trigger drop_item_immutable
    before insert or update or delete on drop_item
    for each row execute function forbid_published_drop_item_change();
