-- Généré par scripts/dev-seed/generate.mts : ne pas modifier à la main.
-- Données de démonstration (profil dev uniquement, ADR 0015). Rejoué à chaque démarrage : idempotent.

-- Catalogue : 60 articles (20 par enseigne)
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('75b2b74f-7e4c-5626-9cb3-91ae67023636', 'ASOS', 'a01', 'ASOS DESIGN', 'T-shirt oversize en coton épais', 'TOPS', 'UNISEX', 1599, '/mock/products/a01.svg', 'https://www.asos.com/fr/', true, now() - interval '2 days 1 minutes', now() - interval '2 days 1 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('75b2b74f-7e4c-5626-9cb3-91ae67023636', 0, 'XXS', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('75b2b74f-7e4c-5626-9cb3-91ae67023636', 1, 'XS', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('75b2b74f-7e4c-5626-9cb3-91ae67023636', 2, 'S', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('75b2b74f-7e4c-5626-9cb3-91ae67023636', 3, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('75b2b74f-7e4c-5626-9cb3-91ae67023636', 4, 'L', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('75b2b74f-7e4c-5626-9cb3-91ae67023636', 5, 'XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('75b2b74f-7e4c-5626-9cb3-91ae67023636', 6, 'XXL', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('75b2b74f-7e4c-5626-9cb3-91ae67023636', 7, '3XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('75b2b74f-7e4c-5626-9cb3-91ae67023636', 8, '4XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('6172716e-5a2c-5bb1-8496-31cabb086041', 'ASOS', 'a02', 'Collusion', 'Sweat à capuche délavé', 'TOPS', 'UNISEX', 3499, '/mock/products/a02.svg', 'https://www.asos.com/fr/', true, now() - interval '9 days 2 minutes', now() - interval '9 days 2 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('6172716e-5a2c-5bb1-8496-31cabb086041', 0, 'XS', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('6172716e-5a2c-5bb1-8496-31cabb086041', 1, 'S', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('6172716e-5a2c-5bb1-8496-31cabb086041', 2, 'M', 'UNAVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('6172716e-5a2c-5bb1-8496-31cabb086041', 3, 'L', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('6172716e-5a2c-5bb1-8496-31cabb086041', 4, 'XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('6172716e-5a2c-5bb1-8496-31cabb086041', 5, 'XXL', 'AVAILABLE', now()) on conflict do nothing;
insert into product_garment_type (product_id, garment_type) values ('6172716e-5a2c-5bb1-8496-31cabb086041', 'HOODIE') on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('d894cd34-d147-536d-8153-d13798c07547', 'ASOS', 'a03', 'ASOS DESIGN', 'Chemise ample en lin', 'TOPS', 'MEN', 3299, '/mock/products/a03.svg', 'https://www.asos.com/fr/', true, now() - interval '4 days 3 minutes', now() - interval '4 days 3 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('d894cd34-d147-536d-8153-d13798c07547', 0, 'S', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('d894cd34-d147-536d-8153-d13798c07547', 1, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('d894cd34-d147-536d-8153-d13798c07547', 2, 'L', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('d894cd34-d147-536d-8153-d13798c07547', 3, 'XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('d894cd34-d147-536d-8153-d13798c07547', 4, 'XXL', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('d894cd34-d147-536d-8153-d13798c07547', 5, '3XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('6e100328-1efd-532d-af85-5cf7016e0fde', 'ASOS', 'a04', 'Topshop', 'Top côtelé à col rond', 'TOPS', 'WOMEN', 1899, '/mock/products/a04.svg', 'https://www.asos.com/fr/', true, now() - interval '12 days 4 minutes', now() - interval '12 days 4 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('6e100328-1efd-532d-af85-5cf7016e0fde', 0, 'XXS', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('6e100328-1efd-532d-af85-5cf7016e0fde', 1, 'XS', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('6e100328-1efd-532d-af85-5cf7016e0fde', 2, 'S', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('6e100328-1efd-532d-af85-5cf7016e0fde', 3, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('6e100328-1efd-532d-af85-5cf7016e0fde', 4, 'L', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('6e100328-1efd-532d-af85-5cf7016e0fde', 5, 'XL', 'UNAVAILABLE', now()) on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('a91f4938-126b-5d7b-ae5d-e62ec953277d', 'ASOS', 'a05', 'Weekday', 'Pull en maille torsadée', 'TOPS', 'WOMEN', 4999, '/mock/products/a05.svg', 'https://www.asos.com/fr/', true, now() - interval '1 days 5 minutes', now() - interval '1 days 5 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('a91f4938-126b-5d7b-ae5d-e62ec953277d', 0, 'XS', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('a91f4938-126b-5d7b-ae5d-e62ec953277d', 1, 'S', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('a91f4938-126b-5d7b-ae5d-e62ec953277d', 2, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('a91f4938-126b-5d7b-ae5d-e62ec953277d', 3, 'L', 'AVAILABLE', now()) on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('17b886be-3723-521f-b5fc-75c1bee014c7', 'ASOS', 'a06', 'ASOS DESIGN', 'Blazer droit ajusté', 'TOPS', 'MEN', 7999, '/mock/products/a06.svg', 'https://www.asos.com/fr/', true, now() - interval '6 days 6 minutes', now() - interval '6 days 6 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('17b886be-3723-521f-b5fc-75c1bee014c7', 0, 'S', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('17b886be-3723-521f-b5fc-75c1bee014c7', 1, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('17b886be-3723-521f-b5fc-75c1bee014c7', 2, 'L', 'UNAVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('17b886be-3723-521f-b5fc-75c1bee014c7', 3, 'XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('17b886be-3723-521f-b5fc-75c1bee014c7', 4, 'XXL', 'AVAILABLE', now()) on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('b2af5de1-fc8f-55c1-bb17-eb2d8bd364f6', 'ASOS', 'a07', 'Collusion', 'Jean baggy brut', 'BOTTOMS', 'UNISEX', 3999, '/mock/products/a07.svg', 'https://www.asos.com/fr/', true, now() - interval '15 days 7 minutes', now() - interval '15 days 7 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('b2af5de1-fc8f-55c1-bb17-eb2d8bd364f6', 0, 'XS', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('b2af5de1-fc8f-55c1-bb17-eb2d8bd364f6', 1, 'S', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('b2af5de1-fc8f-55c1-bb17-eb2d8bd364f6', 2, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('b2af5de1-fc8f-55c1-bb17-eb2d8bd364f6', 3, 'L', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('b2af5de1-fc8f-55c1-bb17-eb2d8bd364f6', 4, 'XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('b2af5de1-fc8f-55c1-bb17-eb2d8bd364f6', 5, 'XXL', 'UNAVAILABLE', now()) on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('1744ef18-4516-5e81-bfa6-f7fe0f0ac477', 'ASOS', 'a08', 'ASOS DESIGN', 'Pantalon à pinces en laine mélangée', 'BOTTOMS', 'MEN', 4499, '/mock/products/a08.svg', 'https://www.asos.com/fr/', true, now() - interval '3 days 8 minutes', now() - interval '3 days 8 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('1744ef18-4516-5e81-bfa6-f7fe0f0ac477', 0, 'S', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('1744ef18-4516-5e81-bfa6-f7fe0f0ac477', 1, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('1744ef18-4516-5e81-bfa6-f7fe0f0ac477', 2, 'L', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('1744ef18-4516-5e81-bfa6-f7fe0f0ac477', 3, 'XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('1744ef18-4516-5e81-bfa6-f7fe0f0ac477', 4, 'XXL', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('1744ef18-4516-5e81-bfa6-f7fe0f0ac477', 5, '3XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('86675527-1a41-55dc-834e-17e710bec9ef', 'ASOS', 'a09', 'Topshop', 'Pantalon large taille haute', 'BOTTOMS', 'WOMEN', 4299, '/mock/products/a09.svg', 'https://www.asos.com/fr/', true, now() - interval '8 days 9 minutes', now() - interval '8 days 9 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('86675527-1a41-55dc-834e-17e710bec9ef', 0, 'XXS', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('86675527-1a41-55dc-834e-17e710bec9ef', 1, 'XS', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('86675527-1a41-55dc-834e-17e710bec9ef', 2, 'S', 'UNAVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('86675527-1a41-55dc-834e-17e710bec9ef', 3, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('86675527-1a41-55dc-834e-17e710bec9ef', 4, 'L', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('86675527-1a41-55dc-834e-17e710bec9ef', 5, 'XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('293214f2-66e2-5fec-aa25-0c086ed5c3ba', 'ASOS', 'a10', 'Weekday', 'Short en jean', 'BOTTOMS', 'WOMEN', 2999, '/mock/products/a10.svg', 'https://www.asos.com/fr/', true, now() - interval '20 days 10 minutes', now() - interval '20 days 10 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('293214f2-66e2-5fec-aa25-0c086ed5c3ba', 0, 'XS', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('293214f2-66e2-5fec-aa25-0c086ed5c3ba', 1, 'S', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('293214f2-66e2-5fec-aa25-0c086ed5c3ba', 2, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('293214f2-66e2-5fec-aa25-0c086ed5c3ba', 3, 'L', 'AVAILABLE', now()) on conflict do nothing;
insert into product_garment_type (product_id, garment_type) values ('293214f2-66e2-5fec-aa25-0c086ed5c3ba', 'SHORTS') on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('43457b30-beb0-5d06-8800-1c52f62343f7', 'ASOS', 'a11', 'ASOS DESIGN', 'Robe nuisette en satin', 'DRESSES', 'WOMEN', 3999, '/mock/products/a11.svg', 'https://www.asos.com/fr/', true, now() - interval '5 days 11 minutes', now() - interval '5 days 11 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('43457b30-beb0-5d06-8800-1c52f62343f7', 0, 'XS', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('43457b30-beb0-5d06-8800-1c52f62343f7', 1, 'S', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('43457b30-beb0-5d06-8800-1c52f62343f7', 2, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('43457b30-beb0-5d06-8800-1c52f62343f7', 3, 'L', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('43457b30-beb0-5d06-8800-1c52f62343f7', 4, 'XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('43457b30-beb0-5d06-8800-1c52f62343f7', 5, 'XXL', 'AVAILABLE', now()) on conflict do nothing;
insert into product_garment_type (product_id, garment_type) values ('43457b30-beb0-5d06-8800-1c52f62343f7', 'DRESS') on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('35bdb597-9732-5efc-b45a-98aa478deb6e', 'ASOS', 'a12', 'Topshop', 'Robe midi plissée', 'DRESSES', 'WOMEN', 5499, '/mock/products/a12.svg', 'https://www.asos.com/fr/', true, now() - interval '2 days 12 minutes', now() - interval '2 days 12 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('35bdb597-9732-5efc-b45a-98aa478deb6e', 0, 'XS', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('35bdb597-9732-5efc-b45a-98aa478deb6e', 1, 'S', 'UNAVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('35bdb597-9732-5efc-b45a-98aa478deb6e', 2, 'M', 'UNAVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('35bdb597-9732-5efc-b45a-98aa478deb6e', 3, 'L', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('35bdb597-9732-5efc-b45a-98aa478deb6e', 4, 'XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product_garment_type (product_id, garment_type) values ('35bdb597-9732-5efc-b45a-98aa478deb6e', 'DRESS') on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('3250289d-8261-5891-9266-22b363795313', 'ASOS', 'a13', 'ASOS DESIGN', 'Robe chemise en popeline', 'DRESSES', 'WOMEN', 4499, '/mock/products/a13.svg', 'https://www.asos.com/fr/', true, now() - interval '11 days 13 minutes', now() - interval '11 days 13 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('3250289d-8261-5891-9266-22b363795313', 0, 'XXS', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('3250289d-8261-5891-9266-22b363795313', 1, 'XS', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('3250289d-8261-5891-9266-22b363795313', 2, 'S', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('3250289d-8261-5891-9266-22b363795313', 3, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('3250289d-8261-5891-9266-22b363795313', 4, 'L', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('3250289d-8261-5891-9266-22b363795313', 5, 'XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('3250289d-8261-5891-9266-22b363795313', 6, 'XXL', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('3250289d-8261-5891-9266-22b363795313', 7, '3XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('3250289d-8261-5891-9266-22b363795313', 8, '4XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product_garment_type (product_id, garment_type) values ('3250289d-8261-5891-9266-22b363795313', 'DRESS') on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('7d5ec8a0-05a9-520d-b7ad-f0d135a0484a', 'ASOS', 'a14', 'Weekday', 'Jupe midi en jean', 'SKIRTS', 'WOMEN', 4499, '/mock/products/a14.svg', 'https://www.asos.com/fr/', true, now() - interval '7 days 14 minutes', now() - interval '7 days 14 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('7d5ec8a0-05a9-520d-b7ad-f0d135a0484a', 0, 'XS', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('7d5ec8a0-05a9-520d-b7ad-f0d135a0484a', 1, 'S', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('7d5ec8a0-05a9-520d-b7ad-f0d135a0484a', 2, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('7d5ec8a0-05a9-520d-b7ad-f0d135a0484a', 3, 'L', 'AVAILABLE', now()) on conflict do nothing;
insert into product_garment_type (product_id, garment_type) values ('7d5ec8a0-05a9-520d-b7ad-f0d135a0484a', 'SKIRT') on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('46972493-9b33-5987-9a4d-8de01f038c2b', 'ASOS', 'a15', 'Collusion', 'Mini-jupe à carreaux', 'SKIRTS', 'WOMEN', 2499, '/mock/products/a15.svg', 'https://www.asos.com/fr/', true, now() - interval '18 days 15 minutes', now() - interval '18 days 15 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('46972493-9b33-5987-9a4d-8de01f038c2b', 0, 'XS', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('46972493-9b33-5987-9a4d-8de01f038c2b', 1, 'S', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('46972493-9b33-5987-9a4d-8de01f038c2b', 2, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('46972493-9b33-5987-9a4d-8de01f038c2b', 3, 'L', 'UNAVAILABLE', now()) on conflict do nothing;
insert into product_garment_type (product_id, garment_type) values ('46972493-9b33-5987-9a4d-8de01f038c2b', 'SKIRT') on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('ba77d688-4988-504e-bbee-dcc7fa8f0a18', 'ASOS', 'a16', 'ASOS DESIGN', 'Baskets basses en cuir', 'SHOES', 'UNISEX', 4999, '/mock/products/a16.svg', 'https://www.asos.com/fr/', false, now() - interval '10 days 16 minutes', now() - interval '10 days 16 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('ba77d688-4988-504e-bbee-dcc7fa8f0a18', 0, '36', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('ba77d688-4988-504e-bbee-dcc7fa8f0a18', 1, '37', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('ba77d688-4988-504e-bbee-dcc7fa8f0a18', 2, '38', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('ba77d688-4988-504e-bbee-dcc7fa8f0a18', 3, '39', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('ba77d688-4988-504e-bbee-dcc7fa8f0a18', 4, '40', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('ba77d688-4988-504e-bbee-dcc7fa8f0a18', 5, '41', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('ba77d688-4988-504e-bbee-dcc7fa8f0a18', 6, '42', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('ba77d688-4988-504e-bbee-dcc7fa8f0a18', 7, '43', 'UNAVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('ba77d688-4988-504e-bbee-dcc7fa8f0a18', 8, '44', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('ba77d688-4988-504e-bbee-dcc7fa8f0a18', 9, '45', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('ba77d688-4988-504e-bbee-dcc7fa8f0a18', 10, '46', 'AVAILABLE', now()) on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('28977127-0877-5784-b370-91086d77ff7a', 'ASOS', 'a17', 'ASOS DESIGN', 'Bottines Chelsea en daim', 'SHOES', 'MEN', 6999, '/mock/products/a17.svg', 'https://www.asos.com/fr/', false, now() - interval '4 days 17 minutes', now() - interval '4 days 17 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('28977127-0877-5784-b370-91086d77ff7a', 0, '40', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('28977127-0877-5784-b370-91086d77ff7a', 1, '41', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('28977127-0877-5784-b370-91086d77ff7a', 2, '42', 'UNAVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('28977127-0877-5784-b370-91086d77ff7a', 3, '43', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('28977127-0877-5784-b370-91086d77ff7a', 4, '44', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('28977127-0877-5784-b370-91086d77ff7a', 5, '45', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('28977127-0877-5784-b370-91086d77ff7a', 6, '46', 'AVAILABLE', now()) on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('053054c4-958d-58b1-a677-bd7a24853869', 'ASOS', 'a18', 'Topshop', 'Mocassins à semelle épaisse', 'SHOES', 'WOMEN', 5999, '/mock/products/a18.svg', 'https://www.asos.com/fr/', false, now() - interval '3 days 18 minutes', now() - interval '3 days 18 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('053054c4-958d-58b1-a677-bd7a24853869', 0, '36', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('053054c4-958d-58b1-a677-bd7a24853869', 1, '37', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('053054c4-958d-58b1-a677-bd7a24853869', 2, '38', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('053054c4-958d-58b1-a677-bd7a24853869', 3, '39', 'UNAVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('053054c4-958d-58b1-a677-bd7a24853869', 4, '40', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('053054c4-958d-58b1-a677-bd7a24853869', 5, '41', 'AVAILABLE', now()) on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('b0e94a37-1c86-5688-beb4-9bbbf6d9ee46', 'ASOS', 'a19', 'ASOS DESIGN', 'Casquette en velours côtelé', 'ACCESSORIES', 'UNISEX', 1499, '/mock/products/a19.svg', 'https://www.asos.com/fr/', false, now() - interval '25 days 19 minutes', now() - interval '25 days 19 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('b0e94a37-1c86-5688-beb4-9bbbf6d9ee46', 0, 'TU', 'AVAILABLE', now()) on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('bebc8338-a031-508f-a7ca-04ec309e75f0', 'ASOS', 'a20', 'Weekday', 'Écharpe en laine mélangée', 'ACCESSORIES', 'UNISEX', 2999, '/mock/products/a20.svg', 'https://www.asos.com/fr/', false, now() - interval '6 days 20 minutes', now() - interval '6 days 20 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('bebc8338-a031-508f-a7ca-04ec309e75f0', 0, 'TU', 'AVAILABLE', now()) on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('b379b864-4ffc-5727-82ea-cc3523cbe90d', 'ZARA', 'z01', 'Zara', 'T-shirt basique en coton', 'TOPS', 'WOMEN', 995, '/mock/products/z01.svg', 'https://www.zara.com/fr/', true, now() - interval '14 days 1 minutes', now() - interval '14 days 1 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('b379b864-4ffc-5727-82ea-cc3523cbe90d', 0, 'XS', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('b379b864-4ffc-5727-82ea-cc3523cbe90d', 1, 'S', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('b379b864-4ffc-5727-82ea-cc3523cbe90d', 2, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('b379b864-4ffc-5727-82ea-cc3523cbe90d', 3, 'L', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('b379b864-4ffc-5727-82ea-cc3523cbe90d', 4, 'XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('ea160f4f-9d56-548b-93e8-b258080442b9', 'ZARA', 'z02', 'Zara', 'Chemise oxford', 'TOPS', 'MEN', 2995, '/mock/products/z02.svg', 'https://www.zara.com/fr/', true, now() - interval '5 days 2 minutes', now() - interval '5 days 2 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('ea160f4f-9d56-548b-93e8-b258080442b9', 0, 'S', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('ea160f4f-9d56-548b-93e8-b258080442b9', 1, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('ea160f4f-9d56-548b-93e8-b258080442b9', 2, 'L', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('ea160f4f-9d56-548b-93e8-b258080442b9', 3, 'XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('ea160f4f-9d56-548b-93e8-b258080442b9', 4, 'XXL', 'AVAILABLE', now()) on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('1f7d7f48-23d2-5acb-ae00-1cea6b9f23bf', 'ZARA', 'z03', 'Zara', 'Veste en cuir synthétique', 'TOPS', 'WOMEN', 4995, '/mock/products/z03.svg', 'https://www.zara.com/fr/', true, now() - interval '1 days 3 minutes', now() - interval '1 days 3 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('1f7d7f48-23d2-5acb-ae00-1cea6b9f23bf', 0, 'XS', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('1f7d7f48-23d2-5acb-ae00-1cea6b9f23bf', 1, 'S', 'UNAVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('1f7d7f48-23d2-5acb-ae00-1cea6b9f23bf', 2, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('1f7d7f48-23d2-5acb-ae00-1cea6b9f23bf', 3, 'L', 'AVAILABLE', now()) on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('478e5b24-2339-58c1-9787-af3e692d607b', 'ZARA', 'z04', 'Zara', 'Manteau long en laine mélangée', 'TOPS', 'MEN', 12900, '/mock/products/z04.svg', 'https://www.zara.com/fr/', true, now() - interval '2 days 4 minutes', now() - interval '2 days 4 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('478e5b24-2339-58c1-9787-af3e692d607b', 0, 'S', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('478e5b24-2339-58c1-9787-af3e692d607b', 1, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('478e5b24-2339-58c1-9787-af3e692d607b', 2, 'L', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('478e5b24-2339-58c1-9787-af3e692d607b', 3, 'XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('a21f70c3-f6a6-5f1b-8b54-a8c51cad41ef', 'ZARA', 'z05', 'Zara', 'Pull col roulé côtelé', 'TOPS', 'WOMEN', 2595, '/mock/products/z05.svg', 'https://www.zara.com/fr/', true, now() - interval '9 days 5 minutes', now() - interval '9 days 5 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('a21f70c3-f6a6-5f1b-8b54-a8c51cad41ef', 0, 'S', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('a21f70c3-f6a6-5f1b-8b54-a8c51cad41ef', 1, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('a21f70c3-f6a6-5f1b-8b54-a8c51cad41ef', 2, 'L', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('a21f70c3-f6a6-5f1b-8b54-a8c51cad41ef', 3, 'XL', 'UNAVAILABLE', now()) on conflict do nothing;
insert into product_garment_type (product_id, garment_type) values ('a21f70c3-f6a6-5f1b-8b54-a8c51cad41ef', 'TURTLENECK') on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('94b9e7fc-6ab4-590d-a9d4-d076c8322c86', 'ZARA', 'z06', 'Zara', 'Débardeur ajusté', 'TOPS', 'WOMEN', 1295, '/mock/products/z06.svg', 'https://www.zara.com/fr/', true, now() - interval '30 days 6 minutes', now() - interval '30 days 6 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('94b9e7fc-6ab4-590d-a9d4-d076c8322c86', 0, 'XS', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('94b9e7fc-6ab4-590d-a9d4-d076c8322c86', 1, 'S', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('94b9e7fc-6ab4-590d-a9d4-d076c8322c86', 2, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('94b9e7fc-6ab4-590d-a9d4-d076c8322c86', 3, 'L', 'AVAILABLE', now()) on conflict do nothing;
insert into product_garment_type (product_id, garment_type) values ('94b9e7fc-6ab4-590d-a9d4-d076c8322c86', 'TANK_TOP') on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('79bef281-ccca-5323-ba8a-5917ce160e42', 'ZARA', 'z07', 'Zara', 'Pantalon cargo', 'BOTTOMS', 'MEN', 3995, '/mock/products/z07.svg', 'https://www.zara.com/fr/', true, now() - interval '8 days 7 minutes', now() - interval '8 days 7 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('79bef281-ccca-5323-ba8a-5917ce160e42', 0, 'S', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('79bef281-ccca-5323-ba8a-5917ce160e42', 1, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('79bef281-ccca-5323-ba8a-5917ce160e42', 2, 'L', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('79bef281-ccca-5323-ba8a-5917ce160e42', 3, 'XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('79bef281-ccca-5323-ba8a-5917ce160e42', 4, 'XXL', 'AVAILABLE', now()) on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('bfdc4691-2773-57a4-84d5-4131b9dffde3', 'ZARA', 'z08', 'Zara', 'Jean droit taille haute', 'BOTTOMS', 'WOMEN', 3595, '/mock/products/z08.svg', 'https://www.zara.com/fr/', true, now() - interval '6 days 8 minutes', now() - interval '6 days 8 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('bfdc4691-2773-57a4-84d5-4131b9dffde3', 0, 'XS', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('bfdc4691-2773-57a4-84d5-4131b9dffde3', 1, 'S', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('bfdc4691-2773-57a4-84d5-4131b9dffde3', 2, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('bfdc4691-2773-57a4-84d5-4131b9dffde3', 3, 'L', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('bfdc4691-2773-57a4-84d5-4131b9dffde3', 4, 'XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('7764480b-7484-5158-b8cf-520cc14f03a2', 'ZARA', 'z09', 'Zara', 'Jogging en molleton', 'BOTTOMS', 'MEN', 2995, '/mock/products/z09.svg', 'https://www.zara.com/fr/', true, now() - interval '13 days 9 minutes', now() - interval '13 days 9 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('7764480b-7484-5158-b8cf-520cc14f03a2', 0, 'S', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('7764480b-7484-5158-b8cf-520cc14f03a2', 1, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('7764480b-7484-5158-b8cf-520cc14f03a2', 2, 'L', 'UNAVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('7764480b-7484-5158-b8cf-520cc14f03a2', 3, 'XL', 'UNAVAILABLE', now()) on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('57bd5914-4015-5d0a-aa46-628086ec9625', 'ZARA', 'z10', 'Zara', 'Robe longue fluide imprimée', 'DRESSES', 'WOMEN', 4595, '/mock/products/z10.svg', 'https://www.zara.com/fr/', true, now() - interval '3 days 10 minutes', now() - interval '3 days 10 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('57bd5914-4015-5d0a-aa46-628086ec9625', 0, 'XS', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('57bd5914-4015-5d0a-aa46-628086ec9625', 1, 'S', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('57bd5914-4015-5d0a-aa46-628086ec9625', 2, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('57bd5914-4015-5d0a-aa46-628086ec9625', 3, 'L', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('57bd5914-4015-5d0a-aa46-628086ec9625', 4, 'XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product_garment_type (product_id, garment_type) values ('57bd5914-4015-5d0a-aa46-628086ec9625', 'DRESS') on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('cc3ef42f-22b9-55ad-8ecb-6d8bd4fac979', 'ZARA', 'z11', 'Zara', 'Robe courte en maille', 'DRESSES', 'WOMEN', 2995, '/mock/products/z11.svg', 'https://www.zara.com/fr/', true, now() - interval '16 days 11 minutes', now() - interval '16 days 11 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('cc3ef42f-22b9-55ad-8ecb-6d8bd4fac979', 0, 'XS', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('cc3ef42f-22b9-55ad-8ecb-6d8bd4fac979', 1, 'S', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('cc3ef42f-22b9-55ad-8ecb-6d8bd4fac979', 2, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('cc3ef42f-22b9-55ad-8ecb-6d8bd4fac979', 3, 'L', 'AVAILABLE', now()) on conflict do nothing;
insert into product_garment_type (product_id, garment_type) values ('cc3ef42f-22b9-55ad-8ecb-6d8bd4fac979', 'DRESS') on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('4d57b1cb-e39c-5cb1-963e-80163a9a131d', 'ZARA', 'z12', 'Zara', 'Robe portefeuille satinée', 'DRESSES', 'WOMEN', 3995, '/mock/products/z12.svg', 'https://www.zara.com/fr/', true, now() - interval '7 days 12 minutes', now() - interval '7 days 12 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('4d57b1cb-e39c-5cb1-963e-80163a9a131d', 0, 'XS', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('4d57b1cb-e39c-5cb1-963e-80163a9a131d', 1, 'S', 'UNAVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('4d57b1cb-e39c-5cb1-963e-80163a9a131d', 2, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('4d57b1cb-e39c-5cb1-963e-80163a9a131d', 3, 'L', 'UNAVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('4d57b1cb-e39c-5cb1-963e-80163a9a131d', 4, 'XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product_garment_type (product_id, garment_type) values ('4d57b1cb-e39c-5cb1-963e-80163a9a131d', 'DRESS') on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('b7efbd66-b0e5-53b3-aa9d-b7d3311011ff', 'ZARA', 'z13', 'Zara', 'Jupe longue plissée', 'SKIRTS', 'WOMEN', 3595, '/mock/products/z13.svg', 'https://www.zara.com/fr/', true, now() - interval '4 days 13 minutes', now() - interval '4 days 13 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('b7efbd66-b0e5-53b3-aa9d-b7d3311011ff', 0, 'XS', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('b7efbd66-b0e5-53b3-aa9d-b7d3311011ff', 1, 'S', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('b7efbd66-b0e5-53b3-aa9d-b7d3311011ff', 2, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('b7efbd66-b0e5-53b3-aa9d-b7d3311011ff', 3, 'L', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('b7efbd66-b0e5-53b3-aa9d-b7d3311011ff', 4, 'XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product_garment_type (product_id, garment_type) values ('b7efbd66-b0e5-53b3-aa9d-b7d3311011ff', 'SKIRT') on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('e8382bc6-eef4-53ae-8675-344330577b1f', 'ZARA', 'z14', 'Zara', 'Jupe-short en lin', 'SKIRTS', 'WOMEN', 2595, '/mock/products/z14.svg', 'https://www.zara.com/fr/', true, now() - interval '22 days 14 minutes', now() - interval '22 days 14 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('e8382bc6-eef4-53ae-8675-344330577b1f', 0, 'XS', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('e8382bc6-eef4-53ae-8675-344330577b1f', 1, 'S', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('e8382bc6-eef4-53ae-8675-344330577b1f', 2, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('e8382bc6-eef4-53ae-8675-344330577b1f', 3, 'L', 'AVAILABLE', now()) on conflict do nothing;
insert into product_garment_type (product_id, garment_type) values ('e8382bc6-eef4-53ae-8675-344330577b1f', 'SKIRT') on conflict do nothing;
insert into product_garment_type (product_id, garment_type) values ('e8382bc6-eef4-53ae-8675-344330577b1f', 'SHORTS') on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('fd4ab0d4-ff85-51be-98cd-2334ebf43e1d', 'ZARA', 'z15', 'Zara', 'Baskets en toile', 'SHOES', 'UNISEX', 3595, '/mock/products/z15.svg', 'https://www.zara.com/fr/', false, now() - interval '11 days 15 minutes', now() - interval '11 days 15 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('fd4ab0d4-ff85-51be-98cd-2334ebf43e1d', 0, '36', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('fd4ab0d4-ff85-51be-98cd-2334ebf43e1d', 1, '37', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('fd4ab0d4-ff85-51be-98cd-2334ebf43e1d', 2, '38', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('fd4ab0d4-ff85-51be-98cd-2334ebf43e1d', 3, '39', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('fd4ab0d4-ff85-51be-98cd-2334ebf43e1d', 4, '40', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('fd4ab0d4-ff85-51be-98cd-2334ebf43e1d', 5, '41', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('fd4ab0d4-ff85-51be-98cd-2334ebf43e1d', 6, '42', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('fd4ab0d4-ff85-51be-98cd-2334ebf43e1d', 7, '43', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('fd4ab0d4-ff85-51be-98cd-2334ebf43e1d', 8, '44', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('fd4ab0d4-ff85-51be-98cd-2334ebf43e1d', 9, '45', 'AVAILABLE', now()) on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('f993a844-20ca-567e-9027-672cd511a682', 'ZARA', 'z16', 'Zara', 'Bottes à talon', 'SHOES', 'WOMEN', 6995, '/mock/products/z16.svg', 'https://www.zara.com/fr/', false, now() - interval '5 days 16 minutes', now() - interval '5 days 16 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('f993a844-20ca-567e-9027-672cd511a682', 0, '36', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('f993a844-20ca-567e-9027-672cd511a682', 1, '37', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('f993a844-20ca-567e-9027-672cd511a682', 2, '38', 'UNAVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('f993a844-20ca-567e-9027-672cd511a682', 3, '39', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('f993a844-20ca-567e-9027-672cd511a682', 4, '40', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('f993a844-20ca-567e-9027-672cd511a682', 5, '41', 'AVAILABLE', now()) on conflict do nothing;
insert into product_garment_type (product_id, garment_type) values ('f993a844-20ca-567e-9027-672cd511a682', 'HEELS') on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('29f74b7a-0a2c-542b-a3dd-21ba702d702a', 'ZARA', 'z17', 'Zara', 'Derbies en cuir', 'SHOES', 'MEN', 5995, '/mock/products/z17.svg', 'https://www.zara.com/fr/', false, now() - interval '9 days 17 minutes', now() - interval '9 days 17 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('29f74b7a-0a2c-542b-a3dd-21ba702d702a', 0, '40', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('29f74b7a-0a2c-542b-a3dd-21ba702d702a', 1, '41', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('29f74b7a-0a2c-542b-a3dd-21ba702d702a', 2, '42', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('29f74b7a-0a2c-542b-a3dd-21ba702d702a', 3, '43', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('29f74b7a-0a2c-542b-a3dd-21ba702d702a', 4, '44', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('29f74b7a-0a2c-542b-a3dd-21ba702d702a', 5, '45', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('29f74b7a-0a2c-542b-a3dd-21ba702d702a', 6, '46', 'AVAILABLE', now()) on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('b9257326-e2bc-5ee5-b50c-f06a4cc37d2a', 'ZARA', 'z18', 'Zara', 'Sac porté épaule en cuir', 'ACCESSORIES', 'WOMEN', 4995, '/mock/products/z18.svg', 'https://www.zara.com/fr/', false, now() - interval '2 days 18 minutes', now() - interval '2 days 18 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('b9257326-e2bc-5ee5-b50c-f06a4cc37d2a', 0, 'TU', 'AVAILABLE', now()) on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('0f8cbb9f-aff7-5652-985a-7148a092ebfc', 'ZARA', 'z19', 'Zara', 'Ceinture en cuir', 'ACCESSORIES', 'MEN', 1995, '/mock/products/z19.svg', 'https://www.zara.com/fr/', false, now() - interval '19 days 19 minutes', now() - interval '19 days 19 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('0f8cbb9f-aff7-5652-985a-7148a092ebfc', 0, 'TU', 'AVAILABLE', now()) on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('7a034890-e0d0-5e91-aa89-64b79279beaa', 'ZARA', 'z20', 'Zara', 'Bonnet en maille côtelée', 'ACCESSORIES', 'UNISEX', 1595, '/mock/products/z20.svg', 'https://www.zara.com/fr/', false, now() - interval '12 days 20 minutes', now() - interval '12 days 20 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('7a034890-e0d0-5e91-aa89-64b79279beaa', 0, 'TU', 'UNAVAILABLE', now()) on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('e086e081-d1d7-5c4a-a265-629aab2e591f', 'UNIQLO', 'u01', 'Uniqlo U', 'T-shirt col rond AIRism coton', 'TOPS', 'UNISEX', 1990, '/mock/products/u01.svg', 'https://www.uniqlo.com/fr/', true, now() - interval '3 days 1 minutes', now() - interval '3 days 1 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('e086e081-d1d7-5c4a-a265-629aab2e591f', 0, 'XXS', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('e086e081-d1d7-5c4a-a265-629aab2e591f', 1, 'XS', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('e086e081-d1d7-5c4a-a265-629aab2e591f', 2, 'S', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('e086e081-d1d7-5c4a-a265-629aab2e591f', 3, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('e086e081-d1d7-5c4a-a265-629aab2e591f', 4, 'L', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('e086e081-d1d7-5c4a-a265-629aab2e591f', 5, 'XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('e086e081-d1d7-5c4a-a265-629aab2e591f', 6, 'XXL', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('e086e081-d1d7-5c4a-a265-629aab2e591f', 7, '3XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('7df789ee-2e56-5e20-a48d-9923a710a0b0', 'UNIQLO', 'u02', 'Uniqlo', 'Pull en laine mérinos', 'TOPS', 'MEN', 3990, '/mock/products/u02.svg', 'https://www.uniqlo.com/fr/', true, now() - interval '2 days 2 minutes', now() - interval '2 days 2 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('7df789ee-2e56-5e20-a48d-9923a710a0b0', 0, 'S', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('7df789ee-2e56-5e20-a48d-9923a710a0b0', 1, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('7df789ee-2e56-5e20-a48d-9923a710a0b0', 2, 'L', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('7df789ee-2e56-5e20-a48d-9923a710a0b0', 3, 'XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('7df789ee-2e56-5e20-a48d-9923a710a0b0', 4, 'XXL', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('7df789ee-2e56-5e20-a48d-9923a710a0b0', 5, '3XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('7df789ee-2e56-5e20-a48d-9923a710a0b0', 6, '4XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('3178d21f-0c6c-58c8-b775-854a9a455e25', 'UNIQLO', 'u03', 'Uniqlo', 'Doudoune légère sans couture', 'TOPS', 'WOMEN', 6990, '/mock/products/u03.svg', 'https://www.uniqlo.com/fr/', true, now() - interval '4 days 3 minutes', now() - interval '4 days 3 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('3178d21f-0c6c-58c8-b775-854a9a455e25', 0, 'XS', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('3178d21f-0c6c-58c8-b775-854a9a455e25', 1, 'S', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('3178d21f-0c6c-58c8-b775-854a9a455e25', 2, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('3178d21f-0c6c-58c8-b775-854a9a455e25', 3, 'L', 'UNAVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('3178d21f-0c6c-58c8-b775-854a9a455e25', 4, 'XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('b996495b-8683-5548-b0e5-3b831564e2d9', 'UNIQLO', 'u04', 'Uniqlo', 'Chemise en flanelle', 'TOPS', 'MEN', 2990, '/mock/products/u04.svg', 'https://www.uniqlo.com/fr/', true, now() - interval '10 days 4 minutes', now() - interval '10 days 4 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('b996495b-8683-5548-b0e5-3b831564e2d9', 0, 'S', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('b996495b-8683-5548-b0e5-3b831564e2d9', 1, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('b996495b-8683-5548-b0e5-3b831564e2d9', 2, 'L', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('b996495b-8683-5548-b0e5-3b831564e2d9', 3, 'XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('b996495b-8683-5548-b0e5-3b831564e2d9', 4, 'XXL', 'AVAILABLE', now()) on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('4b2056a6-6c2f-538a-8751-b6b5fe7c7c00', 'UNIQLO', 'u05', 'Uniqlo', 'Cardigan en cachemire', 'TOPS', 'WOMEN', 9990, '/mock/products/u05.svg', 'https://www.uniqlo.com/fr/', true, now() - interval '6 days 5 minutes', now() - interval '6 days 5 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('4b2056a6-6c2f-538a-8751-b6b5fe7c7c00', 0, 'XS', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('4b2056a6-6c2f-538a-8751-b6b5fe7c7c00', 1, 'S', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('4b2056a6-6c2f-538a-8751-b6b5fe7c7c00', 2, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('4b2056a6-6c2f-538a-8751-b6b5fe7c7c00', 3, 'L', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('4b2056a6-6c2f-538a-8751-b6b5fe7c7c00', 4, 'XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('64ea4b52-0c73-5109-a01e-dc0627f915b2', 'UNIQLO', 'u06', 'Uniqlo U', 'Sweat en molleton épais', 'TOPS', 'UNISEX', 3990, '/mock/products/u06.svg', 'https://www.uniqlo.com/fr/', true, now() - interval '8 days 6 minutes', now() - interval '8 days 6 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('64ea4b52-0c73-5109-a01e-dc0627f915b2', 0, 'XS', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('64ea4b52-0c73-5109-a01e-dc0627f915b2', 1, 'S', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('64ea4b52-0c73-5109-a01e-dc0627f915b2', 2, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('64ea4b52-0c73-5109-a01e-dc0627f915b2', 3, 'L', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('64ea4b52-0c73-5109-a01e-dc0627f915b2', 4, 'XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('64ea4b52-0c73-5109-a01e-dc0627f915b2', 5, 'XXL', 'AVAILABLE', now()) on conflict do nothing;
insert into product_garment_type (product_id, garment_type) values ('64ea4b52-0c73-5109-a01e-dc0627f915b2', 'HOODIE') on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('14496e10-4327-58a8-855c-6da0b8827565', 'UNIQLO', 'u07', 'Uniqlo', 'Parka hybride', 'TOPS', 'MEN', 7990, '/mock/products/u07.svg', 'https://www.uniqlo.com/fr/', true, now() - interval '1 days 7 minutes', now() - interval '1 days 7 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('14496e10-4327-58a8-855c-6da0b8827565', 0, 'S', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('14496e10-4327-58a8-855c-6da0b8827565', 1, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('14496e10-4327-58a8-855c-6da0b8827565', 2, 'L', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('14496e10-4327-58a8-855c-6da0b8827565', 3, 'XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('6e3ab531-c744-5ffd-aca9-2d779fb07b74', 'UNIQLO', 'u08', 'Uniqlo', 'Pantalon chino slim', 'BOTTOMS', 'MEN', 3990, '/mock/products/u08.svg', 'https://www.uniqlo.com/fr/', true, now() - interval '7 days 8 minutes', now() - interval '7 days 8 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('6e3ab531-c744-5ffd-aca9-2d779fb07b74', 0, 'S', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('6e3ab531-c744-5ffd-aca9-2d779fb07b74', 1, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('6e3ab531-c744-5ffd-aca9-2d779fb07b74', 2, 'L', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('6e3ab531-c744-5ffd-aca9-2d779fb07b74', 3, 'XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('6e3ab531-c744-5ffd-aca9-2d779fb07b74', 4, 'XXL', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('6e3ab531-c744-5ffd-aca9-2d779fb07b74', 5, '3XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('80afc248-5dca-57bd-aeeb-23c134584b34', 'UNIQLO', 'u09', 'Uniqlo', 'Jean ultra stretch', 'BOTTOMS', 'WOMEN', 3990, '/mock/products/u09.svg', 'https://www.uniqlo.com/fr/', true, now() - interval '5 days 9 minutes', now() - interval '5 days 9 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('80afc248-5dca-57bd-aeeb-23c134584b34', 0, 'XXS', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('80afc248-5dca-57bd-aeeb-23c134584b34', 1, 'XS', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('80afc248-5dca-57bd-aeeb-23c134584b34', 2, 'S', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('80afc248-5dca-57bd-aeeb-23c134584b34', 3, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('80afc248-5dca-57bd-aeeb-23c134584b34', 4, 'L', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('80afc248-5dca-57bd-aeeb-23c134584b34', 5, 'XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('80afc248-5dca-57bd-aeeb-23c134584b34', 6, 'XXL', 'AVAILABLE', now()) on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('cedd2051-d9fe-5c84-abb0-2eccaa654f10', 'UNIQLO', 'u10', 'Uniqlo', 'Pantalon large plissé', 'BOTTOMS', 'WOMEN', 3990, '/mock/products/u10.svg', 'https://www.uniqlo.com/fr/', true, now() - interval '12 days 10 minutes', now() - interval '12 days 10 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('cedd2051-d9fe-5c84-abb0-2eccaa654f10', 0, 'XS', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('cedd2051-d9fe-5c84-abb0-2eccaa654f10', 1, 'S', 'UNAVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('cedd2051-d9fe-5c84-abb0-2eccaa654f10', 2, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('cedd2051-d9fe-5c84-abb0-2eccaa654f10', 3, 'L', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('cedd2051-d9fe-5c84-abb0-2eccaa654f10', 4, 'XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('b4a6482f-9a9d-525a-8119-7ae9f789ffeb', 'UNIQLO', 'u11', 'Uniqlo', 'Short chino', 'BOTTOMS', 'MEN', 2490, '/mock/products/u11.svg', 'https://www.uniqlo.com/fr/', true, now() - interval '28 days 11 minutes', now() - interval '28 days 11 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('b4a6482f-9a9d-525a-8119-7ae9f789ffeb', 0, 'S', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('b4a6482f-9a9d-525a-8119-7ae9f789ffeb', 1, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('b4a6482f-9a9d-525a-8119-7ae9f789ffeb', 2, 'L', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('b4a6482f-9a9d-525a-8119-7ae9f789ffeb', 3, 'XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product_garment_type (product_id, garment_type) values ('b4a6482f-9a9d-525a-8119-7ae9f789ffeb', 'SHORTS') on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('1a352eb1-1209-5988-b046-460f698e3494', 'UNIQLO', 'u12', 'Uniqlo', 'Jogger en molleton', 'BOTTOMS', 'UNISEX', 2990, '/mock/products/u12.svg', 'https://www.uniqlo.com/fr/', true, now() - interval '9 days 12 minutes', now() - interval '9 days 12 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('1a352eb1-1209-5988-b046-460f698e3494', 0, 'XS', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('1a352eb1-1209-5988-b046-460f698e3494', 1, 'S', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('1a352eb1-1209-5988-b046-460f698e3494', 2, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('1a352eb1-1209-5988-b046-460f698e3494', 3, 'L', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('1a352eb1-1209-5988-b046-460f698e3494', 4, 'XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('1a352eb1-1209-5988-b046-460f698e3494', 5, 'XXL', 'AVAILABLE', now()) on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('b81ddba8-c104-576f-8652-dd3c33f4bcb1', 'UNIQLO', 'u13', 'Uniqlo', 'Robe en jersey à manches courtes', 'DRESSES', 'WOMEN', 2990, '/mock/products/u13.svg', 'https://www.uniqlo.com/fr/', true, now() - interval '15 days 13 minutes', now() - interval '15 days 13 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('b81ddba8-c104-576f-8652-dd3c33f4bcb1', 0, 'XS', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('b81ddba8-c104-576f-8652-dd3c33f4bcb1', 1, 'S', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('b81ddba8-c104-576f-8652-dd3c33f4bcb1', 2, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('b81ddba8-c104-576f-8652-dd3c33f4bcb1', 3, 'L', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('b81ddba8-c104-576f-8652-dd3c33f4bcb1', 4, 'XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('b81ddba8-c104-576f-8652-dd3c33f4bcb1', 5, 'XXL', 'AVAILABLE', now()) on conflict do nothing;
insert into product_garment_type (product_id, garment_type) values ('b81ddba8-c104-576f-8652-dd3c33f4bcb1', 'DRESS') on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('c3e5d58f-d51b-5c9f-b0ac-61af56b58bc4', 'UNIQLO', 'u14', 'Uniqlo', 'Robe chemise en flanelle', 'DRESSES', 'WOMEN', 3990, '/mock/products/u14.svg', 'https://www.uniqlo.com/fr/', true, now() - interval '6 days 14 minutes', now() - interval '6 days 14 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('c3e5d58f-d51b-5c9f-b0ac-61af56b58bc4', 0, 'XS', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('c3e5d58f-d51b-5c9f-b0ac-61af56b58bc4', 1, 'S', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('c3e5d58f-d51b-5c9f-b0ac-61af56b58bc4', 2, 'M', 'UNAVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('c3e5d58f-d51b-5c9f-b0ac-61af56b58bc4', 3, 'L', 'UNAVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('c3e5d58f-d51b-5c9f-b0ac-61af56b58bc4', 4, 'XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product_garment_type (product_id, garment_type) values ('c3e5d58f-d51b-5c9f-b0ac-61af56b58bc4', 'DRESS') on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('d2c7abe7-b3dd-54a0-acfb-edf4ecdb12dc', 'UNIQLO', 'u15', 'Uniqlo', 'Jupe plissée longue', 'SKIRTS', 'WOMEN', 3990, '/mock/products/u15.svg', 'https://www.uniqlo.com/fr/', true, now() - interval '3 days 15 minutes', now() - interval '3 days 15 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('d2c7abe7-b3dd-54a0-acfb-edf4ecdb12dc', 0, 'XS', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('d2c7abe7-b3dd-54a0-acfb-edf4ecdb12dc', 1, 'S', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('d2c7abe7-b3dd-54a0-acfb-edf4ecdb12dc', 2, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('d2c7abe7-b3dd-54a0-acfb-edf4ecdb12dc', 3, 'L', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('d2c7abe7-b3dd-54a0-acfb-edf4ecdb12dc', 4, 'XL', 'AVAILABLE', now()) on conflict do nothing;
insert into product_garment_type (product_id, garment_type) values ('d2c7abe7-b3dd-54a0-acfb-edf4ecdb12dc', 'SKIRT') on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('f99dd9f6-3842-5830-9cc1-b0f290367499', 'UNIQLO', 'u16', 'Uniqlo', 'Jupe trapèze en velours', 'SKIRTS', 'WOMEN', 2990, '/mock/products/u16.svg', 'https://www.uniqlo.com/fr/', true, now() - interval '17 days 16 minutes', now() - interval '17 days 16 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('f99dd9f6-3842-5830-9cc1-b0f290367499', 0, 'XS', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('f99dd9f6-3842-5830-9cc1-b0f290367499', 1, 'S', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('f99dd9f6-3842-5830-9cc1-b0f290367499', 2, 'M', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('f99dd9f6-3842-5830-9cc1-b0f290367499', 3, 'L', 'AVAILABLE', now()) on conflict do nothing;
insert into product_garment_type (product_id, garment_type) values ('f99dd9f6-3842-5830-9cc1-b0f290367499', 'SKIRT') on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('0b88eb17-0b56-56e1-888e-a0c1c0c1b566', 'UNIQLO', 'u17', 'Uniqlo', 'Baskets en toile légère', 'SHOES', 'UNISEX', 2990, '/mock/products/u17.svg', 'https://www.uniqlo.com/fr/', false, now() - interval '8 days 17 minutes', now() - interval '8 days 17 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('0b88eb17-0b56-56e1-888e-a0c1c0c1b566', 0, '36', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('0b88eb17-0b56-56e1-888e-a0c1c0c1b566', 1, '37', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('0b88eb17-0b56-56e1-888e-a0c1c0c1b566', 2, '38', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('0b88eb17-0b56-56e1-888e-a0c1c0c1b566', 3, '39', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('0b88eb17-0b56-56e1-888e-a0c1c0c1b566', 4, '40', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('0b88eb17-0b56-56e1-888e-a0c1c0c1b566', 5, '41', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('0b88eb17-0b56-56e1-888e-a0c1c0c1b566', 6, '42', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('0b88eb17-0b56-56e1-888e-a0c1c0c1b566', 7, '43', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('0b88eb17-0b56-56e1-888e-a0c1c0c1b566', 8, '44', 'AVAILABLE', now()) on conflict do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('0b88eb17-0b56-56e1-888e-a0c1c0c1b566', 9, '45', 'UNAVAILABLE', now()) on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('06457b73-c695-5cea-8cb1-329305058d1f', 'UNIQLO', 'u18', 'Uniqlo', 'Sac banane en nylon', 'ACCESSORIES', 'UNISEX', 1990, '/mock/products/u18.svg', 'https://www.uniqlo.com/fr/', false, now() - interval '11 days 18 minutes', now() - interval '11 days 18 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('06457b73-c695-5cea-8cb1-329305058d1f', 0, 'TU', 'AVAILABLE', now()) on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('8f5dbaa9-15e1-5dc3-816d-f880c28a0fdc', 'UNIQLO', 'u19', 'Uniqlo', 'Écharpe en cachemire', 'ACCESSORIES', 'UNISEX', 3990, '/mock/products/u19.svg', 'https://www.uniqlo.com/fr/', false, now() - interval '4 days 19 minutes', now() - interval '4 days 19 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('8f5dbaa9-15e1-5dc3-816d-f880c28a0fdc', 0, 'TU', 'AVAILABLE', now()) on conflict do nothing;
insert into product (id, retailer, external_ref, brand, name, category, gender, price_cents, image_url, retailer_url, try_on_eligible, published_at, created_at, updated_at)
values ('159c835b-e7e0-5df4-8fc5-99cd80142c52', 'UNIQLO', 'u20', 'Uniqlo', 'Tote bag en toile', 'ACCESSORIES', 'UNISEX', 1490, '/mock/products/u20.svg', 'https://www.uniqlo.com/fr/', false, now() - interval '21 days 20 minutes', now() - interval '21 days 20 minutes', now())
on conflict (retailer, external_ref) do nothing;
insert into product_variant (product_id, position, size, availability, checked_at) values ('159c835b-e7e0-5df4-8fc5-99cd80142c52', 0, 'TU', 'AVAILABLE', now()) on conflict do nothing;

-- Équipe (mot de passe commun : skim1234)
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('0b0d559c-795d-5f3c-ad8e-3200152678b0', 'cedric@skim.app', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Cédric', 'ADMIN', null, false, 'fr', false, now() - interval '60 days 0 minutes', now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('7289e930-e9af-51b8-81ee-69d371ae7694', 'axel@skim.app', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Axel', 'ADMIN', null, false, 'fr', false, now() - interval '60 days 0 minutes', now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('c508ca2e-749c-5f7a-9d49-341fa6907081', 'lea@skim.app', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Léa', 'CURATOR', null, false, 'fr', false, now() - interval '60 days 0 minutes', now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('cb2922ef-149d-5ff4-ada7-06f2fb0427e8', 'sacha@skim.app', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Sacha', 'CURATOR', null, false, 'fr', false, now() - interval '60 days 0 minutes', now())
on conflict do nothing;

-- Abonnés Premium (dont 2 testeurs) ; Inès est le compte de démonstration du client (demo@skim.app)
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('39fda081-2679-548a-b494-0c4be4d9bc74', 'demo@skim.app', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Inès', 'USER', 'PREMIUM', false, 'fr', true, now() - interval '40 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('39fda081-2679-548a-b494-0c4be4d9bc74', 7, '{"gender":"FEMALE","heightCm":168,"weightKg":60}'::jsonb, '{"tops":["S","M"],"bottoms":["S","M"],"shoes":[38,39]}'::jsonb, '{"items":["TIGHT_SHOULDERS","SEE_THROUGH","NON_STRETCH_WAIST"],"other":""}'::jsonb, '{"likedOutfitIds":["o01","o05","o09","o13","o17","o19"],"dislikedOutfitIds":["o03","o12","o15"],"neverWorn":["SHORTS","CROP_TOP"]}'::jsonb, '{"OFFICE":40,"REMOTE":30,"NIGHT_OUT":10,"CASUAL_SPORT":10,"STREETWEAR":10}'::jsonb, '{"barriers":["FIT_UNCERTAINTY","NO_TIME"],"monthlyByCategory":{"TOPS":8000,"BOTTOMS":6000,"SHOES":5000,"ACCESSORIES":3000,"DRESSES":6000,"SKIRTS":4000}}'::jsonb, '{"liked":["COS","Uniqlo","Zara","Arket"],"avoided":["Bershka"],"behavior":"PLANNED","mainFrustration":"SIZE_INCONSISTENCY"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('0cd786c8-13ba-5a0b-b412-ba55be5239ec', 'nora@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Nora', 'USER', 'PREMIUM', false, 'fr', true, now() - interval '33 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('0cd786c8-13ba-5a0b-b412-ba55be5239ec', 7, '{"gender":"FEMALE","heightCm":162,"weightKg":52}'::jsonb, '{"tops":["XS","S"],"bottoms":["XS","S"],"shoes":[37]}'::jsonb, '{"items":["TOO_LONG","CLINGS_WRONG_PLACE"],"other":""}'::jsonb, '{"likedOutfitIds":["o02","o06","o10","o14","o17"],"dislikedOutfitIds":["o01","o08"],"neverWorn":["HEELS","TANK_TOP"]}'::jsonb, '{"OFFICE":0,"REMOTE":50,"NIGHT_OUT":10,"CASUAL_SPORT":20,"STREETWEAR":20}'::jsonb, '{"barriers":["TOO_MUCH_CHOICE"],"monthlyByCategory":{"TOPS":5000,"BOTTOMS":5000,"SHOES":6000,"ACCESSORIES":2000,"DRESSES":4000,"SKIRTS":3000}}'::jsonb, '{"liked":["Weekday","Uniqlo","Monki"],"avoided":["Topshop"],"behavior":"WHEN_NEEDED","mainFrustration":"TOO_MANY_OPTIONS"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('a6133fff-c4e8-5e2a-891f-d49b00016357', 'malik@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Malik', 'USER', 'PREMIUM', false, 'fr', true, now() - interval '26 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('a6133fff-c4e8-5e2a-891f-d49b00016357', 7, '{"gender":"MALE","heightCm":183,"weightKg":80}'::jsonb, '{"tops":["L","XL"],"bottoms":["L"],"shoes":[43,44]}'::jsonb, '{"items":["TIGHT_SHOULDERS","NON_BREATHABLE_FABRIC"],"other":""}'::jsonb, '{"likedOutfitIds":["o01","o08","o09","o13","o16"],"dislikedOutfitIds":["o03","o12","o15"],"neverWorn":["HOODIE","SHORTS"]}'::jsonb, '{"OFFICE":50,"REMOTE":10,"NIGHT_OUT":20,"CASUAL_SPORT":20,"STREETWEAR":0}'::jsonb, '{"barriers":["NO_TIME"],"monthlyByCategory":{"TOPS":7000,"BOTTOMS":5000,"SHOES":8000,"ACCESSORIES":2500}}'::jsonb, '{"liked":["COS","Massimo Dutti","Uniqlo"],"avoided":["Collusion"],"behavior":"PLANNED","mainFrustration":"QUALITY"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('eca4adf0-68b7-5ac7-8c80-c4a2d349ef69', 'jeanne@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Jeanne', 'USER', 'PREMIUM', false, 'fr', true, now() - interval '47 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('eca4adf0-68b7-5ac7-8c80-c4a2d349ef69', 7, '{"gender":"FEMALE","heightCm":171,"weightKg":74}'::jsonb, '{"tops":["M","L"],"bottoms":["L"],"shoes":[39,40]}'::jsonb, '{"items":["NON_STRETCH_WAIST","TOO_SHORT","SEE_THROUGH"],"other":""}'::jsonb, '{"likedOutfitIds":["o05","o09","o11","o19"],"dislikedOutfitIds":["o06","o10","o14"],"neverWorn":["CROP_TOP","SHORTS","LEGGINGS"]}'::jsonb, '{"OFFICE":60,"REMOTE":20,"NIGHT_OUT":10,"CASUAL_SPORT":10,"STREETWEAR":0}'::jsonb, '{"barriers":["PRICE","FIT_UNCERTAINTY"],"monthlyByCategory":{"TOPS":4000,"BOTTOMS":4000,"SHOES":4000,"ACCESSORIES":1500,"DRESSES":4000,"SKIRTS":3000}}'::jsonb, '{"liked":["Uniqlo","Mango","Sézane"],"avoided":["Weekday"],"behavior":"SALES_ONLY","mainFrustration":"SIZE_INCONSISTENCY"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('bada6588-8810-5f2a-9802-800049e64403', 'hugo@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Hugo', 'USER', 'PREMIUM', false, 'fr', true, now() - interval '19 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('bada6588-8810-5f2a-9802-800049e64403', 7, '{"gender":"MALE","heightCm":176,"weightKg":70}'::jsonb, '{"tops":["M"],"bottoms":["M"],"shoes":[42]}'::jsonb, '{"items":["TOO_LONG"],"other":""}'::jsonb, '{"likedOutfitIds":["o02","o03","o07","o12","o15"],"dislikedOutfitIds":["o01","o08","o18"],"neverWorn":["SUIT","TURTLENECK"]}'::jsonb, '{"OFFICE":0,"REMOTE":20,"NIGHT_OUT":10,"CASUAL_SPORT":30,"STREETWEAR":40}'::jsonb, '{"barriers":["UNSURE_OF_STYLE"],"monthlyByCategory":{"TOPS":6000,"BOTTOMS":5000,"SHOES":9000,"ACCESSORIES":3000}}'::jsonb, '{"liked":["Collusion","Nike","Uniqlo U"],"avoided":["Massimo Dutti"],"behavior":"IMPULSE","mainFrustration":"NOTHING_FITS_STYLE"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('5c687f5e-0fd2-5db0-987e-2e1f77d71e68', 'leonie@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Léonie', 'USER', 'PREMIUM', false, 'fr', true, now() - interval '22 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('5c687f5e-0fd2-5db0-987e-2e1f77d71e68', 7, '{"gender":"FEMALE","heightCm":158,"weightKg":68}'::jsonb, '{"tops":["L","XL"],"bottoms":["XL"],"shoes":[40,41]}'::jsonb, '{"items":["CLINGS_WRONG_PLACE","TIGHT_SHOULDERS"],"other":"Pas de col montant"}'::jsonb, '{"likedOutfitIds":["o09","o13","o17","o19"],"dislikedOutfitIds":["o10","o20"],"neverWorn":["DRESS","HEELS"]}'::jsonb, '{"OFFICE":30,"REMOTE":30,"NIGHT_OUT":10,"CASUAL_SPORT":30,"STREETWEAR":0}'::jsonb, '{"barriers":["FIT_UNCERTAINTY","RETURNS_HASSLE"],"monthlyByCategory":{"TOPS":6000,"BOTTOMS":6000,"SHOES":5000,"ACCESSORIES":3000,"SKIRTS":4000}}'::jsonb, '{"liked":["Uniqlo","COS","Arket"],"avoided":["Weekday"],"behavior":"PLANNED","mainFrustration":"SIZE_INCONSISTENCY"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('9c12052b-58b2-5f08-909a-39a929d23229', 'yanis@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Yanis', 'USER', 'PREMIUM', false, 'fr', true, now() - interval '16 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('9c12052b-58b2-5f08-909a-39a929d23229', 7, '{"gender":"MALE","heightCm":170,"weightKg":62}'::jsonb, '{"tops":["S","M"],"bottoms":["S"],"shoes":[41]}'::jsonb, '{"items":["TOO_LONG","NON_BREATHABLE_FABRIC"],"other":""}'::jsonb, '{"likedOutfitIds":["o02","o07","o11","o16"],"dislikedOutfitIds":["o01","o04"],"neverWorn":["SUIT"]}'::jsonb, '{"OFFICE":0,"REMOTE":40,"NIGHT_OUT":10,"CASUAL_SPORT":20,"STREETWEAR":30}'::jsonb, '{"barriers":["NO_TIME","SUSTAINABILITY"],"monthlyByCategory":{"TOPS":4000,"BOTTOMS":4000,"SHOES":6000,"ACCESSORIES":2000}}'::jsonb, '{"liked":["Uniqlo","Weekday","Arket"],"avoided":["Zara"],"behavior":"RARELY","mainFrustration":"TIME_SPENT"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('9a5342ed-a3b2-51d1-bf33-e4a9006a87c0', 'ambre@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Ambre', 'USER', 'PREMIUM', false, 'fr', true, now() - interval '54 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('9a5342ed-a3b2-51d1-bf33-e4a9006a87c0', 7, '{"gender":"FEMALE","heightCm":165,"weightKg":50}'::jsonb, '{"tops":["XXS","XS"],"bottoms":["XS"],"shoes":[36]}'::jsonb, '{"items":["TOO_LONG","NON_BREATHABLE_FABRIC"],"other":""}'::jsonb, '{"likedOutfitIds":["o07","o10","o14","o18","o20"],"dislikedOutfitIds":["o03","o12"],"neverWorn":["LEGGINGS","HOODIE"]}'::jsonb, '{"OFFICE":30,"REMOTE":20,"NIGHT_OUT":30,"CASUAL_SPORT":0,"STREETWEAR":20}'::jsonb, '{"barriers":["TOO_MUCH_CHOICE"],"monthlyByCategory":{"TOPS":9000,"BOTTOMS":7000,"SHOES":9000,"ACCESSORIES":6000,"DRESSES":9000,"SKIRTS":6000}}'::jsonb, '{"liked":["Sandro","Maje","Zara"],"avoided":["Collusion"],"behavior":"IMPULSE","mainFrustration":"QUALITY"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('6049e276-84eb-5a49-99e7-98992a50b067', 'lucas@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Lucas', 'USER', 'PREMIUM', true, 'fr', true, now() - interval '9 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('6049e276-84eb-5a49-99e7-98992a50b067', 7, '{"gender":"MALE","heightCm":170,"weightKg":62}'::jsonb, '{"tops":["S","M"],"bottoms":["S"],"shoes":[41]}'::jsonb, '{"items":["TOO_LONG","NON_BREATHABLE_FABRIC"],"other":""}'::jsonb, '{"likedOutfitIds":["o02","o07","o11","o16"],"dislikedOutfitIds":["o01","o04"],"neverWorn":["SUIT"]}'::jsonb, '{"OFFICE":0,"REMOTE":40,"NIGHT_OUT":10,"CASUAL_SPORT":20,"STREETWEAR":30}'::jsonb, '{"barriers":["NO_TIME","SUSTAINABILITY"],"monthlyByCategory":{"TOPS":4000,"BOTTOMS":4000,"SHOES":6000,"ACCESSORIES":2000}}'::jsonb, '{"liked":["Uniqlo","Weekday","Arket"],"avoided":["Zara"],"behavior":"RARELY","mainFrustration":"TIME_SPENT"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('08316949-63e4-58cb-81d2-ee944e10a313', 'sarah@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Sarah', 'USER', 'PREMIUM', true, 'fr', true, now() - interval '8 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('08316949-63e4-58cb-81d2-ee944e10a313', 7, '{"gender":"FEMALE","heightCm":162,"weightKg":52}'::jsonb, '{"tops":["XS","S"],"bottoms":["XS","S"],"shoes":[37]}'::jsonb, '{"items":["TOO_LONG","CLINGS_WRONG_PLACE"],"other":""}'::jsonb, '{"likedOutfitIds":["o02","o06","o10","o14","o17"],"dislikedOutfitIds":["o01","o08"],"neverWorn":["HEELS","TANK_TOP"]}'::jsonb, '{"OFFICE":0,"REMOTE":50,"NIGHT_OUT":10,"CASUAL_SPORT":20,"STREETWEAR":20}'::jsonb, '{"barriers":["TOO_MUCH_CHOICE"],"monthlyByCategory":{"TOPS":5000,"BOTTOMS":5000,"SHOES":6000,"ACCESSORIES":2000,"DRESSES":4000,"SKIRTS":3000}}'::jsonb, '{"liked":["Weekday","Uniqlo","Monki"],"avoided":["Topshop"],"behavior":"WHEN_NEEDED","mainFrustration":"TOO_MANY_OPTIONS"}'::jsonb, now())
on conflict do nothing;

-- Comptes gratuits
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('052b3465-cae2-55d8-8f35-1329e36a71ac', 'lina.1@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Lina', 'USER', 'FREE', false, 'fr', true, now() - interval '49 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('052b3465-cae2-55d8-8f35-1329e36a71ac', 7, '{"gender":"FEMALE","heightCm":162,"weightKg":52}'::jsonb, '{"tops":["XS","S"],"bottoms":["XS","S"],"shoes":[37]}'::jsonb, '{"items":["TOO_LONG","CLINGS_WRONG_PLACE"],"other":""}'::jsonb, '{"likedOutfitIds":["o02","o06","o10","o14","o17"],"dislikedOutfitIds":["o01","o08"],"neverWorn":["HEELS","TANK_TOP"]}'::jsonb, '{"OFFICE":0,"REMOTE":50,"NIGHT_OUT":10,"CASUAL_SPORT":20,"STREETWEAR":20}'::jsonb, '{"barriers":["TOO_MUCH_CHOICE"],"monthlyByCategory":{"TOPS":5000,"BOTTOMS":5000,"SHOES":6000,"ACCESSORIES":2000,"DRESSES":4000,"SKIRTS":3000}}'::jsonb, '{"liked":["Weekday","Uniqlo","Monki"],"avoided":["Topshop"],"behavior":"WHEN_NEEDED","mainFrustration":"TOO_MANY_OPTIONS"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('a1051759-1677-5116-951c-b571d2aefd7d', 'theo.2@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Théo', 'USER', 'FREE', false, 'fr', true, now() - interval '51 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('a1051759-1677-5116-951c-b571d2aefd7d', 7, '{"gender":"MALE","heightCm":183,"weightKg":80}'::jsonb, '{"tops":["L","XL"],"bottoms":["L"],"shoes":[43,44]}'::jsonb, '{"items":["TIGHT_SHOULDERS","NON_BREATHABLE_FABRIC"],"other":""}'::jsonb, '{"likedOutfitIds":["o01","o08","o09","o13","o16"],"dislikedOutfitIds":["o03","o12","o15"],"neverWorn":["HOODIE","SHORTS"]}'::jsonb, '{"OFFICE":50,"REMOTE":10,"NIGHT_OUT":20,"CASUAL_SPORT":20,"STREETWEAR":0}'::jsonb, '{"barriers":["NO_TIME"],"monthlyByCategory":{"TOPS":7000,"BOTTOMS":5000,"SHOES":8000,"ACCESSORIES":2500}}'::jsonb, '{"liked":["COS","Massimo Dutti","Uniqlo"],"avoided":["Collusion"],"behavior":"PLANNED","mainFrustration":"QUALITY"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('99f311bf-287b-55ca-83f5-b3f60ad25937', 'manon.3@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Manon', 'USER', 'FREE', false, 'fr', true, now() - interval '42 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('99f311bf-287b-55ca-83f5-b3f60ad25937', 7, '{"gender":"FEMALE","heightCm":171,"weightKg":74}'::jsonb, '{"tops":["M","L"],"bottoms":["L"],"shoes":[39,40]}'::jsonb, '{"items":["NON_STRETCH_WAIST","TOO_SHORT","SEE_THROUGH"],"other":""}'::jsonb, '{"likedOutfitIds":["o05","o09","o11","o19"],"dislikedOutfitIds":["o06","o10","o14"],"neverWorn":["CROP_TOP","SHORTS","LEGGINGS"]}'::jsonb, '{"OFFICE":60,"REMOTE":20,"NIGHT_OUT":10,"CASUAL_SPORT":10,"STREETWEAR":0}'::jsonb, '{"barriers":["PRICE","FIT_UNCERTAINTY"],"monthlyByCategory":{"TOPS":4000,"BOTTOMS":4000,"SHOES":4000,"ACCESSORIES":1500,"DRESSES":4000,"SKIRTS":3000}}'::jsonb, '{"liked":["Uniqlo","Mango","Sézane"],"avoided":["Weekday"],"behavior":"SALES_ONLY","mainFrustration":"SIZE_INCONSISTENCY"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('545d82cf-3d89-5d14-8d39-4dda99fe0f00', 'adam.4@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Adam', 'USER', 'FREE', false, 'fr', true, now() - interval '44 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('545d82cf-3d89-5d14-8d39-4dda99fe0f00', 7, '{"gender":"MALE","heightCm":176,"weightKg":70}'::jsonb, '{"tops":["M"],"bottoms":["M"],"shoes":[42]}'::jsonb, '{"items":["TOO_LONG"],"other":""}'::jsonb, '{"likedOutfitIds":["o02","o03","o07","o12","o15"],"dislikedOutfitIds":["o01","o08","o18"],"neverWorn":["SUIT","TURTLENECK"]}'::jsonb, '{"OFFICE":0,"REMOTE":20,"NIGHT_OUT":10,"CASUAL_SPORT":30,"STREETWEAR":40}'::jsonb, '{"barriers":["UNSURE_OF_STYLE"],"monthlyByCategory":{"TOPS":6000,"BOTTOMS":5000,"SHOES":9000,"ACCESSORIES":3000}}'::jsonb, '{"liked":["Collusion","Nike","Uniqlo U"],"avoided":["Massimo Dutti"],"behavior":"IMPULSE","mainFrustration":"NOTHING_FITS_STYLE"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('02064f69-e7a9-597f-ab29-7a84c6813974', 'chloe.5@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Chloé', 'USER', 'FREE', false, 'fr', true, now() - interval '46 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('02064f69-e7a9-597f-ab29-7a84c6813974', 7, '{"gender":"FEMALE","heightCm":158,"weightKg":68}'::jsonb, '{"tops":["L","XL"],"bottoms":["XL"],"shoes":[40,41]}'::jsonb, '{"items":["CLINGS_WRONG_PLACE","TIGHT_SHOULDERS"],"other":"Pas de col montant"}'::jsonb, '{"likedOutfitIds":["o09","o13","o17","o19"],"dislikedOutfitIds":["o10","o20"],"neverWorn":["DRESS","HEELS"]}'::jsonb, '{"OFFICE":30,"REMOTE":30,"NIGHT_OUT":10,"CASUAL_SPORT":30,"STREETWEAR":0}'::jsonb, '{"barriers":["FIT_UNCERTAINTY","RETURNS_HASSLE"],"monthlyByCategory":{"TOPS":6000,"BOTTOMS":6000,"SHOES":5000,"ACCESSORIES":3000,"SKIRTS":4000}}'::jsonb, '{"liked":["Uniqlo","COS","Arket"],"avoided":["Weekday"],"behavior":"PLANNED","mainFrustration":"SIZE_INCONSISTENCY"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('215f18c8-26b5-5d83-8e6d-f0464dc612a3', 'rayan.6@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Rayan', 'USER', 'FREE', false, 'fr', true, now() - interval '35 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('215f18c8-26b5-5d83-8e6d-f0464dc612a3', 7, '{"gender":"MALE","heightCm":170,"weightKg":62}'::jsonb, '{"tops":["S","M"],"bottoms":["S"],"shoes":[41]}'::jsonb, '{"items":["TOO_LONG","NON_BREATHABLE_FABRIC"],"other":""}'::jsonb, '{"likedOutfitIds":["o02","o07","o11","o16"],"dislikedOutfitIds":["o01","o04"],"neverWorn":["SUIT"]}'::jsonb, '{"OFFICE":0,"REMOTE":40,"NIGHT_OUT":10,"CASUAL_SPORT":20,"STREETWEAR":30}'::jsonb, '{"barriers":["NO_TIME","SUSTAINABILITY"],"monthlyByCategory":{"TOPS":4000,"BOTTOMS":4000,"SHOES":6000,"ACCESSORIES":2000}}'::jsonb, '{"liked":["Uniqlo","Weekday","Arket"],"avoided":["Zara"],"behavior":"RARELY","mainFrustration":"TIME_SPENT"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('9e7bcf11-9683-5c6f-bd4f-5c6f017c41e6', 'zoe.7@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Zoé', 'USER', 'FREE', false, 'fr', true, now() - interval '37 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('9e7bcf11-9683-5c6f-bd4f-5c6f017c41e6', 7, '{"gender":"FEMALE","heightCm":165,"weightKg":50}'::jsonb, '{"tops":["XXS","XS"],"bottoms":["XS"],"shoes":[36]}'::jsonb, '{"items":["TOO_LONG","NON_BREATHABLE_FABRIC"],"other":""}'::jsonb, '{"likedOutfitIds":["o07","o10","o14","o18","o20"],"dislikedOutfitIds":["o03","o12"],"neverWorn":["LEGGINGS","HOODIE"]}'::jsonb, '{"OFFICE":30,"REMOTE":20,"NIGHT_OUT":30,"CASUAL_SPORT":0,"STREETWEAR":20}'::jsonb, '{"barriers":["TOO_MUCH_CHOICE"],"monthlyByCategory":{"TOPS":9000,"BOTTOMS":7000,"SHOES":9000,"ACCESSORIES":6000,"DRESSES":9000,"SKIRTS":6000}}'::jsonb, '{"liked":["Sandro","Maje","Zara"],"avoided":["Collusion"],"behavior":"IMPULSE","mainFrustration":"QUALITY"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('971f83ad-7a26-5686-bcf4-28aaa5c05549', 'nathan.8@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Nathan', 'USER', 'FREE', false, 'fr', true, now() - interval '39 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('971f83ad-7a26-5686-bcf4-28aaa5c05549', 7, '{"gender":"FEMALE","heightCm":162,"weightKg":52}'::jsonb, '{"tops":["XS","S"],"bottoms":["XS","S"],"shoes":[37]}'::jsonb, '{"items":["TOO_LONG","CLINGS_WRONG_PLACE"],"other":""}'::jsonb, '{"likedOutfitIds":["o02","o06","o10","o14","o17"],"dislikedOutfitIds":["o01","o08"],"neverWorn":["HEELS","TANK_TOP"]}'::jsonb, '{"OFFICE":0,"REMOTE":50,"NIGHT_OUT":10,"CASUAL_SPORT":20,"STREETWEAR":20}'::jsonb, '{"barriers":["TOO_MUCH_CHOICE"],"monthlyByCategory":{"TOPS":5000,"BOTTOMS":5000,"SHOES":6000,"ACCESSORIES":2000,"DRESSES":4000,"SKIRTS":3000}}'::jsonb, '{"liked":["Weekday","Uniqlo","Monki"],"avoided":["Topshop"],"behavior":"WHEN_NEEDED","mainFrustration":"TOO_MANY_OPTIONS"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('2aac39e8-4558-5f52-914a-8b010f889160', 'louise.9@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Louise', 'USER', 'FREE', false, 'fr', true, now() - interval '28 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('2aac39e8-4558-5f52-914a-8b010f889160', 7, '{"gender":"MALE","heightCm":183,"weightKg":80}'::jsonb, '{"tops":["L","XL"],"bottoms":["L"],"shoes":[43,44]}'::jsonb, '{"items":["TIGHT_SHOULDERS","NON_BREATHABLE_FABRIC"],"other":""}'::jsonb, '{"likedOutfitIds":["o01","o08","o09","o13","o16"],"dislikedOutfitIds":["o03","o12","o15"],"neverWorn":["HOODIE","SHORTS"]}'::jsonb, '{"OFFICE":50,"REMOTE":10,"NIGHT_OUT":20,"CASUAL_SPORT":20,"STREETWEAR":0}'::jsonb, '{"barriers":["NO_TIME"],"monthlyByCategory":{"TOPS":7000,"BOTTOMS":5000,"SHOES":8000,"ACCESSORIES":2500}}'::jsonb, '{"liked":["COS","Massimo Dutti","Uniqlo"],"avoided":["Collusion"],"behavior":"PLANNED","mainFrustration":"QUALITY"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('52ad221e-dfe7-5137-9949-3f760c66a206', 'sami.10@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Sami', 'USER', 'FREE', false, 'fr', true, now() - interval '30 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('52ad221e-dfe7-5137-9949-3f760c66a206', 7, '{"gender":"FEMALE","heightCm":171,"weightKg":74}'::jsonb, '{"tops":["M","L"],"bottoms":["L"],"shoes":[39,40]}'::jsonb, '{"items":["NON_STRETCH_WAIST","TOO_SHORT","SEE_THROUGH"],"other":""}'::jsonb, '{"likedOutfitIds":["o05","o09","o11","o19"],"dislikedOutfitIds":["o06","o10","o14"],"neverWorn":["CROP_TOP","SHORTS","LEGGINGS"]}'::jsonb, '{"OFFICE":60,"REMOTE":20,"NIGHT_OUT":10,"CASUAL_SPORT":10,"STREETWEAR":0}'::jsonb, '{"barriers":["PRICE","FIT_UNCERTAINTY"],"monthlyByCategory":{"TOPS":4000,"BOTTOMS":4000,"SHOES":4000,"ACCESSORIES":1500,"DRESSES":4000,"SKIRTS":3000}}'::jsonb, '{"liked":["Uniqlo","Mango","Sézane"],"avoided":["Weekday"],"behavior":"SALES_ONLY","mainFrustration":"SIZE_INCONSISTENCY"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('f8f0b341-dbd0-5523-987b-5822d4a6ecd0', 'jade.11@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Jade', 'USER', 'FREE', false, 'fr', true, now() - interval '32 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('f8f0b341-dbd0-5523-987b-5822d4a6ecd0', 7, '{"gender":"MALE","heightCm":176,"weightKg":70}'::jsonb, '{"tops":["M"],"bottoms":["M"],"shoes":[42]}'::jsonb, '{"items":["TOO_LONG"],"other":""}'::jsonb, '{"likedOutfitIds":["o02","o03","o07","o12","o15"],"dislikedOutfitIds":["o01","o08","o18"],"neverWorn":["SUIT","TURTLENECK"]}'::jsonb, '{"OFFICE":0,"REMOTE":20,"NIGHT_OUT":10,"CASUAL_SPORT":30,"STREETWEAR":40}'::jsonb, '{"barriers":["UNSURE_OF_STYLE"],"monthlyByCategory":{"TOPS":6000,"BOTTOMS":5000,"SHOES":9000,"ACCESSORIES":3000}}'::jsonb, '{"liked":["Collusion","Nike","Uniqlo U"],"avoided":["Massimo Dutti"],"behavior":"IMPULSE","mainFrustration":"NOTHING_FITS_STYLE"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('449adf34-d75c-5602-b41a-fe57302e7ebb', 'enzo.12@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Enzo', 'USER', 'FREE', false, 'fr', true, now() - interval '34 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('449adf34-d75c-5602-b41a-fe57302e7ebb', 7, '{"gender":"FEMALE","heightCm":158,"weightKg":68}'::jsonb, '{"tops":["L","XL"],"bottoms":["XL"],"shoes":[40,41]}'::jsonb, '{"items":["CLINGS_WRONG_PLACE","TIGHT_SHOULDERS"],"other":"Pas de col montant"}'::jsonb, '{"likedOutfitIds":["o09","o13","o17","o19"],"dislikedOutfitIds":["o10","o20"],"neverWorn":["DRESS","HEELS"]}'::jsonb, '{"OFFICE":30,"REMOTE":30,"NIGHT_OUT":10,"CASUAL_SPORT":30,"STREETWEAR":0}'::jsonb, '{"barriers":["FIT_UNCERTAINTY","RETURNS_HASSLE"],"monthlyByCategory":{"TOPS":6000,"BOTTOMS":6000,"SHOES":5000,"ACCESSORIES":3000,"SKIRTS":4000}}'::jsonb, '{"liked":["Uniqlo","COS","Arket"],"avoided":["Weekday"],"behavior":"PLANNED","mainFrustration":"SIZE_INCONSISTENCY"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('da948538-5987-5943-810d-1af5afbd242f', 'alice.13@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Alice', 'USER', 'FREE', false, 'fr', true, now() - interval '21 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('da948538-5987-5943-810d-1af5afbd242f', 7, '{"gender":"MALE","heightCm":170,"weightKg":62}'::jsonb, '{"tops":["S","M"],"bottoms":["S"],"shoes":[41]}'::jsonb, '{"items":["TOO_LONG","NON_BREATHABLE_FABRIC"],"other":""}'::jsonb, '{"likedOutfitIds":["o02","o07","o11","o16"],"dislikedOutfitIds":["o01","o04"],"neverWorn":["SUIT"]}'::jsonb, '{"OFFICE":0,"REMOTE":40,"NIGHT_OUT":10,"CASUAL_SPORT":20,"STREETWEAR":30}'::jsonb, '{"barriers":["NO_TIME","SUSTAINABILITY"],"monthlyByCategory":{"TOPS":4000,"BOTTOMS":4000,"SHOES":6000,"ACCESSORIES":2000}}'::jsonb, '{"liked":["Uniqlo","Weekday","Arket"],"avoided":["Zara"],"behavior":"RARELY","mainFrustration":"TIME_SPENT"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('f4d13966-48a5-5dc5-8df3-ce8a1d45a5a5', 'mehdi.14@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Mehdi', 'USER', 'FREE', false, 'fr', true, now() - interval '23 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('f4d13966-48a5-5dc5-8df3-ce8a1d45a5a5', 7, '{"gender":"FEMALE","heightCm":165,"weightKg":50}'::jsonb, '{"tops":["XXS","XS"],"bottoms":["XS"],"shoes":[36]}'::jsonb, '{"items":["TOO_LONG","NON_BREATHABLE_FABRIC"],"other":""}'::jsonb, '{"likedOutfitIds":["o07","o10","o14","o18","o20"],"dislikedOutfitIds":["o03","o12"],"neverWorn":["LEGGINGS","HOODIE"]}'::jsonb, '{"OFFICE":30,"REMOTE":20,"NIGHT_OUT":30,"CASUAL_SPORT":0,"STREETWEAR":20}'::jsonb, '{"barriers":["TOO_MUCH_CHOICE"],"monthlyByCategory":{"TOPS":9000,"BOTTOMS":7000,"SHOES":9000,"ACCESSORIES":6000,"DRESSES":9000,"SKIRTS":6000}}'::jsonb, '{"liked":["Sandro","Maje","Zara"],"avoided":["Collusion"],"behavior":"IMPULSE","mainFrustration":"QUALITY"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('aca6eae8-3883-59b3-8641-9ff59d934ef2', 'rose.15@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Rose', 'USER', 'FREE', false, 'fr', true, now() - interval '25 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('aca6eae8-3883-59b3-8641-9ff59d934ef2', 7, '{"gender":"FEMALE","heightCm":162,"weightKg":52}'::jsonb, '{"tops":["XS","S"],"bottoms":["XS","S"],"shoes":[37]}'::jsonb, '{"items":["TOO_LONG","CLINGS_WRONG_PLACE"],"other":""}'::jsonb, '{"likedOutfitIds":["o02","o06","o10","o14","o17"],"dislikedOutfitIds":["o01","o08"],"neverWorn":["HEELS","TANK_TOP"]}'::jsonb, '{"OFFICE":0,"REMOTE":50,"NIGHT_OUT":10,"CASUAL_SPORT":20,"STREETWEAR":20}'::jsonb, '{"barriers":["TOO_MUCH_CHOICE"],"monthlyByCategory":{"TOPS":5000,"BOTTOMS":5000,"SHOES":6000,"ACCESSORIES":2000,"DRESSES":4000,"SKIRTS":3000}}'::jsonb, '{"liked":["Weekday","Uniqlo","Monki"],"avoided":["Topshop"],"behavior":"WHEN_NEEDED","mainFrustration":"TOO_MANY_OPTIONS"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('1587d762-2557-5525-a9b0-62efffb04cc6', 'paul.16@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Paul', 'USER', 'FREE', false, 'fr', true, now() - interval '27 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('1587d762-2557-5525-a9b0-62efffb04cc6', 7, '{"gender":"MALE","heightCm":183,"weightKg":80}'::jsonb, '{"tops":["L","XL"],"bottoms":["L"],"shoes":[43,44]}'::jsonb, '{"items":["TIGHT_SHOULDERS","NON_BREATHABLE_FABRIC"],"other":""}'::jsonb, '{"likedOutfitIds":["o01","o08","o09","o13","o16"],"dislikedOutfitIds":["o03","o12","o15"],"neverWorn":["HOODIE","SHORTS"]}'::jsonb, '{"OFFICE":50,"REMOTE":10,"NIGHT_OUT":20,"CASUAL_SPORT":20,"STREETWEAR":0}'::jsonb, '{"barriers":["NO_TIME"],"monthlyByCategory":{"TOPS":7000,"BOTTOMS":5000,"SHOES":8000,"ACCESSORIES":2500}}'::jsonb, '{"liked":["COS","Massimo Dutti","Uniqlo"],"avoided":["Collusion"],"behavior":"PLANNED","mainFrustration":"QUALITY"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('2e699c39-830f-543f-b72d-1e7af46315b5', 'inaya.17@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Inaya', 'USER', 'FREE', false, 'fr', true, now() - interval '22 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('2e699c39-830f-543f-b72d-1e7af46315b5', 7, '{"gender":"FEMALE","heightCm":171,"weightKg":74}'::jsonb, '{"tops":["M","L"],"bottoms":["L"],"shoes":[39,40]}'::jsonb, '{"items":["NON_STRETCH_WAIST","TOO_SHORT","SEE_THROUGH"],"other":""}'::jsonb, '{"likedOutfitIds":["o05","o09","o11","o19"],"dislikedOutfitIds":["o06","o10","o14"],"neverWorn":["CROP_TOP","SHORTS","LEGGINGS"]}'::jsonb, '{"OFFICE":60,"REMOTE":20,"NIGHT_OUT":10,"CASUAL_SPORT":10,"STREETWEAR":0}'::jsonb, '{"barriers":["PRICE","FIT_UNCERTAINTY"],"monthlyByCategory":{"TOPS":4000,"BOTTOMS":4000,"SHOES":4000,"ACCESSORIES":1500,"DRESSES":4000,"SKIRTS":3000}}'::jsonb, '{"liked":["Uniqlo","Mango","Sézane"],"avoided":["Weekday"],"behavior":"SALES_ONLY","mainFrustration":"SIZE_INCONSISTENCY"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('69fb899e-7fee-550b-ab73-ac06e4cdb1ec', 'tom.18@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Tom', 'USER', 'FREE', false, 'fr', true, now() - interval '14 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('69fb899e-7fee-550b-ab73-ac06e4cdb1ec', 7, '{"gender":"MALE","heightCm":176,"weightKg":70}'::jsonb, '{"tops":["M"],"bottoms":["M"],"shoes":[42]}'::jsonb, '{"items":["TOO_LONG"],"other":""}'::jsonb, '{"likedOutfitIds":["o02","o03","o07","o12","o15"],"dislikedOutfitIds":["o01","o08","o18"],"neverWorn":["SUIT","TURTLENECK"]}'::jsonb, '{"OFFICE":0,"REMOTE":20,"NIGHT_OUT":10,"CASUAL_SPORT":30,"STREETWEAR":40}'::jsonb, '{"barriers":["UNSURE_OF_STYLE"],"monthlyByCategory":{"TOPS":6000,"BOTTOMS":5000,"SHOES":9000,"ACCESSORIES":3000}}'::jsonb, '{"liked":["Collusion","Nike","Uniqlo U"],"avoided":["Massimo Dutti"],"behavior":"IMPULSE","mainFrustration":"NOTHING_FITS_STYLE"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('c007c9dc-eb28-52a4-9af0-e0532d5ce277', 'lou.19@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Lou', 'USER', 'FREE', false, 'fr', true, now() - interval '16 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('c007c9dc-eb28-52a4-9af0-e0532d5ce277', 7, '{"gender":"FEMALE","heightCm":158,"weightKg":68}'::jsonb, '{"tops":["L","XL"],"bottoms":["XL"],"shoes":[40,41]}'::jsonb, '{"items":["CLINGS_WRONG_PLACE","TIGHT_SHOULDERS"],"other":"Pas de col montant"}'::jsonb, '{"likedOutfitIds":["o09","o13","o17","o19"],"dislikedOutfitIds":["o10","o20"],"neverWorn":["DRESS","HEELS"]}'::jsonb, '{"OFFICE":30,"REMOTE":30,"NIGHT_OUT":10,"CASUAL_SPORT":30,"STREETWEAR":0}'::jsonb, '{"barriers":["FIT_UNCERTAINTY","RETURNS_HASSLE"],"monthlyByCategory":{"TOPS":6000,"BOTTOMS":6000,"SHOES":5000,"ACCESSORIES":3000,"SKIRTS":4000}}'::jsonb, '{"liked":["Uniqlo","COS","Arket"],"avoided":["Weekday"],"behavior":"PLANNED","mainFrustration":"SIZE_INCONSISTENCY"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('788cea06-696f-51f3-b27e-97dabab2e5f4', 'ilyes.20@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Ilyes', 'USER', 'FREE', false, 'fr', true, now() - interval '18 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('788cea06-696f-51f3-b27e-97dabab2e5f4', 7, '{"gender":"MALE","heightCm":170,"weightKg":62}'::jsonb, '{"tops":["S","M"],"bottoms":["S"],"shoes":[41]}'::jsonb, '{"items":["TOO_LONG","NON_BREATHABLE_FABRIC"],"other":""}'::jsonb, '{"likedOutfitIds":["o02","o07","o11","o16"],"dislikedOutfitIds":["o01","o04"],"neverWorn":["SUIT"]}'::jsonb, '{"OFFICE":0,"REMOTE":40,"NIGHT_OUT":10,"CASUAL_SPORT":20,"STREETWEAR":30}'::jsonb, '{"barriers":["NO_TIME","SUSTAINABILITY"],"monthlyByCategory":{"TOPS":4000,"BOTTOMS":4000,"SHOES":6000,"ACCESSORIES":2000}}'::jsonb, '{"liked":["Uniqlo","Weekday","Arket"],"avoided":["Zara"],"behavior":"RARELY","mainFrustration":"TIME_SPENT"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('84986597-e712-510e-93b2-f2b69f1e12dc', 'anna.21@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Anna', 'USER', 'FREE', false, 'fr', true, now() - interval '20 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('84986597-e712-510e-93b2-f2b69f1e12dc', 7, '{"gender":"FEMALE","heightCm":165,"weightKg":50}'::jsonb, '{"tops":["XXS","XS"],"bottoms":["XS"],"shoes":[36]}'::jsonb, '{"items":["TOO_LONG","NON_BREATHABLE_FABRIC"],"other":""}'::jsonb, '{"likedOutfitIds":["o07","o10","o14","o18","o20"],"dislikedOutfitIds":["o03","o12"],"neverWorn":["LEGGINGS","HOODIE"]}'::jsonb, '{"OFFICE":30,"REMOTE":20,"NIGHT_OUT":30,"CASUAL_SPORT":0,"STREETWEAR":20}'::jsonb, '{"barriers":["TOO_MUCH_CHOICE"],"monthlyByCategory":{"TOPS":9000,"BOTTOMS":7000,"SHOES":9000,"ACCESSORIES":6000,"DRESSES":9000,"SKIRTS":6000}}'::jsonb, '{"liked":["Sandro","Maje","Zara"],"avoided":["Collusion"],"behavior":"IMPULSE","mainFrustration":"QUALITY"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('e6f410e6-c32c-5c2c-ae9b-e757205513a8', 'gabriel.22@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Gabriel', 'USER', 'FREE', false, 'fr', true, now() - interval '15 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('e6f410e6-c32c-5c2c-ae9b-e757205513a8', 7, '{"gender":"FEMALE","heightCm":162,"weightKg":52}'::jsonb, '{"tops":["XS","S"],"bottoms":["XS","S"],"shoes":[37]}'::jsonb, '{"items":["TOO_LONG","CLINGS_WRONG_PLACE"],"other":""}'::jsonb, '{"likedOutfitIds":["o02","o06","o10","o14","o17"],"dislikedOutfitIds":["o01","o08"],"neverWorn":["HEELS","TANK_TOP"]}'::jsonb, '{"OFFICE":0,"REMOTE":50,"NIGHT_OUT":10,"CASUAL_SPORT":20,"STREETWEAR":20}'::jsonb, '{"barriers":["TOO_MUCH_CHOICE"],"monthlyByCategory":{"TOPS":5000,"BOTTOMS":5000,"SHOES":6000,"ACCESSORIES":2000,"DRESSES":4000,"SKIRTS":3000}}'::jsonb, '{"liked":["Weekday","Uniqlo","Monki"],"avoided":["Topshop"],"behavior":"WHEN_NEEDED","mainFrustration":"TOO_MANY_OPTIONS"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('1a24e4d5-63b4-5a71-b548-02a812628828', 'emma.23@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Emma', 'USER', 'FREE', false, 'fr', true, now() - interval '7 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('1a24e4d5-63b4-5a71-b548-02a812628828', 7, '{"gender":"MALE","heightCm":183,"weightKg":80}'::jsonb, '{"tops":["L","XL"],"bottoms":["L"],"shoes":[43,44]}'::jsonb, '{"items":["TIGHT_SHOULDERS","NON_BREATHABLE_FABRIC"],"other":""}'::jsonb, '{"likedOutfitIds":["o01","o08","o09","o13","o16"],"dislikedOutfitIds":["o03","o12","o15"],"neverWorn":["HOODIE","SHORTS"]}'::jsonb, '{"OFFICE":50,"REMOTE":10,"NIGHT_OUT":20,"CASUAL_SPORT":20,"STREETWEAR":0}'::jsonb, '{"barriers":["NO_TIME"],"monthlyByCategory":{"TOPS":7000,"BOTTOMS":5000,"SHOES":8000,"ACCESSORIES":2500}}'::jsonb, '{"liked":["COS","Massimo Dutti","Uniqlo"],"avoided":["Collusion"],"behavior":"PLANNED","mainFrustration":"QUALITY"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('1f2a2b92-f24a-5c4a-8fc8-d4681de46ffc', 'nolan.24@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Nolan', 'USER', 'FREE', false, 'fr', true, now() - interval '9 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('1f2a2b92-f24a-5c4a-8fc8-d4681de46ffc', 7, '{"gender":"FEMALE","heightCm":171,"weightKg":74}'::jsonb, '{"tops":["M","L"],"bottoms":["L"],"shoes":[39,40]}'::jsonb, '{"items":["NON_STRETCH_WAIST","TOO_SHORT","SEE_THROUGH"],"other":""}'::jsonb, '{"likedOutfitIds":["o05","o09","o11","o19"],"dislikedOutfitIds":["o06","o10","o14"],"neverWorn":["CROP_TOP","SHORTS","LEGGINGS"]}'::jsonb, '{"OFFICE":60,"REMOTE":20,"NIGHT_OUT":10,"CASUAL_SPORT":10,"STREETWEAR":0}'::jsonb, '{"barriers":["PRICE","FIT_UNCERTAINTY"],"monthlyByCategory":{"TOPS":4000,"BOTTOMS":4000,"SHOES":4000,"ACCESSORIES":1500,"DRESSES":4000,"SKIRTS":3000}}'::jsonb, '{"liked":["Uniqlo","Mango","Sézane"],"avoided":["Weekday"],"behavior":"SALES_ONLY","mainFrustration":"SIZE_INCONSISTENCY"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('6ed7b302-84a8-5518-a4f5-9c9fc4dea2e7', 'sofia.25@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Sofia', 'USER', 'FREE', false, 'fr', true, now() - interval '11 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('6ed7b302-84a8-5518-a4f5-9c9fc4dea2e7', 7, '{"gender":"MALE","heightCm":176,"weightKg":70}'::jsonb, '{"tops":["M"],"bottoms":["M"],"shoes":[42]}'::jsonb, '{"items":["TOO_LONG"],"other":""}'::jsonb, '{"likedOutfitIds":["o02","o03","o07","o12","o15"],"dislikedOutfitIds":["o01","o08","o18"],"neverWorn":["SUIT","TURTLENECK"]}'::jsonb, '{"OFFICE":0,"REMOTE":20,"NIGHT_OUT":10,"CASUAL_SPORT":30,"STREETWEAR":40}'::jsonb, '{"barriers":["UNSURE_OF_STYLE"],"monthlyByCategory":{"TOPS":6000,"BOTTOMS":5000,"SHOES":9000,"ACCESSORIES":3000}}'::jsonb, '{"liked":["Collusion","Nike","Uniqlo U"],"avoided":["Massimo Dutti"],"behavior":"IMPULSE","mainFrustration":"NOTHING_FITS_STYLE"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('4f32aa19-d48d-5c39-9520-2d216f738825', 'arthur.26@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Arthur', 'USER', 'FREE', false, 'fr', true, now() - interval '13 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('4f32aa19-d48d-5c39-9520-2d216f738825', 7, '{"gender":"FEMALE","heightCm":158,"weightKg":68}'::jsonb, '{"tops":["L","XL"],"bottoms":["XL"],"shoes":[40,41]}'::jsonb, '{"items":["CLINGS_WRONG_PLACE","TIGHT_SHOULDERS"],"other":"Pas de col montant"}'::jsonb, '{"likedOutfitIds":["o09","o13","o17","o19"],"dislikedOutfitIds":["o10","o20"],"neverWorn":["DRESS","HEELS"]}'::jsonb, '{"OFFICE":30,"REMOTE":30,"NIGHT_OUT":10,"CASUAL_SPORT":30,"STREETWEAR":0}'::jsonb, '{"barriers":["FIT_UNCERTAINTY","RETURNS_HASSLE"],"monthlyByCategory":{"TOPS":6000,"BOTTOMS":6000,"SHOES":5000,"ACCESSORIES":3000,"SKIRTS":4000}}'::jsonb, '{"liked":["Uniqlo","COS","Arket"],"avoided":["Weekday"],"behavior":"PLANNED","mainFrustration":"SIZE_INCONSISTENCY"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('3a962bf4-c73b-5580-b327-4a82a264068f', 'mila.27@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Mila', 'USER', 'FREE', false, 'fr', true, now() - interval '8 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('3a962bf4-c73b-5580-b327-4a82a264068f', 7, '{"gender":"MALE","heightCm":170,"weightKg":62}'::jsonb, '{"tops":["S","M"],"bottoms":["S"],"shoes":[41]}'::jsonb, '{"items":["TOO_LONG","NON_BREATHABLE_FABRIC"],"other":""}'::jsonb, '{"likedOutfitIds":["o02","o07","o11","o16"],"dislikedOutfitIds":["o01","o04"],"neverWorn":["SUIT"]}'::jsonb, '{"OFFICE":0,"REMOTE":40,"NIGHT_OUT":10,"CASUAL_SPORT":20,"STREETWEAR":30}'::jsonb, '{"barriers":["NO_TIME","SUSTAINABILITY"],"monthlyByCategory":{"TOPS":4000,"BOTTOMS":4000,"SHOES":6000,"ACCESSORIES":2000}}'::jsonb, '{"liked":["Uniqlo","Weekday","Arket"],"avoided":["Zara"],"behavior":"RARELY","mainFrustration":"TIME_SPENT"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('b2ccfa01-29c9-5863-b405-cc7cfed66ef8', 'bilal.28@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Bilal', 'USER', 'FREE', false, 'fr', true, now() - interval '10 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('b2ccfa01-29c9-5863-b405-cc7cfed66ef8', 7, '{"gender":"FEMALE","heightCm":165,"weightKg":50}'::jsonb, '{"tops":["XXS","XS"],"bottoms":["XS"],"shoes":[36]}'::jsonb, '{"items":["TOO_LONG","NON_BREATHABLE_FABRIC"],"other":""}'::jsonb, '{"likedOutfitIds":["o07","o10","o14","o18","o20"],"dislikedOutfitIds":["o03","o12"],"neverWorn":["LEGGINGS","HOODIE"]}'::jsonb, '{"OFFICE":30,"REMOTE":20,"NIGHT_OUT":30,"CASUAL_SPORT":0,"STREETWEAR":20}'::jsonb, '{"barriers":["TOO_MUCH_CHOICE"],"monthlyByCategory":{"TOPS":9000,"BOTTOMS":7000,"SHOES":9000,"ACCESSORIES":6000,"DRESSES":9000,"SKIRTS":6000}}'::jsonb, '{"liked":["Sandro","Maje","Zara"],"avoided":["Collusion"],"behavior":"IMPULSE","mainFrustration":"QUALITY"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('32f8f265-447f-5b74-a90a-fdc2342aa6cf', 'clara.29@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Clara', 'USER', 'FREE', false, 'fr', true, now() - interval '0 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('32f8f265-447f-5b74-a90a-fdc2342aa6cf', 7, '{"gender":"FEMALE","heightCm":162,"weightKg":52}'::jsonb, '{"tops":["XS","S"],"bottoms":["XS","S"],"shoes":[37]}'::jsonb, '{"items":["TOO_LONG","CLINGS_WRONG_PLACE"],"other":""}'::jsonb, '{"likedOutfitIds":["o02","o06","o10","o14","o17"],"dislikedOutfitIds":["o01","o08"],"neverWorn":["HEELS","TANK_TOP"]}'::jsonb, '{"OFFICE":0,"REMOTE":50,"NIGHT_OUT":10,"CASUAL_SPORT":20,"STREETWEAR":20}'::jsonb, '{"barriers":["TOO_MUCH_CHOICE"],"monthlyByCategory":{"TOPS":5000,"BOTTOMS":5000,"SHOES":6000,"ACCESSORIES":2000,"DRESSES":4000,"SKIRTS":3000}}'::jsonb, '{"liked":["Weekday","Uniqlo","Monki"],"avoided":["Topshop"],"behavior":"WHEN_NEEDED","mainFrustration":"TOO_MANY_OPTIONS"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('f531ae03-3c45-5543-b0c3-3ce4cb2355dc', 'jules.30@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Jules', 'USER', 'FREE', false, 'fr', true, now() - interval '2 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('f531ae03-3c45-5543-b0c3-3ce4cb2355dc', 7, '{"gender":"MALE","heightCm":183,"weightKg":80}'::jsonb, '{"tops":["L","XL"],"bottoms":["L"],"shoes":[43,44]}'::jsonb, '{"items":["TIGHT_SHOULDERS","NON_BREATHABLE_FABRIC"],"other":""}'::jsonb, '{"likedOutfitIds":["o01","o08","o09","o13","o16"],"dislikedOutfitIds":["o03","o12","o15"],"neverWorn":["HOODIE","SHORTS"]}'::jsonb, '{"OFFICE":50,"REMOTE":10,"NIGHT_OUT":20,"CASUAL_SPORT":20,"STREETWEAR":0}'::jsonb, '{"barriers":["NO_TIME"],"monthlyByCategory":{"TOPS":7000,"BOTTOMS":5000,"SHOES":8000,"ACCESSORIES":2500}}'::jsonb, '{"liked":["COS","Massimo Dutti","Uniqlo"],"avoided":["Collusion"],"behavior":"PLANNED","mainFrustration":"QUALITY"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('613ca50e-54f2-5f5e-ba98-68133d4cb8c9', 'lena.31@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Léna', 'USER', 'FREE', false, 'fr', true, now() - interval '4 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('613ca50e-54f2-5f5e-ba98-68133d4cb8c9', 7, '{"gender":"FEMALE","heightCm":171,"weightKg":74}'::jsonb, '{"tops":["M","L"],"bottoms":["L"],"shoes":[39,40]}'::jsonb, '{"items":["NON_STRETCH_WAIST","TOO_SHORT","SEE_THROUGH"],"other":""}'::jsonb, '{"likedOutfitIds":["o05","o09","o11","o19"],"dislikedOutfitIds":["o06","o10","o14"],"neverWorn":["CROP_TOP","SHORTS","LEGGINGS"]}'::jsonb, '{"OFFICE":60,"REMOTE":20,"NIGHT_OUT":10,"CASUAL_SPORT":10,"STREETWEAR":0}'::jsonb, '{"barriers":["PRICE","FIT_UNCERTAINTY"],"monthlyByCategory":{"TOPS":4000,"BOTTOMS":4000,"SHOES":4000,"ACCESSORIES":1500,"DRESSES":4000,"SKIRTS":3000}}'::jsonb, '{"liked":["Uniqlo","Mango","Sézane"],"avoided":["Weekday"],"behavior":"SALES_ONLY","mainFrustration":"SIZE_INCONSISTENCY"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('bc7936e2-13dc-5856-9bf3-a087e1663135', 'maxime.32@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Maxime', 'USER', 'FREE', false, 'fr', true, now() - interval '6 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('bc7936e2-13dc-5856-9bf3-a087e1663135', 7, '{"gender":"MALE","heightCm":176,"weightKg":70}'::jsonb, '{"tops":["M"],"bottoms":["M"],"shoes":[42]}'::jsonb, '{"items":["TOO_LONG"],"other":""}'::jsonb, '{"likedOutfitIds":["o02","o03","o07","o12","o15"],"dislikedOutfitIds":["o01","o08","o18"],"neverWorn":["SUIT","TURTLENECK"]}'::jsonb, '{"OFFICE":0,"REMOTE":20,"NIGHT_OUT":10,"CASUAL_SPORT":30,"STREETWEAR":40}'::jsonb, '{"barriers":["UNSURE_OF_STYLE"],"monthlyByCategory":{"TOPS":6000,"BOTTOMS":5000,"SHOES":9000,"ACCESSORIES":3000}}'::jsonb, '{"liked":["Collusion","Nike","Uniqlo U"],"avoided":["Massimo Dutti"],"behavior":"IMPULSE","mainFrustration":"NOTHING_FITS_STYLE"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('802681e1-e4bb-5525-bf0b-47cb7cb9ea46', 'yasmine.33@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Yasmine', 'USER', 'FREE', false, 'fr', true, now() - interval '1 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('802681e1-e4bb-5525-bf0b-47cb7cb9ea46', 7, '{"gender":"FEMALE","heightCm":158,"weightKg":68}'::jsonb, '{"tops":["L","XL"],"bottoms":["XL"],"shoes":[40,41]}'::jsonb, '{"items":["CLINGS_WRONG_PLACE","TIGHT_SHOULDERS"],"other":"Pas de col montant"}'::jsonb, '{"likedOutfitIds":["o09","o13","o17","o19"],"dislikedOutfitIds":["o10","o20"],"neverWorn":["DRESS","HEELS"]}'::jsonb, '{"OFFICE":30,"REMOTE":30,"NIGHT_OUT":10,"CASUAL_SPORT":30,"STREETWEAR":0}'::jsonb, '{"barriers":["FIT_UNCERTAINTY","RETURNS_HASSLE"],"monthlyByCategory":{"TOPS":6000,"BOTTOMS":6000,"SHOES":5000,"ACCESSORIES":3000,"SKIRTS":4000}}'::jsonb, '{"liked":["Uniqlo","COS","Arket"],"avoided":["Weekday"],"behavior":"PLANNED","mainFrustration":"SIZE_INCONSISTENCY"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('21595a3b-3cc9-5b3f-b72f-b3f96609d78f', 'lucie.34@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Lucie', 'USER', 'FREE', false, 'fr', true, now() - interval '3 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('21595a3b-3cc9-5b3f-b72f-b3f96609d78f', 7, '{"gender":"MALE","heightCm":170,"weightKg":62}'::jsonb, '{"tops":["S","M"],"bottoms":["S"],"shoes":[41]}'::jsonb, '{"items":["TOO_LONG","NON_BREATHABLE_FABRIC"],"other":""}'::jsonb, '{"likedOutfitIds":["o02","o07","o11","o16"],"dislikedOutfitIds":["o01","o04"],"neverWorn":["SUIT"]}'::jsonb, '{"OFFICE":0,"REMOTE":40,"NIGHT_OUT":10,"CASUAL_SPORT":20,"STREETWEAR":30}'::jsonb, '{"barriers":["NO_TIME","SUSTAINABILITY"],"monthlyByCategory":{"TOPS":4000,"BOTTOMS":4000,"SHOES":6000,"ACCESSORIES":2000}}'::jsonb, '{"liked":["Uniqlo","Weekday","Arket"],"avoided":["Zara"],"behavior":"RARELY","mainFrustration":"TIME_SPENT"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('9c7237e7-45df-57dd-a6cc-9898c3821952', 'romain.35@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Romain', 'USER', 'FREE', false, 'fr', true, now() - interval '5 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('9c7237e7-45df-57dd-a6cc-9898c3821952', 7, '{"gender":"FEMALE","heightCm":165,"weightKg":50}'::jsonb, '{"tops":["XXS","XS"],"bottoms":["XS"],"shoes":[36]}'::jsonb, '{"items":["TOO_LONG","NON_BREATHABLE_FABRIC"],"other":""}'::jsonb, '{"likedOutfitIds":["o07","o10","o14","o18","o20"],"dislikedOutfitIds":["o03","o12"],"neverWorn":["LEGGINGS","HOODIE"]}'::jsonb, '{"OFFICE":30,"REMOTE":20,"NIGHT_OUT":30,"CASUAL_SPORT":0,"STREETWEAR":20}'::jsonb, '{"barriers":["TOO_MUCH_CHOICE"],"monthlyByCategory":{"TOPS":9000,"BOTTOMS":7000,"SHOES":9000,"ACCESSORIES":6000,"DRESSES":9000,"SKIRTS":6000}}'::jsonb, '{"liked":["Sandro","Maje","Zara"],"avoided":["Collusion"],"behavior":"IMPULSE","mainFrustration":"QUALITY"}'::jsonb, now())
on conflict do nothing;
insert into app_user (id, email, password_hash, first_name, role, plan, is_tester, language, onboarding_completed, created_at, updated_at)
values ('cf8d6a4f-6c54-578f-8776-156e6b5fa8a6', 'eva.36@exemple.fr', '{bcrypt}$2a$10$vGpfk93L4GIf.XxPb2Rbce.795dsIK4MiEmtkEWG/Z77GxckmaRcm', 'Eva', 'USER', 'FREE', false, 'fr', true, now() - interval '0 days 0 minutes', now())
on conflict do nothing;
insert into style_profile (user_id, onboarding_step, morphology, sizes, deal_breakers, tastes, lifestyle, budget, brands, updated_at)
values ('cf8d6a4f-6c54-578f-8776-156e6b5fa8a6', 7, '{"gender":"FEMALE","heightCm":162,"weightKg":52}'::jsonb, '{"tops":["XS","S"],"bottoms":["XS","S"],"shoes":[37]}'::jsonb, '{"items":["TOO_LONG","CLINGS_WRONG_PLACE"],"other":""}'::jsonb, '{"likedOutfitIds":["o02","o06","o10","o14","o17"],"dislikedOutfitIds":["o01","o08"],"neverWorn":["HEELS","TANK_TOP"]}'::jsonb, '{"OFFICE":0,"REMOTE":50,"NIGHT_OUT":10,"CASUAL_SPORT":20,"STREETWEAR":20}'::jsonb, '{"barriers":["TOO_MUCH_CHOICE"],"monthlyByCategory":{"TOPS":5000,"BOTTOMS":5000,"SHOES":6000,"ACCESSORIES":2000,"DRESSES":4000,"SKIRTS":3000}}'::jsonb, '{"liked":["Weekday","Uniqlo","Monki"],"avoided":["Topshop"],"behavior":"WHEN_NEEDED","mainFrustration":"TOO_MANY_OPTIONS"}'::jsonb, now())
on conflict do nothing;

-- Attributions aux curateurs
insert into curator_assignment (subscriber_id, curator_id, assigned_at, assigned_by)
values ('39fda081-2679-548a-b494-0c4be4d9bc74', 'c508ca2e-749c-5f7a-9d49-341fa6907081', now() - interval '40 days', '0b0d559c-795d-5f3c-ad8e-3200152678b0')
on conflict do nothing;
insert into curator_assignment (subscriber_id, curator_id, assigned_at, assigned_by)
values ('0cd786c8-13ba-5a0b-b412-ba55be5239ec', 'c508ca2e-749c-5f7a-9d49-341fa6907081', now() - interval '33 days', '0b0d559c-795d-5f3c-ad8e-3200152678b0')
on conflict do nothing;
insert into curator_assignment (subscriber_id, curator_id, assigned_at, assigned_by)
values ('a6133fff-c4e8-5e2a-891f-d49b00016357', 'c508ca2e-749c-5f7a-9d49-341fa6907081', now() - interval '26 days', '0b0d559c-795d-5f3c-ad8e-3200152678b0')
on conflict do nothing;
insert into curator_assignment (subscriber_id, curator_id, assigned_at, assigned_by)
values ('eca4adf0-68b7-5ac7-8c80-c4a2d349ef69', 'c508ca2e-749c-5f7a-9d49-341fa6907081', now() - interval '47 days', '0b0d559c-795d-5f3c-ad8e-3200152678b0')
on conflict do nothing;
insert into curator_assignment (subscriber_id, curator_id, assigned_at, assigned_by)
values ('bada6588-8810-5f2a-9802-800049e64403', 'cb2922ef-149d-5ff4-ada7-06f2fb0427e8', now() - interval '19 days', '0b0d559c-795d-5f3c-ad8e-3200152678b0')
on conflict do nothing;
insert into curator_assignment (subscriber_id, curator_id, assigned_at, assigned_by)
values ('5c687f5e-0fd2-5db0-987e-2e1f77d71e68', 'cb2922ef-149d-5ff4-ada7-06f2fb0427e8', now() - interval '22 days', '0b0d559c-795d-5f3c-ad8e-3200152678b0')
on conflict do nothing;
insert into curator_assignment (subscriber_id, curator_id, assigned_at, assigned_by)
values ('9c12052b-58b2-5f08-909a-39a929d23229', 'cb2922ef-149d-5ff4-ada7-06f2fb0427e8', now() - interval '16 days', '0b0d559c-795d-5f3c-ad8e-3200152678b0')
on conflict do nothing;
insert into curator_assignment (subscriber_id, curator_id, assigned_at, assigned_by)
values ('9a5342ed-a3b2-51d1-bf33-e4a9006a87c0', 'cb2922ef-149d-5ff4-ada7-06f2fb0427e8', now() - interval '54 days', '0b0d559c-795d-5f3c-ad8e-3200152678b0')
on conflict do nothing;

-- Drops d'Inès (repris du client) : en cours, puis 3 semaines d'historique
do $$ begin
  if not exists (select 1 from curated_drop where id = '218b1b60-4353-5ede-91f5-a4f0c2e84ab9') then
    insert into curated_drop (id, subscriber_id, status, intro, version, created_at, updated_at)
    values ('218b1b60-4353-5ede-91f5-a4f0c2e84ab9', '39fda081-2679-548a-b494-0c4be4d9bc74', 'DRAFT', 'Cette semaine, j''ai construit autour de votre quotidien partagé entre bureau et télétravail : des matières qui tiennent la journée, des coupes qui respectent vos interdits, et deux pièces plus marquées pour les sorties.', 0, least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 0) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour') - interval '2 days', least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 0) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'));
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('ef25a9f8-9986-5a23-a5c9-c35e966f9d62', '218b1b60-4353-5ede-91f5-a4f0c2e84ab9', 1, 'a91f4938-126b-5d7b-ae5d-e62ec953277d', 'Une maille torsadée assez structurée pour le bureau, assez douce pour le télétravail. La coupe tombe sous la hanche sans serrer aux épaules, ce qui répond à votre premier motif de retour.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('af664a3c-ce4c-5eb8-9aed-e707be585604', '218b1b60-4353-5ede-91f5-a4f0c2e84ab9', 2, '3250289d-8261-5891-9266-22b363795313', 'La robe chemise est votre pièce « zéro réflexion » : ceinturée pour le bureau, ouverte sur un jean le week-end. La popeline est opaque, contrairement à beaucoup de robes estivales.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('62be06b3-692c-5353-87bc-d72a99394728', '218b1b60-4353-5ede-91f5-a4f0c2e84ab9', 3, '7d5ec8a0-05a9-520d-b7ad-f0d135a0484a', 'Vous aimez les tenues 5 et 13 du quiz, qui associent une pièce structurée et du denim. Cette jupe midi reprend cette idée en restant pratique à vélo comme au bureau.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('6d4bdb6b-b25b-5617-b8ab-a2098c28ff57', '218b1b60-4353-5ede-91f5-a4f0c2e84ab9', 4, '053054c4-958d-58b1-a677-bd7a24853869', 'Des mocassins à semelle épaisse pour remplacer les baskets au bureau sans sacrifier le confort. Le 38 est disponible ; le 39 est en rupture, d''où ma sélection de votre plus petite pointure.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('4294a747-9b7c-5dfb-9f02-90d0b1290da0', '218b1b60-4353-5ede-91f5-a4f0c2e84ab9', 5, '1f7d7f48-23d2-5acb-ae00-1cea6b9f23bf', 'Votre pièce « sortie » de la semaine. Le cuir synthétique reste léger et la coupe courte équilibre les pantalons larges que vous portez déjà.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('6cd5a757-23e8-5f3b-9d03-3bc1b48e90a7', '218b1b60-4353-5ede-91f5-a4f0c2e84ab9', 6, '57bd5914-4015-5d0a-aa46-628086ec9625', 'Une robe longue fluide pour les dîners et les week-ends. Le tissu respire, un point important pour vous, et la longueur s''arrête à la cheville pour une taille de 168 cm.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('dc90a2d4-1999-5415-8128-231a66b5928f', '218b1b60-4353-5ede-91f5-a4f0c2e84ab9', 7, 'b7efbd66-b0e5-53b3-aa9d-b7d3311011ff', 'La jupe plissée apporte du mouvement à une garde-robe très sobre. Elle se porte avec le pull torsadé de ce drop : une tenue complète en deux pièces.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('28251d49-35cc-50bd-a2b7-b31e2cd29ee0', '218b1b60-4353-5ede-91f5-a4f0c2e84ab9', 8, 'b9257326-e2bc-5ee5-b50c-f06a4cc37d2a', 'Un sac en cuir de taille moyenne : il contient un ordinateur 13 pouces, ce qui compte avec 40 % de votre temps au bureau.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('bf4cb02e-718f-5c90-8f6d-c9ec0b38f6f1', '218b1b60-4353-5ede-91f5-a4f0c2e84ab9', 9, '3178d21f-0c6c-58c8-b775-854a9a455e25', 'La doudoune légère se glisse sous un manteau ou se porte seule à la mi-saison. C''est la pièce qui optimise votre budget « Hauts » sur tout l''hiver.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('b4154392-4ed1-5667-8ecb-963ee61cd362', '218b1b60-4353-5ede-91f5-a4f0c2e84ab9', 10, '4b2056a6-6c2f-538a-8751-b6b5fe7c7c00', 'Un investissement : le cachemire dure des années et le cardigan se porte ouvert, donc sans risque de tirer aux épaules. Il dépasse un peu votre budget mensuel, c''est la seule exception de ce drop.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('3ce88cea-a51e-544c-bc6d-865cd81b0c09', '218b1b60-4353-5ede-91f5-a4f0c2e84ab9', 11, '80afc248-5dca-57bd-aeeb-23c134584b34', 'Le jean ultra stretch répond à votre interdit « taille non élastique » sans avoir l''air d''un legging. Coupe droite, longueur standard adaptée à votre taille.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('e68d576a-136e-5338-bbc3-6041972c9739', '218b1b60-4353-5ede-91f5-a4f0c2e84ab9', 12, 'd2c7abe7-b3dd-54a0-acfb-edf4ecdb12dc', 'Une alternative plus habillée à la jupe en jean, dans une teinte sombre qui s''accorde avec tout le reste de la sélection.');
    update curated_drop set status = 'PUBLISHED', week_of = (date_trunc('week', now() at time zone 'Europe/Paris')::date - 0), curator_name = 'Léa',
           published_by = 'c508ca2e-749c-5f7a-9d49-341fa6907081', published_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 0) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'), updated_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 0) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour')
     where id = '218b1b60-4353-5ede-91f5-a4f0c2e84ab9';

  end if;
end $$;
do $$ begin
  if not exists (select 1 from curated_drop where id = '267d1f10-c1a3-511f-b266-80c1f509c6be') then
    insert into curated_drop (id, subscriber_id, status, intro, version, created_at, updated_at)
    values ('267d1f10-c1a3-511f-b266-80c1f509c6be', '39fda081-2679-548a-b494-0c4be4d9bc74', 'DRAFT', 'Une semaine de basiques bien choisis : des pièces neutres qui se combinent entre elles, et deux accessoires pour changer de registre sans racheter.', 0, least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 7) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour') - interval '2 days', least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 7) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'));
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('e36522a7-87b8-5236-be13-a9767e015801', '267d1f10-c1a3-511f-b266-80c1f509c6be', 1, '6e100328-1efd-532d-af85-5cf7016e0fde', 'Un top côtelé noir, la base qui manquait sous vos vestes. La maille est épaisse : aucune transparence, conformément à votre profil.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('0b30c2a4-4a3b-578c-9e99-26454b9b5202', '267d1f10-c1a3-511f-b266-80c1f509c6be', 2, '86675527-1a41-55dc-834e-17e710bec9ef', 'Le pantalon large taille haute allonge la silhouette et ne marque pas la taille. Il se porte avec des baskets comme avec des mocassins.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('50aec83c-7c41-51d1-a206-8ae80b6c4687', '267d1f10-c1a3-511f-b266-80c1f509c6be', 3, 'b379b864-4ffc-5727-82ea-cc3523cbe90d', 'Un t-shirt blanc de qualité correcte pour moins de 10 €. C''est la pièce que l''on rachète sans y penser : autant la choisir bien coupée.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('c300c78c-b661-5556-8c26-20e358656d3b', '267d1f10-c1a3-511f-b266-80c1f509c6be', 4, 'a21f70c3-f6a6-5f1b-8b54-a8c51cad41ef', 'Le col roulé côtelé se glisse sous une robe chemise ou une veste. La maille reste fine, sans effet de volume.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('4b2a2f61-1310-5ac8-9646-1d9cf417f739', '267d1f10-c1a3-511f-b266-80c1f509c6be', 5, 'bfdc4691-2773-57a4-84d5-4131b9dffde3', 'Un jean droit brut, taille haute, longueur standard. Il remplace un jean délavé plus difficile à habiller pour le bureau.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('ea66a9a0-1049-5f91-8850-c0e73654b063', '267d1f10-c1a3-511f-b266-80c1f509c6be', 6, 'f993a844-20ca-567e-9027-672cd511a682', 'Des bottes à talon modéré pour les sorties. Le talon reste stable pour une journée entière.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('2b4ffb6d-4d0e-5437-8af9-5c73cb55347b', '267d1f10-c1a3-511f-b266-80c1f509c6be', 7, '64ea4b52-0c73-5109-a01e-dc0627f915b2', 'Un sweat épais pour les journées de télétravail qui reste présentable en visioconférence.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('bc8c471f-20de-5719-8321-cd42850cd7a2', '267d1f10-c1a3-511f-b266-80c1f509c6be', 8, 'b81ddba8-c104-576f-8652-dd3c33f4bcb1', 'La robe en jersey se porte seule au printemps, avec un col roulé en hiver. Le jersey ne marque pas.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('3da30abc-1267-5de3-bf0c-c4a8fc89d289', '267d1f10-c1a3-511f-b266-80c1f509c6be', 9, '8f5dbaa9-15e1-5dc3-816d-f880c28a0fdc', 'L''écharpe en cachemire est l''accessoire qui change une tenue simple. Une couleur neutre pour tout accorder.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('87a5922a-5796-59d9-bb9e-a79a29968863', '267d1f10-c1a3-511f-b266-80c1f509c6be', 10, 'bebc8338-a031-508f-a7ca-04ec309e75f0', 'Une seconde écharpe, plus colorée, si vous voulez une note de couleur sans changer le reste de la tenue.');
    update curated_drop set status = 'PUBLISHED', week_of = (date_trunc('week', now() at time zone 'Europe/Paris')::date - 7), curator_name = 'Léa',
           published_by = 'c508ca2e-749c-5f7a-9d49-341fa6907081', published_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 7) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'), updated_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 7) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour')
     where id = '267d1f10-c1a3-511f-b266-80c1f509c6be';
    insert into drop_item_removal (drop_item_id, removed_at) values ('ea66a9a0-1049-5f91-8850-c0e73654b063', least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 7) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour') + interval '1 day');
  end if;
end $$;
do $$ begin
  if not exists (select 1 from curated_drop where id = 'b7d9b6bb-b1c2-5884-a70b-a9dbb99ec656') then
    insert into curated_drop (id, subscriber_id, status, intro, version, created_at, updated_at)
    values ('b7d9b6bb-b1c2-5884-a70b-a9dbb99ec656', '39fda081-2679-548a-b494-0c4be4d9bc74', 'DRAFT', 'Cette semaine, des robes et des pièces plus habillées pour vos sorties, sans oublier le confort de vos journées de télétravail.', 0, least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 14) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour') - interval '2 days', least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 14) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'));
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('dc0ed42e-4e60-554a-b48a-b1195ccaa54b', 'b7d9b6bb-b1c2-5884-a70b-a9dbb99ec656', 1, '75b2b74f-7e4c-5626-9cb3-91ae67023636', 'Un t-shirt oversize épais qui garde sa tenue au lavage. Rentré dans un pantalon large, il reste net.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('12cf0d50-b7ea-5d8c-9549-e8049446b17d', 'b7d9b6bb-b1c2-5884-a70b-a9dbb99ec656', 2, '43457b30-beb0-5d06-8800-1c52f62343f7', 'La robe nuisette en satin, à porter seule en soirée ou sur un t-shirt pour la journée.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('37f4d786-ab63-53d1-b054-88a3567675f5', 'b7d9b6bb-b1c2-5884-a70b-a9dbb99ec656', 3, '35bdb597-9732-5efc-b45a-98aa478deb6e', 'Une robe midi plissée pour les occasions. Les plis donnent du mouvement sans mouler.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('20b30714-83a2-5f49-b87e-e6d66c6d4b5b', 'b7d9b6bb-b1c2-5884-a70b-a9dbb99ec656', 4, 'ba77d688-4988-504e-bbee-dcc7fa8f0a18', 'Des baskets en cuir blanc, sobres : elles passent au bureau un vendredi comme le week-end.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('57b5c4ee-0dc1-5924-8cf7-0d4570b88439', 'b7d9b6bb-b1c2-5884-a70b-a9dbb99ec656', 5, '94b9e7fc-6ab4-590d-a9d4-d076c8322c86', 'Un débardeur ajusté pour la superposition sous une chemise ouverte.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('fb59db0c-3991-5470-804c-0448940224c7', 'b7d9b6bb-b1c2-5884-a70b-a9dbb99ec656', 6, 'cc3ef42f-22b9-55ad-8ecb-6d8bd4fac979', 'La robe courte en maille noire, une valeur sûre pour les sorties, avec des collants opaques.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('3963d5a5-1a0d-5709-be46-769c840e4a4e', 'b7d9b6bb-b1c2-5884-a70b-a9dbb99ec656', 7, '4d57b1cb-e39c-5cb1-963e-80163a9a131d', 'Une robe portefeuille satinée : la ceinture ajuste la taille sans fermeture serrée.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('bac4f29d-53c5-5cba-9d04-30c91ed62aff', 'b7d9b6bb-b1c2-5884-a70b-a9dbb99ec656', 8, 'e086e081-d1d7-5c4a-a265-629aab2e591f', 'Un t-shirt technique qui respire, pour vos journées chargées entre bureau et transports.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('8ef263e9-1e21-55db-8f96-280d326bb977', 'b7d9b6bb-b1c2-5884-a70b-a9dbb99ec656', 9, 'cedd2051-d9fe-5c84-abb0-2eccaa654f10', 'Le pantalon large plissé, noir, pour une tenue de bureau qui ne serre pas.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('1ef7e454-2b37-5b4d-af95-8c9194301f13', 'b7d9b6bb-b1c2-5884-a70b-a9dbb99ec656', 10, 'c3e5d58f-d51b-5c9f-b0ac-61af56b58bc4', 'Une robe chemise en flanelle, plus chaude que sa version en popeline, pour l''automne.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('ddab1c0c-7d30-5b9a-9774-11a581030e35', 'b7d9b6bb-b1c2-5884-a70b-a9dbb99ec656', 11, '0b88eb17-0b56-56e1-888e-a0c1c0c1b566', 'Des baskets en toile légères pour les déplacements à pied.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('155278bd-27e7-55d7-b219-435427759319', 'b7d9b6bb-b1c2-5884-a70b-a9dbb99ec656', 12, 'e8382bc6-eef4-53ae-8675-344330577b1f', 'Une jupe-short en lin pour les week-ends ensoleillés, avec un pull noué sur les épaules.');
    update curated_drop set status = 'PUBLISHED', week_of = (date_trunc('week', now() at time zone 'Europe/Paris')::date - 14), curator_name = 'Léa',
           published_by = 'c508ca2e-749c-5f7a-9d49-341fa6907081', published_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 14) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'), updated_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 14) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour')
     where id = 'b7d9b6bb-b1c2-5884-a70b-a9dbb99ec656';
    insert into drop_item_removal (drop_item_id, removed_at) values ('37f4d786-ab63-53d1-b054-88a3567675f5', least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 14) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour') + interval '1 day');
    insert into drop_item_removal (drop_item_id, removed_at) values ('57b5c4ee-0dc1-5924-8cf7-0d4570b88439', least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 14) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour') + interval '1 day');
  end if;
end $$;
do $$ begin
  if not exists (select 1 from curated_drop where id = '61ab5a64-291b-54e5-b41f-e3788de04c09') then
    insert into curated_drop (id, subscriber_id, status, intro, version, created_at, updated_at)
    values ('61ab5a64-291b-54e5-b41f-e3788de04c09', '39fda081-2679-548a-b494-0c4be4d9bc74', 'DRAFT', 'Un drop plus décontracté, tourné vers le week-end et le streetwear, avec quelques accessoires pratiques.', 0, least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 21) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour') - interval '2 days', least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 21) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'));
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('5afaa2e2-00bd-5c9f-999d-bd15181af216', '61ab5a64-291b-54e5-b41f-e3788de04c09', 1, 'b2af5de1-fc8f-55c1-bb17-eb2d8bd364f6', 'Un jean baggy brut pour vos tenues streetwear, à porter avec un t-shirt rentré.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('1df15c50-fc24-58ca-93fb-8611c6484900', '61ab5a64-291b-54e5-b41f-e3788de04c09', 2, '293214f2-66e2-5fec-aa25-0c086ed5c3ba', 'Un short en jean coupe droite, ni trop court ni trop moulant.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('91b1a24f-d06d-5089-ac55-fb0c158ba20c', '61ab5a64-291b-54e5-b41f-e3788de04c09', 3, '46972493-9b33-5987-9a4d-8de01f038c2b', 'La mini-jupe à carreaux, plus audacieuse : à associer à un pull sobre et des collants.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('de8fee49-e209-55b7-a781-046b7c7a8956', '61ab5a64-291b-54e5-b41f-e3788de04c09', 4, 'fd4ab0d4-ff85-51be-98cd-2334ebf43e1d', 'Des baskets en toile écrue, faciles à assortir à toute la sélection.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('f8c89b1c-40e5-56a3-a584-5b5d574a16e9', '61ab5a64-291b-54e5-b41f-e3788de04c09', 5, '80afc248-5dca-57bd-aeeb-23c134584b34', 'Le jean ultra stretch, déjà proposé ici avant d''être repris cette semaine : la pièce qui règle la question de la taille non élastique.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('72fbef08-483b-5cbf-83c0-c06b3d4f37fc', '61ab5a64-291b-54e5-b41f-e3788de04c09', 6, '1a352eb1-1209-5988-b046-460f698e3494', 'Un jogger en molleton pour le télétravail, coupe ajustée à la cheville.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('ed6e411e-1a3a-5615-bd65-452b3acb9583', '61ab5a64-291b-54e5-b41f-e3788de04c09', 7, 'f99dd9f6-3842-5830-9cc1-b0f290367499', 'Une jupe trapèze en velours, chaude et structurée, pour l''hiver.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('cdf8c13c-c348-5cc1-86ab-c3e81422994e', '61ab5a64-291b-54e5-b41f-e3788de04c09', 8, '06457b73-c695-5cea-8cb1-329305058d1f', 'Un sac banane pour les mains libres le week-end.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('8f85739a-eb42-54a1-a491-255e6c0f3fcc', '61ab5a64-291b-54e5-b41f-e3788de04c09', 9, '159c835b-e7e0-5df4-8fc5-99cd80142c52', 'Un tote bag en toile pour le quotidien et les courses.');
    update curated_drop set status = 'PUBLISHED', week_of = (date_trunc('week', now() at time zone 'Europe/Paris')::date - 21), curator_name = 'Léa',
           published_by = 'c508ca2e-749c-5f7a-9d49-341fa6907081', published_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 21) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'), updated_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 21) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour')
     where id = '61ab5a64-291b-54e5-b41f-e3788de04c09';
    insert into drop_item_removal (drop_item_id, removed_at) values ('91b1a24f-d06d-5089-ac55-fb0c158ba20c', least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 21) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour') + interval '1 day');
  end if;
end $$;

-- Historique des autres abonnés (repris du back office)
do $$ begin
  if not exists (select 1 from curated_drop where id = '4881d495-1efd-5ec3-a8d2-aea3092cc869') then
    insert into curated_drop (id, subscriber_id, status, intro, version, created_at, updated_at)
    values ('4881d495-1efd-5ec3-a8d2-aea3092cc869', '0cd786c8-13ba-5a0b-b412-ba55be5239ec', 'DRAFT', 'Des pièces faciles pour vos week-ends, et deux accessoires pour changer d''allure sans effort.', 0, least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 7) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour') - interval '2 days', least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 7) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'));
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('33c40d70-3a9b-5f55-9e7f-de7b8baca608', '4881d495-1efd-5ec3-a8d2-aea3092cc869', 1, 'b2af5de1-fc8f-55c1-bb17-eb2d8bd364f6', 'Le jean baggy brut donne une silhouette décontractée sans faire négligé. Il se porte avec des baskets comme avec des mocassins.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('07df50d2-85bf-5c52-9e0c-cfcf81cb0575', '4881d495-1efd-5ec3-a8d2-aea3092cc869', 2, 'b379b864-4ffc-5727-82ea-cc3523cbe90d', 'Le t-shirt blanc de base, en coton assez dense pour ne pas être transparent. Il sert de fond à toutes les autres pièces.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('599e9c37-b98e-531d-a583-16763670ad0e', '4881d495-1efd-5ec3-a8d2-aea3092cc869', 3, '1a352eb1-1209-5988-b046-460f698e3494', 'Un jogger en molleton assez net pour sortir. La cheville resserrée met les baskets en valeur.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('611355a3-8797-57d1-96f6-eeb583c92446', '4881d495-1efd-5ec3-a8d2-aea3092cc869', 4, 'b0e94a37-1c86-5688-beb4-9bbbf6d9ee46', 'Une casquette en velours côtelé pour les jours sans coiffure. La teinte brune se marie avec les tons sourds de la sélection.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('959daf00-4748-5ccf-aa6c-60d9f7e5587d', '4881d495-1efd-5ec3-a8d2-aea3092cc869', 5, 'e8382bc6-eef4-53ae-8675-344330577b1f', 'Une jupe-short en lin pour les derniers jours doux. Elle a l''allure d''une jupe et la liberté d''un short.');
    update curated_drop set status = 'PUBLISHED', week_of = (date_trunc('week', now() at time zone 'Europe/Paris')::date - 7), curator_name = 'Léa',
           published_by = 'c508ca2e-749c-5f7a-9d49-341fa6907081', published_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 7) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'), updated_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 7) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour')
     where id = '4881d495-1efd-5ec3-a8d2-aea3092cc869';
    insert into drop_item_removal (drop_item_id, removed_at) values ('959daf00-4748-5ccf-aa6c-60d9f7e5587d', least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 7) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour') + interval '1 day');
  end if;
end $$;
do $$ begin
  if not exists (select 1 from curated_drop where id = 'e2a90060-0a56-53bc-a107-9523a088a8dc') then
    insert into curated_drop (id, subscriber_id, status, intro, version, created_at, updated_at)
    values ('e2a90060-0a56-53bc-a107-9523a088a8dc', '0cd786c8-13ba-5a0b-b412-ba55be5239ec', 'DRAFT', 'Une sélection de bases solides : des pièces qui se combinent entre elles et prolongent ce que vous avez déjà.', 0, least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 14) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour') - interval '2 days', least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 14) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'));
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('df9d29a0-c3d4-5c6b-8cca-ebf8d9ca9049', 'e2a90060-0a56-53bc-a107-9523a088a8dc', 1, 'f99dd9f6-3842-5830-9cc1-b0f290367499', 'Une jupe trapèze en velours qui donne de la tenue sans serrer. Le velours habille une maille toute simple.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('2fffca2f-691a-5b35-bc35-289f6c05160b', 'e2a90060-0a56-53bc-a107-9523a088a8dc', 2, 'a91f4938-126b-5d7b-ae5d-e62ec953277d', 'Une maille torsadée assez structurée pour sortir, assez douce pour rester à la maison. La longueur s''arrête sous la hanche.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('8b8a3bea-078f-5943-8e0e-c4881d1e5845', 'e2a90060-0a56-53bc-a107-9523a088a8dc', 3, 'fd4ab0d4-ff85-51be-98cd-2334ebf43e1d', 'Des baskets en toile légères, faciles à glisser dans un sac de voyage. La semelle reste confortable toute la journée.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('2b2e06ad-0bc1-5110-9e70-9b8bcb5eb0ce', 'e2a90060-0a56-53bc-a107-9523a088a8dc', 4, '159c835b-e7e0-5df4-8fc5-99cd80142c52', 'Un tote bag en toile robuste pour les courses ou l''ordinateur. Il remplace un sac en plastique et dure des années.');
    update curated_drop set status = 'PUBLISHED', week_of = (date_trunc('week', now() at time zone 'Europe/Paris')::date - 14), curator_name = 'Léa',
           published_by = 'c508ca2e-749c-5f7a-9d49-341fa6907081', published_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 14) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'), updated_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 14) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour')
     where id = 'e2a90060-0a56-53bc-a107-9523a088a8dc';

  end if;
end $$;
do $$ begin
  if not exists (select 1 from curated_drop where id = '8a084a5c-5f9e-5bdc-b6fa-2b985f9e3c05') then
    insert into curated_drop (id, subscriber_id, status, intro, version, created_at, updated_at)
    values ('8a084a5c-5f9e-5bdc-b6fa-2b985f9e3c05', 'a6133fff-c4e8-5e2a-891f-d49b00016357', 'DRAFT', 'Une semaine tournée vers le bureau : des coupes nettes, confortables du matin au soir.', 0, least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 7) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour') - interval '2 days', least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 7) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'));
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('b21d694d-ff19-5580-9b35-19415b570a12', '8a084a5c-5f9e-5bdc-b6fa-2b985f9e3c05', 1, '64ea4b52-0c73-5109-a01e-dc0627f915b2', 'Un sweat épais au tombé net, qui garde sa forme lavage après lavage. La teinte grège s''accorde avec tout.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('b838a708-0e1f-5406-8703-f6de156f4dd8', '8a084a5c-5f9e-5bdc-b6fa-2b985f9e3c05', 2, '79bef281-ccca-5323-ba8a-5917ce160e42', 'Un cargo sobre, sans poches volumineuses, pour vos week-ends décontractés.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('bd7f0b2e-5e6b-5844-870c-56bd9c02d160', '8a084a5c-5f9e-5bdc-b6fa-2b985f9e3c05', 3, '1744ef18-4516-5e81-bfa6-f7fe0f0ac477', 'Le pantalon à pinces donne de l''ampleur aux cuisses sans élargir la silhouette. Il s''associe au blazer comme à un sweat.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('c02f71f0-a30f-5345-9f3f-9005db86c912', '8a084a5c-5f9e-5bdc-b6fa-2b985f9e3c05', 4, 'b996495b-8683-5548-b0e5-3b831564e2d9', 'La chemise en flanelle se porte ouverte sur un t-shirt ou fermée seule. La matière est chaude sans gratter.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('4e3cb185-2665-5d48-b7c3-8a6d19d13ed2', '8a084a5c-5f9e-5bdc-b6fa-2b985f9e3c05', 5, '0f8cbb9f-aff7-5652-985a-7148a092ebfc', 'Une ceinture en cuir sobre qui finit une tenue de bureau. La boucle discrète passe sous un pull rentré.');
    update curated_drop set status = 'PUBLISHED', week_of = (date_trunc('week', now() at time zone 'Europe/Paris')::date - 7), curator_name = 'Léa',
           published_by = 'c508ca2e-749c-5f7a-9d49-341fa6907081', published_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 7) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'), updated_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 7) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour')
     where id = '8a084a5c-5f9e-5bdc-b6fa-2b985f9e3c05';
    insert into drop_item_removal (drop_item_id, removed_at) values ('b21d694d-ff19-5580-9b35-19415b570a12', least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 7) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour') + interval '1 day');
  end if;
end $$;
do $$ begin
  if not exists (select 1 from curated_drop where id = 'a2e89a0c-1507-51e1-a893-aa5a76d31aaf') then
    insert into curated_drop (id, subscriber_id, status, intro, version, created_at, updated_at)
    values ('a2e89a0c-1507-51e1-a893-aa5a76d31aaf', 'a6133fff-c4e8-5e2a-891f-d49b00016357', 'DRAFT', 'Cette semaine, des matières qui tiennent chaud sans épaissir la silhouette, et une pièce plus marquée pour sortir.', 0, least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 14) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour') - interval '2 days', least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 14) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'));
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('f92e4dd6-56bb-58c8-b3d2-ab93394715d8', 'a2e89a0c-1507-51e1-a893-aa5a76d31aaf', 1, '7df789ee-2e56-5e20-a48d-9923a710a0b0', 'Le mérinos régule la température : idéal pour passer du métro au bureau chauffé.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('94ae8188-04d7-5887-8e23-1d53fa126461', 'a2e89a0c-1507-51e1-a893-aa5a76d31aaf', 2, '6e3ab531-c744-5ffd-aca9-2d779fb07b74', 'Le chino slim complète le blazer pour une tenue de bureau simple et nette.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('5134f905-2cb8-5df0-ba35-f7ba1071a2d4', 'a2e89a0c-1507-51e1-a893-aa5a76d31aaf', 3, '28977127-0877-5784-b370-91086d77ff7a', 'Des bottines Chelsea en daim, faciles à enfiler et assez habillées pour le bureau. Elles remplacent une paire de baskets usées.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('2b80d235-469d-54d6-b310-59f93d039ff0', 'a2e89a0c-1507-51e1-a893-aa5a76d31aaf', 4, 'ea160f4f-9d56-548b-93e8-b258080442b9', 'La chemise oxford est la base qui manquait à votre garde-robe : elle se porte seule ou sous un pull.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('4e178822-5606-50b5-9fbb-c1853756262a', 'a2e89a0c-1507-51e1-a893-aa5a76d31aaf', 5, '06457b73-c695-5cea-8cb1-329305058d1f', 'Un sac banane en nylon pour garder les mains libres en ville. Il se porte en bandoulière sur un manteau.');
    update curated_drop set status = 'PUBLISHED', week_of = (date_trunc('week', now() at time zone 'Europe/Paris')::date - 14), curator_name = 'Léa',
           published_by = 'c508ca2e-749c-5f7a-9d49-341fa6907081', published_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 14) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'), updated_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 14) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour')
     where id = 'a2e89a0c-1507-51e1-a893-aa5a76d31aaf';
    insert into drop_item_removal (drop_item_id, removed_at) values ('4e178822-5606-50b5-9fbb-c1853756262a', least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 14) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour') + interval '1 day');
  end if;
end $$;
do $$ begin
  if not exists (select 1 from curated_drop where id = 'b48a22c0-98a7-507a-95b7-69f5b1daec38') then
    insert into curated_drop (id, subscriber_id, status, intro, version, created_at, updated_at)
    values ('b48a22c0-98a7-507a-95b7-69f5b1daec38', 'eca4adf0-68b7-5ac7-8c80-c4a2d349ef69', 'DRAFT', 'Une semaine tournée vers le bureau : des coupes nettes, confortables du matin au soir.', 0, least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 7) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour') - interval '2 days', least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 7) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'));
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('9a53e017-bde1-5b0e-a155-ad1533f76c8d', 'b48a22c0-98a7-507a-95b7-69f5b1daec38', 1, '80afc248-5dca-57bd-aeeb-23c134584b34', 'Le jean ultra stretch a l''allure d''un jean classique et le confort d''un pantalon souple. La taille est élastique sans se voir.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('09e9b1ca-2853-535c-bec9-88bc4342304b', 'b48a22c0-98a7-507a-95b7-69f5b1daec38', 2, 'b81ddba8-c104-576f-8652-dd3c33f4bcb1', 'Une robe en jersey simple à enfiler, qui ne se froisse pas. Avec une veste, elle tient une journée de bureau.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('d094256d-c2aa-5da8-93b9-5cc4ca5c3e77', 'b48a22c0-98a7-507a-95b7-69f5b1daec38', 3, 'fd4ab0d4-ff85-51be-98cd-2334ebf43e1d', 'Des baskets en toile légères, faciles à glisser dans un sac de voyage. La semelle reste confortable toute la journée.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('916c9acc-8d65-58a8-9708-1b26592eec62', 'b48a22c0-98a7-507a-95b7-69f5b1daec38', 4, '8f5dbaa9-15e1-5dc3-816d-f880c28a0fdc', 'Une écharpe en cachemire, l''accessoire qui change une tenue d''hiver. Elle reste fine et ne fait pas d''épaisseur sous le manteau.');
    update curated_drop set status = 'PUBLISHED', week_of = (date_trunc('week', now() at time zone 'Europe/Paris')::date - 7), curator_name = 'Léa',
           published_by = 'c508ca2e-749c-5f7a-9d49-341fa6907081', published_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 7) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'), updated_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 7) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour')
     where id = 'b48a22c0-98a7-507a-95b7-69f5b1daec38';
    insert into drop_item_removal (drop_item_id, removed_at) values ('d094256d-c2aa-5da8-93b9-5cc4ca5c3e77', least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 7) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour') + interval '1 day');
  end if;
end $$;
do $$ begin
  if not exists (select 1 from curated_drop where id = '309f594c-05f2-5356-bcac-e6ad2af236b9') then
    insert into curated_drop (id, subscriber_id, status, intro, version, created_at, updated_at)
    values ('309f594c-05f2-5356-bcac-e6ad2af236b9', 'eca4adf0-68b7-5ac7-8c80-c4a2d349ef69', 'DRAFT', 'Cette semaine, des matières qui tiennent chaud sans épaissir la silhouette, et une pièce plus marquée pour sortir.', 0, least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 14) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour') - interval '2 days', least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 14) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'));
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('a124aed8-2476-5efd-bd7d-654279862ca3', '309f594c-05f2-5356-bcac-e6ad2af236b9', 1, 'cedd2051-d9fe-5c84-abb0-2eccaa654f10', 'Le pantalon large plissé fait l''effet d''un tailleur sans la rigidité. Il se porte avec des baskets comme avec des bottines.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('8755716c-bcc1-5617-8431-b8f66d751516', '309f594c-05f2-5356-bcac-e6ad2af236b9', 2, 'a21f70c3-f6a6-5f1b-8b54-a8c51cad41ef', 'Un col roulé côtelé fin, qui se glisse sous une veste sans ajouter de volume. La teinte sable adoucit les couleurs sombres.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('0bac3af9-ca23-59e5-82a8-45800eadfa10', '309f594c-05f2-5356-bcac-e6ad2af236b9', 3, '0b88eb17-0b56-56e1-888e-a0c1c0c1b566', 'Des baskets en toile légère pour la mi-saison. La semelle fine les rend discrètes sous un pantalon large.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('d0c81e37-4a8e-553c-8fd1-23e80a874872', '309f594c-05f2-5356-bcac-e6ad2af236b9', 4, 'bebc8338-a031-508f-a7ca-04ec309e75f0', 'Une écharpe en laine mélangée assez longue pour faire deux tours. La couleur apporte l''unique note vive de la tenue.');
    update curated_drop set status = 'PUBLISHED', week_of = (date_trunc('week', now() at time zone 'Europe/Paris')::date - 14), curator_name = 'Léa',
           published_by = 'c508ca2e-749c-5f7a-9d49-341fa6907081', published_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 14) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'), updated_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 14) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour')
     where id = '309f594c-05f2-5356-bcac-e6ad2af236b9';

  end if;
end $$;
do $$ begin
  if not exists (select 1 from curated_drop where id = 'ea13a975-6b2a-570f-a743-2d3a3f62f1e6') then
    insert into curated_drop (id, subscriber_id, status, intro, version, created_at, updated_at)
    values ('ea13a975-6b2a-570f-a743-2d3a3f62f1e6', 'eca4adf0-68b7-5ac7-8c80-c4a2d349ef69', 'DRAFT', 'Une sélection de bases solides : des pièces qui se combinent entre elles et prolongent ce que vous avez déjà.', 0, least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 21) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour') - interval '2 days', least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 21) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'));
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('523a640c-f39b-5bbf-a17b-d84a8666013f', 'ea13a975-6b2a-570f-a743-2d3a3f62f1e6', 1, 'bfdc4691-2773-57a4-84d5-4131b9dffde3', 'Le jean droit taille haute est la base qui manquait. La toile est rigide au début, puis se fait à la silhouette.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('c1229852-dbb6-5d71-ac69-461e31ddabfb', 'ea13a975-6b2a-570f-a743-2d3a3f62f1e6', 2, 'e086e081-d1d7-5c4a-a265-629aab2e591f', 'Le t-shirt AIRism sèche vite et ne marque pas la transpiration. Le col rond reste net après lavage.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('d9f910fd-079b-5e24-8548-85c6981ad2a6', 'ea13a975-6b2a-570f-a743-2d3a3f62f1e6', 3, '3250289d-8261-5891-9266-22b363795313', 'La robe chemise se porte fermée et ceinturée, ou ouverte sur un jean. La popeline épaisse ne laisse rien deviner.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('755b4ff6-c94a-5c04-a66a-c7974bdc999e', 'ea13a975-6b2a-570f-a743-2d3a3f62f1e6', 4, 'b9257326-e2bc-5ee5-b50c-f06a4cc37d2a', 'Un sac en cuir de taille moyenne qui contient un ordinateur 13 pouces. Il structure une tenue simple.');
    update curated_drop set status = 'PUBLISHED', week_of = (date_trunc('week', now() at time zone 'Europe/Paris')::date - 21), curator_name = 'Léa',
           published_by = 'c508ca2e-749c-5f7a-9d49-341fa6907081', published_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 21) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'), updated_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 21) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour')
     where id = 'ea13a975-6b2a-570f-a743-2d3a3f62f1e6';
    insert into drop_item_removal (drop_item_id, removed_at) values ('d9f910fd-079b-5e24-8548-85c6981ad2a6', least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 21) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour') + interval '1 day');
  end if;
end $$;
do $$ begin
  if not exists (select 1 from curated_drop where id = '49891111-f3b2-5f1d-83c1-d9ca44c90092') then
    insert into curated_drop (id, subscriber_id, status, intro, version, created_at, updated_at)
    values ('49891111-f3b2-5f1d-83c1-d9ca44c90092', 'bada6588-8810-5f2a-9802-800049e64403', 'DRAFT', 'Des pièces faciles pour vos week-ends, et deux accessoires pour changer d''allure sans effort.', 0, least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 7) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour') - interval '2 days', least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 7) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'));
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('c386ab55-8411-570a-b500-c36e3f97d2e9', '49891111-f3b2-5f1d-83c1-d9ca44c90092', 1, '64ea4b52-0c73-5109-a01e-dc0627f915b2', 'Un sweat épais au tombé net, qui garde sa forme lavage après lavage. La teinte grège s''accorde avec tout.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('d6efbb57-86cc-5030-a394-cd88f802f086', '49891111-f3b2-5f1d-83c1-d9ca44c90092', 2, '1a352eb1-1209-5988-b046-460f698e3494', 'Un jogger en molleton assez net pour sortir. La cheville resserrée met les baskets en valeur.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('846fb5fd-5545-5c12-b6d5-42fb6546b807', '49891111-f3b2-5f1d-83c1-d9ca44c90092', 3, 'b0e94a37-1c86-5688-beb4-9bbbf6d9ee46', 'Une casquette en velours côtelé pour les jours sans coiffure. La teinte brune se marie avec les tons sourds de la sélection.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('cbcf0c41-79b2-5417-9b56-7e40a8da68b2', '49891111-f3b2-5f1d-83c1-d9ca44c90092', 4, '7764480b-7484-5158-b8cf-520cc14f03a2', 'Un jogging en molleton pour les journées à la maison. La coupe fuselée évite l''effet pyjama.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('6917197c-ad85-568a-bce4-548d9d5751c7', '49891111-f3b2-5f1d-83c1-d9ca44c90092', 5, '0b88eb17-0b56-56e1-888e-a0c1c0c1b566', 'Des baskets en toile légère pour la mi-saison. La semelle fine les rend discrètes sous un pantalon large.');
    update curated_drop set status = 'PUBLISHED', week_of = (date_trunc('week', now() at time zone 'Europe/Paris')::date - 7), curator_name = 'Sacha',
           published_by = 'cb2922ef-149d-5ff4-ada7-06f2fb0427e8', published_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 7) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'), updated_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 7) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour')
     where id = '49891111-f3b2-5f1d-83c1-d9ca44c90092';
    insert into drop_item_removal (drop_item_id, removed_at) values ('cbcf0c41-79b2-5417-9b56-7e40a8da68b2', least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 7) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour') + interval '1 day');
  end if;
end $$;
do $$ begin
  if not exists (select 1 from curated_drop where id = '48d02639-c14a-502e-a2b2-475f02b0361c') then
    insert into curated_drop (id, subscriber_id, status, intro, version, created_at, updated_at)
    values ('48d02639-c14a-502e-a2b2-475f02b0361c', 'bada6588-8810-5f2a-9802-800049e64403', 'DRAFT', 'Une sélection de bases solides : des pièces qui se combinent entre elles et prolongent ce que vous avez déjà.', 0, least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 14) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour') - interval '2 days', least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 14) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'));
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('c98a408e-afd5-58e5-a62b-95d98af71bcb', '48d02639-c14a-502e-a2b2-475f02b0361c', 1, '75b2b74f-7e4c-5626-9cb3-91ae67023636', 'Un t-shirt épais qui garde sa tenue après lavage. La coupe oversize se rentre à moitié dans un pantalon taille haute.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('5ffe9e4c-5f84-542a-bba6-65df83c49ec1', '48d02639-c14a-502e-a2b2-475f02b0361c', 2, 'b2af5de1-fc8f-55c1-bb17-eb2d8bd364f6', 'Le jean baggy brut donne une silhouette décontractée sans faire négligé. Il se porte avec des baskets comme avec des mocassins.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('b6a08024-8e45-562b-b611-dcaf9a4b3bab', '48d02639-c14a-502e-a2b2-475f02b0361c', 3, 'ba77d688-4988-504e-bbee-dcc7fa8f0a18', 'Des baskets en cuir blanc, la paire qui va avec tout le reste. Le cuir se patine au lieu de s''abîmer.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('9a6394aa-53d3-5877-96bf-74edb6405750', '48d02639-c14a-502e-a2b2-475f02b0361c', 4, '06457b73-c695-5cea-8cb1-329305058d1f', 'Un sac banane en nylon pour garder les mains libres en ville. Il se porte en bandoulière sur un manteau.');
    update curated_drop set status = 'PUBLISHED', week_of = (date_trunc('week', now() at time zone 'Europe/Paris')::date - 14), curator_name = 'Sacha',
           published_by = 'cb2922ef-149d-5ff4-ada7-06f2fb0427e8', published_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 14) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'), updated_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 14) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour')
     where id = '48d02639-c14a-502e-a2b2-475f02b0361c';

  end if;
end $$;
do $$ begin
  if not exists (select 1 from curated_drop where id = '38da0822-91ac-55a1-8484-3fa13103a64e') then
    insert into curated_drop (id, subscriber_id, status, intro, version, created_at, updated_at)
    values ('38da0822-91ac-55a1-8484-3fa13103a64e', '5c687f5e-0fd2-5db0-987e-2e1f77d71e68', 'DRAFT', 'Cette semaine, des matières qui tiennent chaud sans épaissir la silhouette, et une pièce plus marquée pour sortir.', 0, least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 7) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour') - interval '2 days', least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 7) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'));
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('7d944ec2-896e-5b9b-85c0-36df4bdf6183', '38da0822-91ac-55a1-8484-3fa13103a64e', 1, 'cedd2051-d9fe-5c84-abb0-2eccaa654f10', 'Le pantalon large plissé fait l''effet d''un tailleur sans la rigidité. Il se porte avec des baskets comme avec des bottines.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('aa6e0855-00fd-5ecb-b219-d0a789d68395', '38da0822-91ac-55a1-8484-3fa13103a64e', 2, '4b2056a6-6c2f-538a-8751-b6b5fe7c7c00', 'Un cardigan en cachemire qui dure des années. Porté ouvert, il ne serre pas aux épaules.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('3f407308-e843-59b4-83e6-979ffba9dd70', '38da0822-91ac-55a1-8484-3fa13103a64e', 3, 'fd4ab0d4-ff85-51be-98cd-2334ebf43e1d', 'Des baskets en toile légères, faciles à glisser dans un sac de voyage. La semelle reste confortable toute la journée.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('ce0d17a1-76af-5725-bb82-2053a5a494c3', '38da0822-91ac-55a1-8484-3fa13103a64e', 4, '159c835b-e7e0-5df4-8fc5-99cd80142c52', 'Un tote bag en toile robuste pour les courses ou l''ordinateur. Il remplace un sac en plastique et dure des années.');
    update curated_drop set status = 'PUBLISHED', week_of = (date_trunc('week', now() at time zone 'Europe/Paris')::date - 7), curator_name = 'Sacha',
           published_by = 'cb2922ef-149d-5ff4-ada7-06f2fb0427e8', published_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 7) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'), updated_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 7) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour')
     where id = '38da0822-91ac-55a1-8484-3fa13103a64e';
    insert into drop_item_removal (drop_item_id, removed_at) values ('ce0d17a1-76af-5725-bb82-2053a5a494c3', least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 7) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour') + interval '1 day');
  end if;
end $$;
do $$ begin
  if not exists (select 1 from curated_drop where id = 'de4cb53e-63a5-5553-9b1c-45bb23d82059') then
    insert into curated_drop (id, subscriber_id, status, intro, version, created_at, updated_at)
    values ('de4cb53e-63a5-5553-9b1c-45bb23d82059', '5c687f5e-0fd2-5db0-987e-2e1f77d71e68', 'DRAFT', 'Une semaine tournée vers le bureau : des coupes nettes, confortables du matin au soir.', 0, least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 14) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour') - interval '2 days', least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 14) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'));
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('832fb8b5-1885-53fc-a853-f088444bb35d', 'de4cb53e-63a5-5553-9b1c-45bb23d82059', 1, '80afc248-5dca-57bd-aeeb-23c134584b34', 'Le jean ultra stretch a l''allure d''un jean classique et le confort d''un pantalon souple. La taille est élastique sans se voir.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('12920e82-5ce4-55a3-82d3-616c3becb162', 'de4cb53e-63a5-5553-9b1c-45bb23d82059', 2, 'b7efbd66-b0e5-53b3-aa9d-b7d3311011ff', 'La jupe longue plissée apporte du mouvement. Elle se porte avec une maille fine rentrée à l''avant.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('24cd1789-b90b-5d1d-9b50-efbc8677a5dd', 'de4cb53e-63a5-5553-9b1c-45bb23d82059', 3, 'ba77d688-4988-504e-bbee-dcc7fa8f0a18', 'Des baskets en cuir blanc, la paire qui va avec tout le reste. Le cuir se patine au lieu de s''abîmer.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('f015eb26-d6e4-566a-bbde-b1e2157d878b', 'de4cb53e-63a5-5553-9b1c-45bb23d82059', 4, '8f5dbaa9-15e1-5dc3-816d-f880c28a0fdc', 'Une écharpe en cachemire, l''accessoire qui change une tenue d''hiver. Elle reste fine et ne fait pas d''épaisseur sous le manteau.');
    update curated_drop set status = 'PUBLISHED', week_of = (date_trunc('week', now() at time zone 'Europe/Paris')::date - 14), curator_name = 'Sacha',
           published_by = 'cb2922ef-149d-5ff4-ada7-06f2fb0427e8', published_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 14) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'), updated_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 14) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour')
     where id = 'de4cb53e-63a5-5553-9b1c-45bb23d82059';

  end if;
end $$;
do $$ begin
  if not exists (select 1 from curated_drop where id = 'df8d792d-be67-5dd5-ab89-4858f76ed4b1') then
    insert into curated_drop (id, subscriber_id, status, intro, version, created_at, updated_at)
    values ('df8d792d-be67-5dd5-ab89-4858f76ed4b1', '9c12052b-58b2-5f08-909a-39a929d23229', 'DRAFT', 'Une sélection de bases solides : des pièces qui se combinent entre elles et prolongent ce que vous avez déjà.', 0, least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 7) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour') - interval '2 days', least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 7) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'));
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('145bd8ee-8b9f-5f1c-86f2-1146b7b4a5e5', 'df8d792d-be67-5dd5-ab89-4858f76ed4b1', 1, 'e086e081-d1d7-5c4a-a265-629aab2e591f', 'Le t-shirt AIRism sèche vite et ne marque pas la transpiration. Le col rond reste net après lavage.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('2d3713a4-c659-5ec8-9c57-b230418e9115', 'df8d792d-be67-5dd5-ab89-4858f76ed4b1', 2, '6e3ab531-c744-5ffd-aca9-2d779fb07b74', 'Le chino slim complète le blazer pour une tenue de bureau simple et nette.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('5574e015-a2b6-546c-bc61-c7730cc99f16', 'df8d792d-be67-5dd5-ab89-4858f76ed4b1', 3, '0b88eb17-0b56-56e1-888e-a0c1c0c1b566', 'Des baskets en toile légère pour la mi-saison. La semelle fine les rend discrètes sous un pantalon large.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('c4500a54-3dcc-5191-abeb-bf2cb09e6461', 'df8d792d-be67-5dd5-ab89-4858f76ed4b1', 4, 'b0e94a37-1c86-5688-beb4-9bbbf6d9ee46', 'Une casquette en velours côtelé pour les jours sans coiffure. La teinte brune se marie avec les tons sourds de la sélection.');
    update curated_drop set status = 'PUBLISHED', week_of = (date_trunc('week', now() at time zone 'Europe/Paris')::date - 7), curator_name = 'Sacha',
           published_by = 'cb2922ef-149d-5ff4-ada7-06f2fb0427e8', published_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 7) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'), updated_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 7) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour')
     where id = 'df8d792d-be67-5dd5-ab89-4858f76ed4b1';

  end if;
end $$;
do $$ begin
  if not exists (select 1 from curated_drop where id = 'b96a71b3-7006-5bd4-be21-cf514197bb96') then
    insert into curated_drop (id, subscriber_id, status, intro, version, created_at, updated_at)
    values ('b96a71b3-7006-5bd4-be21-cf514197bb96', '9c12052b-58b2-5f08-909a-39a929d23229', 'DRAFT', 'Des pièces faciles pour vos week-ends, et deux accessoires pour changer d''allure sans effort.', 0, least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 14) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour') - interval '2 days', least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 14) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'));
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('772939c0-6184-5f1a-869a-df84b64c2e1d', 'b96a71b3-7006-5bd4-be21-cf514197bb96', 1, 'b996495b-8683-5548-b0e5-3b831564e2d9', 'La chemise en flanelle se porte ouverte sur un t-shirt ou fermée seule. La matière est chaude sans gratter.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('96ec067b-f8cd-5c1d-9f3f-2f245ec02d9c', 'b96a71b3-7006-5bd4-be21-cf514197bb96', 2, '1a352eb1-1209-5988-b046-460f698e3494', 'Un jogger en molleton assez net pour sortir. La cheville resserrée met les baskets en valeur.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('3e9ed631-5a16-5637-9698-91e7256c8fb0', 'b96a71b3-7006-5bd4-be21-cf514197bb96', 3, 'ba77d688-4988-504e-bbee-dcc7fa8f0a18', 'Des baskets en cuir blanc, la paire qui va avec tout le reste. Le cuir se patine au lieu de s''abîmer.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('2a31fff2-205f-5f85-a800-044c6ae18e12', 'b96a71b3-7006-5bd4-be21-cf514197bb96', 4, '06457b73-c695-5cea-8cb1-329305058d1f', 'Un sac banane en nylon pour garder les mains libres en ville. Il se porte en bandoulière sur un manteau.');
    update curated_drop set status = 'PUBLISHED', week_of = (date_trunc('week', now() at time zone 'Europe/Paris')::date - 14), curator_name = 'Sacha',
           published_by = 'cb2922ef-149d-5ff4-ada7-06f2fb0427e8', published_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 14) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'), updated_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 14) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour')
     where id = 'b96a71b3-7006-5bd4-be21-cf514197bb96';
    insert into drop_item_removal (drop_item_id, removed_at) values ('772939c0-6184-5f1a-869a-df84b64c2e1d', least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 14) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour') + interval '1 day');
  end if;
end $$;
do $$ begin
  if not exists (select 1 from curated_drop where id = 'db92325d-f832-5871-861f-ca9175df1859') then
    insert into curated_drop (id, subscriber_id, status, intro, version, created_at, updated_at)
    values ('db92325d-f832-5871-861f-ca9175df1859', '9a5342ed-a3b2-51d1-bf33-e4a9006a87c0', 'DRAFT', 'Cette semaine, des matières qui tiennent chaud sans épaissir la silhouette, et une pièce plus marquée pour sortir.', 0, least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 7) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour') - interval '2 days', least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 7) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'));
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('f912d96c-3054-5dbc-b1f7-e78abc0ab626', 'db92325d-f832-5871-861f-ca9175df1859', 1, '1f7d7f48-23d2-5acb-ae00-1cea6b9f23bf', 'La veste en cuir synthétique est la pièce « sortie » de la semaine. La coupe courte équilibre les bas amples.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('d31e0603-e55a-5259-afa6-b705b05d4b5c', 'db92325d-f832-5871-861f-ca9175df1859', 2, '4d57b1cb-e39c-5cb1-963e-80163a9a131d', 'Une robe portefeuille satinée, réglable à la taille grâce au lien. Elle passe d''un dîner à une soirée sans changer de chaussures.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('110ee6bf-796a-52db-9af7-79b8b6146ebe', 'db92325d-f832-5871-861f-ca9175df1859', 3, '053054c4-958d-58b1-a677-bd7a24853869', 'Des mocassins à semelle épaisse : l''allure d''une chaussure habillée, le confort d''une basket.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('d1a55efa-4008-5596-a571-0b4540bda965', 'db92325d-f832-5871-861f-ca9175df1859', 4, 'b9257326-e2bc-5ee5-b50c-f06a4cc37d2a', 'Un sac en cuir de taille moyenne qui contient un ordinateur 13 pouces. Il structure une tenue simple.');
    update curated_drop set status = 'PUBLISHED', week_of = (date_trunc('week', now() at time zone 'Europe/Paris')::date - 7), curator_name = 'Sacha',
           published_by = 'cb2922ef-149d-5ff4-ada7-06f2fb0427e8', published_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 7) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'), updated_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 7) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour')
     where id = 'db92325d-f832-5871-861f-ca9175df1859';

  end if;
end $$;
do $$ begin
  if not exists (select 1 from curated_drop where id = 'e7fc2e73-ecdb-5e23-b629-cd79e5193964') then
    insert into curated_drop (id, subscriber_id, status, intro, version, created_at, updated_at)
    values ('e7fc2e73-ecdb-5e23-b629-cd79e5193964', '9a5342ed-a3b2-51d1-bf33-e4a9006a87c0', 'DRAFT', 'Une semaine tournée vers le bureau : des coupes nettes, confortables du matin au soir.', 0, least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 14) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour') - interval '2 days', least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 14) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'));
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('dafebbec-782b-503b-a8ec-a212ee1beb09', 'e7fc2e73-ecdb-5e23-b629-cd79e5193964', 1, '6e100328-1efd-532d-af85-5cf7016e0fde', 'Un top côtelé neutre qui sert de base sous une veste comme sous une maille. Le col rond reste sage pour le bureau.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('93a5e9d5-3e64-58a8-b69b-0e2e131204b9', 'e7fc2e73-ecdb-5e23-b629-cd79e5193964', 2, 'cc3ef42f-22b9-55ad-8ecb-6d8bd4fac979', 'Une robe courte en maille noire, la pièce sûre pour un dîner. Avec des bottes, elle passe aussi l''hiver.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('bc6707b6-3471-552b-8013-44e904b2c2ee', 'e7fc2e73-ecdb-5e23-b629-cd79e5193964', 3, 'f993a844-20ca-567e-9027-672cd511a682', 'Des bottes à talon carré, stable pour marcher. Elles habillent un jean comme une robe longue.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('3c00e7da-4cae-58fd-821f-a649ff4bcc10', 'e7fc2e73-ecdb-5e23-b629-cd79e5193964', 4, '8f5dbaa9-15e1-5dc3-816d-f880c28a0fdc', 'Une écharpe en cachemire, l''accessoire qui change une tenue d''hiver. Elle reste fine et ne fait pas d''épaisseur sous le manteau.');
    update curated_drop set status = 'PUBLISHED', week_of = (date_trunc('week', now() at time zone 'Europe/Paris')::date - 14), curator_name = 'Sacha',
           published_by = 'cb2922ef-149d-5ff4-ada7-06f2fb0427e8', published_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 14) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'), updated_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 14) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour')
     where id = 'e7fc2e73-ecdb-5e23-b629-cd79e5193964';
    insert into drop_item_removal (drop_item_id, removed_at) values ('dafebbec-782b-503b-a8ec-a212ee1beb09', least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 14) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour') + interval '1 day');
  end if;
end $$;
do $$ begin
  if not exists (select 1 from curated_drop where id = '1de905ab-1110-5b35-a13d-d6835548a1b5') then
    insert into curated_drop (id, subscriber_id, status, intro, version, created_at, updated_at)
    values ('1de905ab-1110-5b35-a13d-d6835548a1b5', '9a5342ed-a3b2-51d1-bf33-e4a9006a87c0', 'DRAFT', 'Une sélection de bases solides : des pièces qui se combinent entre elles et prolongent ce que vous avez déjà.', 0, least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 21) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour') - interval '2 days', least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 21) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'));
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('c917000d-fb7b-5e50-b322-7087639b9581', '1de905ab-1110-5b35-a13d-d6835548a1b5', 1, '3250289d-8261-5891-9266-22b363795313', 'La robe chemise se porte fermée et ceinturée, ou ouverte sur un jean. La popeline épaisse ne laisse rien deviner.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('f02d5360-0d22-59c7-92e3-dfc4656eb6ec', '1de905ab-1110-5b35-a13d-d6835548a1b5', 2, 'f99dd9f6-3842-5830-9cc1-b0f290367499', 'Une jupe trapèze en velours qui donne de la tenue sans serrer. Le velours habille une maille toute simple.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('b56cf53c-de2a-5970-af39-90794cef829c', '1de905ab-1110-5b35-a13d-d6835548a1b5', 3, 'fd4ab0d4-ff85-51be-98cd-2334ebf43e1d', 'Des baskets en toile légères, faciles à glisser dans un sac de voyage. La semelle reste confortable toute la journée.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('42ad3fb9-27c8-5a29-9ef6-b7338980a441', '1de905ab-1110-5b35-a13d-d6835548a1b5', 4, 'bebc8338-a031-508f-a7ca-04ec309e75f0', 'Une écharpe en laine mélangée assez longue pour faire deux tours. La couleur apporte l''unique note vive de la tenue.');
    update curated_drop set status = 'PUBLISHED', week_of = (date_trunc('week', now() at time zone 'Europe/Paris')::date - 21), curator_name = 'Sacha',
           published_by = 'cb2922ef-149d-5ff4-ada7-06f2fb0427e8', published_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 21) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'), updated_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 21) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour')
     where id = '1de905ab-1110-5b35-a13d-d6835548a1b5';

  end if;
end $$;

-- Drops de la semaine : Hugo publié, brouillons de Nora (une explication manque) et de Léonie
do $$ begin
  if not exists (select 1 from curated_drop where id = '9933203c-34f6-54f3-b7f2-a52e5b5953b2') then
    insert into curated_drop (id, subscriber_id, status, intro, version, created_at, updated_at)
    values ('9933203c-34f6-54f3-b7f2-a52e5b5953b2', 'bada6588-8810-5f2a-9802-800049e64403', 'DRAFT', 'Des pièces faciles pour vos week-ends, et deux accessoires pour changer d''allure sans effort.', 0, least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 0) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour') - interval '2 days', least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 0) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'));
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('b2cc781e-311a-5a7f-8edc-b276bdf43c0d', '9933203c-34f6-54f3-b7f2-a52e5b5953b2', 1, 'e086e081-d1d7-5c4a-a265-629aab2e591f', 'Le t-shirt AIRism sèche vite et ne marque pas la transpiration. Le col rond reste net après lavage.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('f8fe93d3-851d-558a-b087-a01e95e3260a', '9933203c-34f6-54f3-b7f2-a52e5b5953b2', 2, '79bef281-ccca-5323-ba8a-5917ce160e42', 'Un cargo sobre, sans poches volumineuses, pour vos week-ends décontractés.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('142ae3db-6083-55f9-b44d-240a19b3bcfe', '9933203c-34f6-54f3-b7f2-a52e5b5953b2', 3, 'b996495b-8683-5548-b0e5-3b831564e2d9', 'La chemise en flanelle se porte ouverte sur un t-shirt ou fermée seule. La matière est chaude sans gratter.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('388be978-c233-58b5-9153-b560d621840e', '9933203c-34f6-54f3-b7f2-a52e5b5953b2', 4, '29f74b7a-0a2c-542b-a3dd-21ba702d702a', 'Des derbies en cuir pour les occasions plus formelles, avec une semelle confortable pour la journée.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('77287e69-d23c-5865-a797-18ff7dedd5d9', '9933203c-34f6-54f3-b7f2-a52e5b5953b2', 5, 'bebc8338-a031-508f-a7ca-04ec309e75f0', 'Une écharpe en laine mélangée assez longue pour faire deux tours. La couleur apporte l''unique note vive de la tenue.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('a2798d4b-0322-5814-9bfb-65a6a2510c3d', '9933203c-34f6-54f3-b7f2-a52e5b5953b2', 6, '159c835b-e7e0-5df4-8fc5-99cd80142c52', 'Un tote bag en toile robuste pour les courses ou l''ordinateur. Il remplace un sac en plastique et dure des années.');
    update curated_drop set status = 'PUBLISHED', week_of = (date_trunc('week', now() at time zone 'Europe/Paris')::date - 0), curator_name = 'Sacha',
           published_by = 'cb2922ef-149d-5ff4-ada7-06f2fb0427e8', published_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 0) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'), updated_at = least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 0) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour')
     where id = '9933203c-34f6-54f3-b7f2-a52e5b5953b2';

  end if;
end $$;
do $$ begin
  if not exists (select 1 from curated_drop where id = 'aa13dca5-cc7e-5c57-bbc4-d68d3aceef14') then
    insert into curated_drop (id, subscriber_id, status, intro, version, created_at, updated_at)
    values ('aa13dca5-cc7e-5c57-bbc4-d68d3aceef14', '0cd786c8-13ba-5a0b-b412-ba55be5239ec', 'DRAFT', 'Une sélection de bases solides : des pièces qui se combinent entre elles et prolongent ce que vous avez déjà.', 0, least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 0) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour') - interval '2 days', least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 0) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'));
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('33d63cc5-1040-53a4-b3ce-3fa8888357d0', 'aa13dca5-cc7e-5c57-bbc4-d68d3aceef14', 1, '75b2b74f-7e4c-5626-9cb3-91ae67023636', 'Un t-shirt épais qui garde sa tenue après lavage. La coupe oversize se rentre à moitié dans un pantalon taille haute.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('6f64b5e3-bbd5-5b27-9b0a-826a340ab206', 'aa13dca5-cc7e-5c57-bbc4-d68d3aceef14', 2, 'bfdc4691-2773-57a4-84d5-4131b9dffde3', 'Le jean droit taille haute est la base qui manquait. La toile est rigide au début, puis se fait à la silhouette.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('2aecadb0-925c-53c9-b6c2-19ff950dc3bd', 'aa13dca5-cc7e-5c57-bbc4-d68d3aceef14', 3, 'b81ddba8-c104-576f-8652-dd3c33f4bcb1', 'Une robe en jersey simple à enfiler, qui ne se froisse pas. Avec une veste, elle tient une journée de bureau.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('d4d4330d-a32b-5fcd-8bac-dd2410e22a00', 'aa13dca5-cc7e-5c57-bbc4-d68d3aceef14', 4, 'ba77d688-4988-504e-bbee-dcc7fa8f0a18', 'Des baskets en cuir blanc, la paire qui va avec tout le reste. Le cuir se patine au lieu de s''abîmer.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('7524d762-524a-5c71-ad96-908988207ce7', 'aa13dca5-cc7e-5c57-bbc4-d68d3aceef14', 5, 'cc3ef42f-22b9-55ad-8ecb-6d8bd4fac979', '');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('57da701d-d972-5ce3-923a-1213a918a772', 'aa13dca5-cc7e-5c57-bbc4-d68d3aceef14', 6, '35bdb597-9732-5efc-b45a-98aa478deb6e', 'Une robe midi plissée qui bouge bien et reste opaque. Je sais que la marque ne vous plaît pas d''habitude : cette coupe-ci est l''exception.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('f0c2cd46-c8e2-50c4-8e73-1dd0abff1955', 'aa13dca5-cc7e-5c57-bbc4-d68d3aceef14', 7, '64ea4b52-0c73-5109-a01e-dc0627f915b2', 'Un sweat épais au tombé net, qui garde sa forme lavage après lavage. La teinte grège s''accorde avec tout.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('a54ee3e8-7a33-549c-b6c6-457dc4d94f96', 'aa13dca5-cc7e-5c57-bbc4-d68d3aceef14', 8, '06457b73-c695-5cea-8cb1-329305058d1f', 'Un sac banane pour garder les mains libres en ville. Il se porte en bandoulière sur un manteau.');


  end if;
end $$;
do $$ begin
  if not exists (select 1 from curated_drop where id = '35526253-ec01-5402-babb-248ef22ab87f') then
    insert into curated_drop (id, subscriber_id, status, intro, version, created_at, updated_at)
    values ('35526253-ec01-5402-babb-248ef22ab87f', '5c687f5e-0fd2-5db0-987e-2e1f77d71e68', 'DRAFT', 'Une semaine tournée vers le bureau : des coupes nettes, confortables du matin au soir.', 0, least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 0) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour') - interval '2 days', least(((date_trunc('week', now() at time zone 'Europe/Paris')::date - 0) + time '08:00') at time zone 'Europe/Paris', now() - interval '1 hour'));
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('4a40c32d-905b-51ef-be6d-4ee7660a90af', '35526253-ec01-5402-babb-248ef22ab87f', 1, 'd2c7abe7-b3dd-54a0-acfb-edf4ecdb12dc', 'Une jupe plissée longue dans une teinte sombre. Elle se marie avec toutes les mailles claires de la sélection.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('4fc8daa6-8f3c-5e5c-b286-8a62809cdeed', '35526253-ec01-5402-babb-248ef22ab87f', 2, '86675527-1a41-55dc-834e-17e710bec9ef', 'Le pantalon large taille haute allonge la jambe. La matière fluide évite l''effet rigide des pantalons de tailleur.');
    insert into drop_item (id, drop_id, position, product_id, explanation) values ('5573ce3a-7457-5f2d-acaa-68e0a1a897a5', '35526253-ec01-5402-babb-248ef22ab87f', 3, '64ea4b52-0c73-5109-a01e-dc0627f915b2', 'Un sweat épais au tombé net, qui garde sa forme lavage après lavage. La teinte grège s''accorde avec tout.');


  end if;
end $$;

-- Inspirations (module editorial, ADR 0021) : visuels SVG, acceptés par la base seulement
insert into inspiration (id, title, excerpt, body, status, image_content, image_type, image_updated_at, created_by, created_at, updated_at, published_at)
values ('a47c3de2-6069-591b-b33a-d76704ea3a7e', 'Le vestiaire capsule de l''hiver', 'Dix pièces, trente tenues : la méthode pour traverser la saison sans acheter plus.', 'Un vestiaire capsule repose sur une palette courte et des matières qui se répondent. Commencez par un manteau neutre, deux mailles, un pantalon droit et une paire de bottines. Ajoutez ensuite une seule pièce de couleur : elle suffit à renouveler l''ensemble.', 'PUBLISHED', decode('PHN2ZyB4bWxucz0iaHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmciIHZpZXdCb3g9IjAgMCA4MDAgMTAwMCIgd2lkdGg9IjgwMCIgaGVpZ2h0PSIxMDAwIj4KPHJlY3Qgd2lkdGg9IjgwMCIgaGVpZ2h0PSIxMDAwIiBmaWxsPSIjRUZFOUUxIi8+CjxjaXJjbGUgY3g9IjYyMCIgY3k9IjIyMCIgcj0iMTcwIiBmaWxsPSIjQjlBMzhBIiBvcGFjaXR5PSIuMzUiLz4KPHJlY3QgeD0iMCIgeT0iODIwIiB3aWR0aD0iODAwIiBoZWlnaHQ9IjE4MCIgZmlsbD0iI0I5QTM4QSIgb3BhY2l0eT0iLjE4Ii8+CjxnIHRyYW5zZm9ybT0idHJhbnNsYXRlKDgwIDEyMCkgc2NhbGUoMi40KSI+PGcgc3Ryb2tlLWxpbmVqb2luPSJyb3VuZCI+PHBhdGggZD0iTTYyIDE4IEw4NiAxMCBMMTAwIDYwIEwxMTQgMTAgTDEzOCAxOCBMMTY0IDUyIEwxNzQgMTUwIEwxNTYgMTU0IEwxNDYgODAgTDE1MiAxOTYgTDQ4IDE5NiBMNTQgODAgTDQ0IDE1NCBMMjYgMTUwIEwzNiA1MiBaIiBmaWxsPSIjOEE3MzYwIiBzdHJva2U9IiM1YTRiM2UiIHN0cm9rZS13aWR0aD0iMiIvPgogICAgPHBhdGggZD0iTTg2IDEwIEw3OCA0MCBMOTIgNDYgTDEwMCA2MCBMMTA4IDQ2IEwxMjIgNDAgTDExNCAxMCIgZmlsbD0ibm9uZSIgc3Ryb2tlPSIjNmM1YTRiIiBzdHJva2Utd2lkdGg9IjMiLz4KICAgIDxsaW5lIHgxPSIxMDAiIHkxPSI2MCIgeDI9IjEwMCIgeTI9IjE5NiIgc3Ryb2tlPSIjNmM1YTRiIiBzdHJva2Utd2lkdGg9IjIiLz4KICAgIDxyZWN0IHg9IjU0IiB5PSIxMDQiIHdpZHRoPSI5MiIgaGVpZ2h0PSI4IiBmaWxsPSIjNmM1YTRiIiBvcGFjaXR5PSIuNiIvPjwvZz48L2c+CjxnIHRyYW5zZm9ybT0idHJhbnNsYXRlKDQzMCA0MjApIHNjYWxlKDEuNikiPjxnIHN0cm9rZS1saW5lam9pbj0icm91bmQiPjxwYXRoIGQ9Ik02MiAzMCBMODQgMjIgUTEwMCAzMiAxMTYgMjIgTDEzOCAzMCBMMTY2IDY0IEwxNzQgMTUwIEwxNTYgMTU0IEwxNDYgODQgTDE0NCAxNzYgTDU2IDE3NiBMNTQgODQgTDQ0IDE1NCBMMjYgMTUwIEwzNCA2NCBaIiBmaWxsPSIjRDhDN0IwIiBzdHJva2U9IiM4YzgxNzIiIHN0cm9rZS13aWR0aD0iMiIvPgogICAgPHBhdGggZD0iTTg0IDIyIFExMDAgMzIgMTE2IDIyIiBmaWxsPSJub25lIiBzdHJva2U9IiNhODliODkiIHN0cm9rZS13aWR0aD0iNiIvPgogICAgPHJlY3QgeD0iNTYiIHk9IjE2NiIgd2lkdGg9Ijg4IiBoZWlnaHQ9IjEwIiBmaWxsPSIjYTg5Yjg5IiBvcGFjaXR5PSIuNSIvPgogICAgPHBhdGggZD0iTTI2IDE1MCBMNDQgMTU0IEw0NSAxNDQgTDI4IDE0MCBaIE0xNzQgMTUwIEwxNTYgMTU0IEwxNTUgMTQ0IEwxNzIgMTQwIFoiIGZpbGw9IiNhODliODkiIG9wYWNpdHk9Ii41Ii8+PC9nPjwvZz4KPGcgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoMTIwIDc2MCkgc2NhbGUoMS4yKSI+PGcgc3Ryb2tlLWxpbmVqb2luPSJyb3VuZCI+PHBhdGggZD0iTTcwIDM0IEwxMjAgMzQgTDEyMiAxMTAgTDE2NiAxMjIgUTE3OCAxMjggMTc2IDE0MiBMMTc2IDE0OCBMNjYgMTQ4IFoiIGZpbGw9IiMyQTIzMjAiIHN0cm9rZT0iIzFiMTcxNSIgc3Ryb2tlLXdpZHRoPSIyIi8+CiAgICA8cmVjdCB4PSI2NCIgeT0iMTQ2IiB3aWR0aD0iMTE0IiBoZWlnaHQ9IjEyIiByeD0iMyIgZmlsbD0iIzE5MTUxMyIvPgogICAgPHBhdGggZD0iTTExOCA1NiBRMTEwIDgwIDEyMCAxMDAiIGZpbGw9Im5vbmUiIHN0cm9rZT0iIzNkMzMyZSIgc3Ryb2tlLXdpZHRoPSIzIi8+PC9nPjwvZz4KPC9zdmc+', 'base64'), 'image/svg+xml', now() - interval '30 days 0 minutes', 'c508ca2e-749c-5f7a-9d49-341fa6907081', now() - interval '30 days 0 minutes', now() - interval '7 days 0 minutes', now() - interval '7 days 0 minutes')
on conflict do nothing;
insert into inspiration_product (inspiration_id, position, product_id)
values ('a47c3de2-6069-591b-b33a-d76704ea3a7e', 1, '478e5b24-2339-58c1-9787-af3e692d607b') on conflict do nothing;
insert into inspiration_product (inspiration_id, position, product_id)
values ('a47c3de2-6069-591b-b33a-d76704ea3a7e', 2, 'a21f70c3-f6a6-5f1b-8b54-a8c51cad41ef') on conflict do nothing;
insert into inspiration_product (inspiration_id, position, product_id)
values ('a47c3de2-6069-591b-b33a-d76704ea3a7e', 3, '4b2056a6-6c2f-538a-8751-b6b5fe7c7c00') on conflict do nothing;
insert into inspiration_product (inspiration_id, position, product_id)
values ('a47c3de2-6069-591b-b33a-d76704ea3a7e', 4, 'f993a844-20ca-567e-9027-672cd511a682') on conflict do nothing;
insert into inspiration_product (inspiration_id, position, product_id)
values ('a47c3de2-6069-591b-b33a-d76704ea3a7e', 5, '6e3ab531-c744-5ffd-aca9-2d779fb07b74') on conflict do nothing;
insert into inspiration_product (inspiration_id, position, product_id)
values ('a47c3de2-6069-591b-b33a-d76704ea3a7e', 6, '28977127-0877-5784-b370-91086d77ff7a') on conflict do nothing;
insert into inspiration (id, title, excerpt, body, status, image_content, image_type, image_updated_at, created_by, created_at, updated_at, published_at)
values ('ab4b9256-5d55-571a-a40f-652666532586', 'Le lin, toute l''année', 'On le range en septembre, à tort : porté en superposition, il passe l''hiver.', 'Le lin régule la chaleur et se froisse joliment. En hiver, portez la chemise ouverte sur un col roulé fin, ou sous une maille épaisse. La règle : une seule pièce en lin par tenue, et des tons sourds.', 'PUBLISHED', decode('PHN2ZyB4bWxucz0iaHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmciIHZpZXdCb3g9IjAgMCA4MDAgMTAwMCIgd2lkdGg9IjgwMCIgaGVpZ2h0PSIxMDAwIj4KPHJlY3Qgd2lkdGg9IjgwMCIgaGVpZ2h0PSIxMDAwIiBmaWxsPSIjRjVGMUU4Ii8+CjxjaXJjbGUgY3g9IjYyMCIgY3k9IjIyMCIgcj0iMTcwIiBmaWxsPSIjQzhCQjlGIiBvcGFjaXR5PSIuMzUiLz4KPHJlY3QgeD0iMCIgeT0iODIwIiB3aWR0aD0iODAwIiBoZWlnaHQ9IjE4MCIgZmlsbD0iI0M4QkI5RiIgb3BhY2l0eT0iLjE4Ii8+CjxnIHRyYW5zZm9ybT0idHJhbnNsYXRlKDgwIDEyMCkgc2NhbGUoMi40KSI+PGcgc3Ryb2tlLWxpbmVqb2luPSJyb3VuZCI+PHBhdGggZD0iTTYyIDI4IEw4NiAyMCBMMTAwIDM0IEwxMTQgMjAgTDEzOCAyOCBMMTY2IDYwIEwxNzYgMTUyIEwxNTggMTU2IEwxNDYgODAgTDE0MiAxODAgTDU4IDE4MCBMNTQgODAgTDQyIDE1NiBMMjQgMTUyIEwzNCA2MCBaIiBmaWxsPSIjRENEM0MxIiBzdHJva2U9IiM5ZTk4OGIiIHN0cm9rZS13aWR0aD0iMiIvPgogICAgPHBhdGggZD0iTTg2IDIwIEwxMDAgNDIgTDExNCAyMCIgZmlsbD0ibm9uZSIgc3Ryb2tlPSIjYWNhNTk3IiBzdHJva2Utd2lkdGg9IjMiLz4KICAgIDxsaW5lIHgxPSIxMDAiIHkxPSI0MiIgeDI9IjEwMCIgeTI9IjE3OCIgc3Ryb2tlPSIjYWNhNTk3IiBzdHJva2Utd2lkdGg9IjIiLz4KICAgIDxjaXJjbGUgY3g9IjEwNCIgY3k9IjYwIiByPSIyLjUiIGZpbGw9IiNhY2E1OTciLz48Y2lyY2xlIGN4PSIxMDQiIGN5PSI4NSIgcj0iMi41IiBmaWxsPSIjYWNhNTk3Ii8+PGNpcmNsZSBjeD0iMTA0IiBjeT0iMTEwIiByPSIyLjUiIGZpbGw9IiNhY2E1OTciLz48Y2lyY2xlIGN4PSIxMDQiIGN5PSIxMzUiIHI9IjIuNSIgZmlsbD0iI2FjYTU5NyIvPjxjaXJjbGUgY3g9IjEwNCIgY3k9IjE2MCIgcj0iMi41IiBmaWxsPSIjYWNhNTk3Ii8+PC9nPjwvZz4KPGcgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoNDMwIDQyMCkgc2NhbGUoMS42KSI+PGcgc3Ryb2tlLWxpbmVqb2luPSJyb3VuZCI+PHBhdGggZD0iTTY0IDE2IEwxMzYgMTYgTDE0NiAxOTAgTDExMiAxOTAgTDEwMCA2NiBMODggMTkwIEw1NCAxOTAgWiIgZmlsbD0iI0I4QTU4QyIgc3Ryb2tlPSIjNzg2YjViIiBzdHJva2Utd2lkdGg9IjIiLz4KICAgIDxyZWN0IHg9IjY0IiB5PSIxNiIgd2lkdGg9IjcyIiBoZWlnaHQ9IjkiIGZpbGw9IiM5MDgxNmQiIG9wYWNpdHk9Ii41NSIvPgogICAgPGxpbmUgeDE9IjgwIiB5MT0iMzAiIHgyPSI3MiIgeTI9IjE4NiIgc3Ryb2tlPSIjOTA4MTZkIiBzdHJva2Utd2lkdGg9IjEuNSIgb3BhY2l0eT0iLjYiLz48bGluZSB4MT0iMTIwIiB5MT0iMzAiIHgyPSIxMjgiIHkyPSIxODYiIHN0cm9rZT0iIzkwODE2ZCIgc3Ryb2tlLXdpZHRoPSIxLjUiIG9wYWNpdHk9Ii42Ii8+PC9nPjwvZz4KPGcgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoMTIwIDc2MCkgc2NhbGUoMS4yKSI+PGcgc3Ryb2tlLWxpbmVqb2luPSJyb3VuZCI+PHBhdGggZD0iTTMyIDExOCBRMzggOTggODIgMTAwIEwxNTAgMTA4IFExNzQgMTE0IDE3MiAxMzIgTDE3MiAxMzggTDMwIDEzOCBaIiBmaWxsPSIjNkI0QTMzIiBzdHJva2U9IiM0NjMwMjEiIHN0cm9rZS13aWR0aD0iMiIvPgogICAgPHJlY3QgeD0iMjgiIHk9IjEzNiIgd2lkdGg9IjE0OCIgaGVpZ2h0PSIxMiIgcng9IjQiIGZpbGw9IiM0NjMwMjEiLz4KICAgIDxwYXRoIGQ9Ik0xMDAgMTA0IFExMjAgMTE0IDE0NiAxMTAiIGZpbGw9Im5vbmUiIHN0cm9rZT0iIzliNmI0YSIgc3Ryb2tlLXdpZHRoPSIzIi8+PC9nPjwvZz4KPC9zdmc+', 'base64'), 'image/svg+xml', now() - interval '30 days 0 minutes', 'c508ca2e-749c-5f7a-9d49-341fa6907081', now() - interval '30 days 0 minutes', now() - interval '14 days 0 minutes', now() - interval '14 days 0 minutes')
on conflict do nothing;
insert into inspiration_product (inspiration_id, position, product_id)
values ('ab4b9256-5d55-571a-a40f-652666532586', 1, 'd894cd34-d147-536d-8153-d13798c07547') on conflict do nothing;
insert into inspiration_product (inspiration_id, position, product_id)
values ('ab4b9256-5d55-571a-a40f-652666532586', 2, 'e8382bc6-eef4-53ae-8675-344330577b1f') on conflict do nothing;
insert into inspiration_product (inspiration_id, position, product_id)
values ('ab4b9256-5d55-571a-a40f-652666532586', 3, 'a21f70c3-f6a6-5f1b-8b54-a8c51cad41ef') on conflict do nothing;
insert into inspiration_product (inspiration_id, position, product_id)
values ('ab4b9256-5d55-571a-a40f-652666532586', 4, '86675527-1a41-55dc-834e-17e710bec9ef') on conflict do nothing;
insert into inspiration (id, title, excerpt, body, status, image_content, image_type, image_updated_at, created_by, created_at, updated_at, published_at)
values ('25ea96cd-cd1d-5b90-9710-ad8821ecbe32', 'Trois façons de porter le blazer', 'Au bureau, avec un jean, ou sur une robe : la pièce la plus polyvalente du vestiaire.', 'Avec un pantalon assorti, c''est un costume sans rigidité. Avec un jean brut et des baskets blanches, c''est la tenue de télétravail qui tient en visio. Sur une robe en maille, il structure la silhouette pour le soir.', 'PUBLISHED', decode('PHN2ZyB4bWxucz0iaHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmciIHZpZXdCb3g9IjAgMCA4MDAgMTAwMCIgd2lkdGg9IjgwMCIgaGVpZ2h0PSIxMDAwIj4KPHJlY3Qgd2lkdGg9IjgwMCIgaGVpZ2h0PSIxMDAwIiBmaWxsPSIjRThFQ0YxIi8+CjxjaXJjbGUgY3g9IjYyMCIgY3k9IjIyMCIgcj0iMTcwIiBmaWxsPSIjOEZBM0JDIiBvcGFjaXR5PSIuMzUiLz4KPHJlY3QgeD0iMCIgeT0iODIwIiB3aWR0aD0iODAwIiBoZWlnaHQ9IjE4MCIgZmlsbD0iIzhGQTNCQyIgb3BhY2l0eT0iLjE4Ii8+CjxnIHRyYW5zZm9ybT0idHJhbnNsYXRlKDgwIDEyMCkgc2NhbGUoMi40KSI+PGcgc3Ryb2tlLWxpbmVqb2luPSJyb3VuZCI+PHBhdGggZD0iTTYwIDI2IEw4NiAxOCBMMTAwIDk2IEwxMTQgMTggTDE0MCAyNiBMMTY4IDYyIEwxNzYgMTU2IEwxNTYgMTYwIEwxNDYgODYgTDE0NiAxODIgTDU0IDE4MiBMNTQgODYgTDQ0IDE2MCBMMjQgMTU2IEwzMiA2MiBaIiBmaWxsPSIjMkUzQTRGIiBzdHJva2U9IiMxZTI2MzMiIHN0cm9rZS13aWR0aD0iMiIvPgogICAgPHBhdGggZD0iTTg2IDE4IEw3NiA1NCBMOTIgNjAgTDEwMCA5NiBMMTA4IDYwIEwxMjQgNTQgTDExNCAxOCIgZmlsbD0ibm9uZSIgc3Ryb2tlPSIjNDM1NDczIiBzdHJva2Utd2lkdGg9IjMiLz4KICAgIDxjaXJjbGUgY3g9IjEwNCIgY3k9IjExOCIgcj0iMyIgZmlsbD0iIzQzNTQ3MyIvPjxjaXJjbGUgY3g9IjEwNCIgY3k9IjE0MCIgcj0iMyIgZmlsbD0iIzQzNTQ3MyIvPjwvZz48L2c+CjxnIHRyYW5zZm9ybT0idHJhbnNsYXRlKDQzMCA0MjApIHNjYWxlKDEuNikiPjxnIHN0cm9rZS1saW5lam9pbj0icm91bmQiPjxwYXRoIGQ9Ik02NCAxNiBMMTM2IDE2IEwxNDQgMTkwIEwxMTIgMTkwIEwxMDAgNjYgTDg4IDE5MCBMNTYgMTkwIFoiIGZpbGw9IiM3RkExQzMiIHN0cm9rZT0iIzUzNjk3ZiIgc3Ryb2tlLXdpZHRoPSIyIi8+CiAgICA8cmVjdCB4PSI2NCIgeT0iMTYiIHdpZHRoPSI3MiIgaGVpZ2h0PSI5IiBmaWxsPSIjNjM3ZTk4IiBvcGFjaXR5PSIuNSIvPgogICAgPHBhdGggZD0iTTY2IDI4IFE3OCA0NCA5MiAyOCBNMTA4IDI4IFExMjIgNDQgMTM0IDI4IiBmaWxsPSJub25lIiBzdHJva2U9IiNEOUE0NDEiIHN0cm9rZS13aWR0aD0iMiIvPgogICAgPGxpbmUgeDE9IjEwMCIgeTE9IjI1IiB4Mj0iMTAwIiB5Mj0iNjAiIHN0cm9rZT0iI0Q5QTQ0MSIgc3Ryb2tlLXdpZHRoPSIxLjUiLz48L2c+PC9nPgo8ZyB0cmFuc2Zvcm09InRyYW5zbGF0ZSgxMjAgNzYwKSBzY2FsZSgxLjIpIj48ZyBzdHJva2UtbGluZWpvaW49InJvdW5kIj48cGF0aCBkPSJNMzAgMTA4IEw3MCA5OCBROTIgNzggMTEyIDk2IEwxNjAgMTEyIFExNzggMTE4IDE3NiAxMzQgTDE3NiAxMzggTDI4IDEzOCBRMjIgMTI0IDMwIDEwOCBaIiBmaWxsPSIjRjRGNEYyIiBzdHJva2U9IiNiMGIwYWUiIHN0cm9rZS13aWR0aD0iMiIvPgogICAgPHJlY3QgeD0iMjYiIHk9IjEzNiIgd2lkdGg9IjE1MiIgaGVpZ2h0PSIxMiIgcng9IjUiIGZpbGw9IiNCREJEQkQiLz4KICAgIDxwYXRoIGQ9Ik03OCAxMDAgTDk0IDEyMCBNODggOTYgTDEwNCAxMTYgTTk4IDk0IEwxMTIgMTEyIiBzdHJva2U9IiNiZWJlYmQiIHN0cm9rZS13aWR0aD0iMi41Ii8+PC9nPjwvZz4KPC9zdmc+', 'base64'), 'image/svg+xml', now() - interval '30 days 0 minutes', 'c508ca2e-749c-5f7a-9d49-341fa6907081', now() - interval '30 days 0 minutes', now() - interval '21 days 0 minutes', now() - interval '21 days 0 minutes')
on conflict do nothing;
insert into inspiration_product (inspiration_id, position, product_id)
values ('25ea96cd-cd1d-5b90-9710-ad8821ecbe32', 1, '17b886be-3723-521f-b5fc-75c1bee014c7') on conflict do nothing;
insert into inspiration_product (inspiration_id, position, product_id)
values ('25ea96cd-cd1d-5b90-9710-ad8821ecbe32', 2, 'b2af5de1-fc8f-55c1-bb17-eb2d8bd364f6') on conflict do nothing;
insert into inspiration_product (inspiration_id, position, product_id)
values ('25ea96cd-cd1d-5b90-9710-ad8821ecbe32', 3, 'ba77d688-4988-504e-bbee-dcc7fa8f0a18') on conflict do nothing;
insert into inspiration_product (inspiration_id, position, product_id)
values ('25ea96cd-cd1d-5b90-9710-ad8821ecbe32', 4, 'cc3ef42f-22b9-55ad-8ecb-6d8bd4fac979') on conflict do nothing;
insert into inspiration (id, title, excerpt, body, status, image_content, image_type, image_updated_at, created_by, created_at, updated_at, published_at)
values ('bed1d0ac-ace9-51e4-b22b-c36382a8eb85', 'La maille sans effet volume', 'Côtes fines, cardigans courts et longueurs maîtrisées.', 'Une maille épaisse ajoute du volume ; pour l''éviter, jouez sur la finesse des côtes et sur la longueur. Un pull qui s''arrête aux hanches, rentré à l''avant dans une jupe longue, allonge la silhouette.', 'PUBLISHED', decode('PHN2ZyB4bWxucz0iaHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmciIHZpZXdCb3g9IjAgMCA4MDAgMTAwMCIgd2lkdGg9IjgwMCIgaGVpZ2h0PSIxMDAwIj4KPHJlY3Qgd2lkdGg9IjgwMCIgaGVpZ2h0PSIxMDAwIiBmaWxsPSIjRjFFQkVBIi8+CjxjaXJjbGUgY3g9IjYyMCIgY3k9IjIyMCIgcj0iMTcwIiBmaWxsPSIjQjY3QzdGIiBvcGFjaXR5PSIuMzUiLz4KPHJlY3QgeD0iMCIgeT0iODIwIiB3aWR0aD0iODAwIiBoZWlnaHQ9IjE4MCIgZmlsbD0iI0I2N0M3RiIgb3BhY2l0eT0iLjE4Ii8+CjxnIHRyYW5zZm9ybT0idHJhbnNsYXRlKDgwIDEyMCkgc2NhbGUoMi40KSI+PGcgc3Ryb2tlLWxpbmVqb2luPSJyb3VuZCI+PHBhdGggZD0iTTYyIDMwIEw4NCAyMiBRMTAwIDMyIDExNiAyMiBMMTM4IDMwIEwxNjYgNjQgTDE3NCAxNTAgTDE1NiAxNTQgTDE0NiA4NCBMMTQ0IDE3NiBMNTYgMTc2IEw1NCA4NCBMNDQgMTU0IEwyNiAxNTAgTDM0IDY0IFoiIGZpbGw9IiM2QTJFMzUiIHN0cm9rZT0iIzQ1MWUyMiIgc3Ryb2tlLXdpZHRoPSIyIi8+CiAgICA8cGF0aCBkPSJNODQgMjIgUTEwMCAzMiAxMTYgMjIiIGZpbGw9Im5vbmUiIHN0cm9rZT0iIzlhNDM0ZCIgc3Ryb2tlLXdpZHRoPSI2Ii8+CiAgICA8cmVjdCB4PSI1NiIgeT0iMTY2IiB3aWR0aD0iODgiIGhlaWdodD0iMTAiIGZpbGw9IiM5YTQzNGQiIG9wYWNpdHk9Ii41Ii8+CiAgICA8cGF0aCBkPSJNMjYgMTUwIEw0NCAxNTQgTDQ1IDE0NCBMMjggMTQwIFogTTE3NCAxNTAgTDE1NiAxNTQgTDE1NSAxNDQgTDE3MiAxNDAgWiIgZmlsbD0iIzlhNDM0ZCIgb3BhY2l0eT0iLjUiLz48L2c+PC9nPgo8ZyB0cmFuc2Zvcm09InRyYW5zbGF0ZSg0MzAgNDIwKSBzY2FsZSgxLjYpIj48ZyBzdHJva2UtbGluZWpvaW49InJvdW5kIj48cGF0aCBkPSJNNzIgMzYgTDEyOCAzNiBMMTU4IDE4NiBMNDIgMTg2IFoiIGZpbGw9IiMyRTJFM0EiIHN0cm9rZT0iIzFlMWUyNiIgc3Ryb2tlLXdpZHRoPSIyIi8+CiAgICA8cmVjdCB4PSI3MiIgeT0iMzYiIHdpZHRoPSI1NiIgaGVpZ2h0PSI5IiBmaWxsPSIjNDM0MzU0IiBvcGFjaXR5PSIuNSIvPgogICAgPGxpbmUgeDE9IjgwIiB5MT0iNDYiIHgyPSI1MiIgeTI9IjE4NCIgc3Ryb2tlPSIjNDM0MzU0IiBzdHJva2Utd2lkdGg9IjEuMiIgb3BhY2l0eT0iLjU1Ii8+PGxpbmUgeDE9IjkyIiB5MT0iNDYiIHgyPSI4MC44IiB5Mj0iMTg0IiBzdHJva2U9IiM0MzQzNTQiIHN0cm9rZS13aWR0aD0iMS4yIiBvcGFjaXR5PSIuNTUiLz48bGluZSB4MT0iMTA4IiB5MT0iNDYiIHgyPSIxMTkuMiIgeTI9IjE4NCIgc3Ryb2tlPSIjNDM0MzU0IiBzdHJva2Utd2lkdGg9IjEuMiIgb3BhY2l0eT0iLjU1Ii8+PGxpbmUgeDE9IjEyMCIgeTE9IjQ2IiB4Mj0iMTQ4IiB5Mj0iMTg0IiBzdHJva2U9IiM0MzQzNTQiIHN0cm9rZS13aWR0aD0iMS4yIiBvcGFjaXR5PSIuNTUiLz48L2c+PC9nPgo8ZyB0cmFuc2Zvcm09InRyYW5zbGF0ZSgxMjAgNzYwKSBzY2FsZSgxLjIpIj48ZyBzdHJva2UtbGluZWpvaW49InJvdW5kIj48cGF0aCBkPSJNNzAgMzQgTDEyMCAzNCBMMTIyIDExMCBMMTY2IDEyMiBRMTc4IDEyOCAxNzYgMTQyIEwxNzYgMTQ4IEw2NiAxNDggWiIgZmlsbD0iIzFFMUUxRSIgc3Ryb2tlPSIjMTQxNDE0IiBzdHJva2Utd2lkdGg9IjIiLz4KICAgIDxyZWN0IHg9IjY0IiB5PSIxNDYiIHdpZHRoPSIxMTQiIGhlaWdodD0iMTIiIHJ4PSIzIiBmaWxsPSIjMTIxMjEyIi8+CiAgICA8cGF0aCBkPSJNMTE4IDU2IFExMTAgODAgMTIwIDEwMCIgZmlsbD0ibm9uZSIgc3Ryb2tlPSIjMmMyYzJjIiBzdHJva2Utd2lkdGg9IjMiLz48L2c+PC9nPgo8L3N2Zz4=', 'base64'), 'image/svg+xml', now() - interval '30 days 0 minutes', 'c508ca2e-749c-5f7a-9d49-341fa6907081', now() - interval '30 days 0 minutes', now() - interval '28 days 0 minutes', now() - interval '28 days 0 minutes')
on conflict do nothing;
insert into inspiration_product (inspiration_id, position, product_id)
values ('bed1d0ac-ace9-51e4-b22b-c36382a8eb85', 1, '7df789ee-2e56-5e20-a48d-9923a710a0b0') on conflict do nothing;
insert into inspiration_product (inspiration_id, position, product_id)
values ('bed1d0ac-ace9-51e4-b22b-c36382a8eb85', 2, 'a91f4938-126b-5d7b-ae5d-e62ec953277d') on conflict do nothing;
insert into inspiration_product (inspiration_id, position, product_id)
values ('bed1d0ac-ace9-51e4-b22b-c36382a8eb85', 3, 'd2c7abe7-b3dd-54a0-acfb-edf4ecdb12dc') on conflict do nothing;
insert into inspiration_product (inspiration_id, position, product_id)
values ('bed1d0ac-ace9-51e4-b22b-c36382a8eb85', 4, 'b7efbd66-b0e5-53b3-aa9d-b7d3311011ff') on conflict do nothing;
insert into inspiration (id, title, excerpt, body, status, image_content, image_type, image_updated_at, created_by, created_at, updated_at, published_at)
values ('6e03b57a-d7be-509d-9f00-7abbb6e8116b', 'Les tons sourds de décembre', 'Bordeaux, kaki et sable : trois couleurs pour réchauffer un vestiaire neutre.', 'Les tons sourds se combinent sans effort entre eux. Choisissez une couleur dominante par tenue, puis répétez-la une seule fois dans un accessoire.', 'DRAFT', decode('PHN2ZyB4bWxucz0iaHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmciIHZpZXdCb3g9IjAgMCA2MDAgODAwIiB3aWR0aD0iNjAwIiBoZWlnaHQ9IjgwMCI+CjxyZWN0IHdpZHRoPSI2MDAiIGhlaWdodD0iODAwIiBmaWxsPSIjRjJFQ0VDIi8+CjxnIHRyYW5zZm9ybT0idHJhbnNsYXRlKDIxMCAzODApIHNjYWxlKDAuOSkiPjxnIHN0cm9rZS1saW5lam9pbj0icm91bmQiPjxwYXRoIGQ9Ik02NCAxNiBMMTM2IDE2IEwxNDQgMTkwIEwxMTIgMTkwIEwxMDAgNjYgTDg4IDE5MCBMNTYgMTkwIFoiIGZpbGw9IiMyRjQ3NjYiIHN0cm9rZT0iIzFmMmU0MiIgc3Ryb2tlLXdpZHRoPSIyIi8+CiAgICA8cmVjdCB4PSI2NCIgeT0iMTYiIHdpZHRoPSI3MiIgaGVpZ2h0PSI5IiBmaWxsPSIjNDQ2Nzk0IiBvcGFjaXR5PSIuNSIvPgogICAgPHBhdGggZD0iTTY2IDI4IFE3OCA0NCA5MiAyOCBNMTA4IDI4IFExMjIgNDQgMTM0IDI4IiBmaWxsPSJub25lIiBzdHJva2U9IiNEOUE0NDEiIHN0cm9rZS13aWR0aD0iMiIvPgogICAgPGxpbmUgeDE9IjEwMCIgeTE9IjI1IiB4Mj0iMTAwIiB5Mj0iNjAiIHN0cm9rZT0iI0Q5QTQ0MSIgc3Ryb2tlLXdpZHRoPSIxLjUiLz48L2c+PC9nPgo8ZyB0cmFuc2Zvcm09InRyYW5zbGF0ZSgxNTAgOTApIHNjYWxlKDEuNSkiPjxnIHN0cm9rZS1saW5lam9pbj0icm91bmQiPjxwYXRoIGQ9Ik02MiAzMCBMODQgMjIgUTEwMCAzMiAxMTYgMjIgTDEzOCAzMCBMMTY2IDY0IEwxNzQgMTUwIEwxNTYgMTU0IEwxNDYgODQgTDE0NCAxNzYgTDU2IDE3NiBMNTQgODQgTDQ0IDE1NCBMMjYgMTUwIEwzNCA2NCBaIiBmaWxsPSIjNkEyRTM1IiBzdHJva2U9IiM0NTFlMjIiIHN0cm9rZS13aWR0aD0iMiIvPgogICAgPHBhdGggZD0iTTg0IDIyIFExMDAgMzIgMTE2IDIyIiBmaWxsPSJub25lIiBzdHJva2U9IiM5YTQzNGQiIHN0cm9rZS13aWR0aD0iNiIvPgogICAgPHJlY3QgeD0iNTYiIHk9IjE2NiIgd2lkdGg9Ijg4IiBoZWlnaHQ9IjEwIiBmaWxsPSIjOWE0MzRkIiBvcGFjaXR5PSIuNSIvPgogICAgPHBhdGggZD0iTTI2IDE1MCBMNDQgMTU0IEw0NSAxNDQgTDI4IDE0MCBaIE0xNzQgMTUwIEwxNTYgMTU0IEwxNTUgMTQ0IEwxNzIgMTQwIFoiIGZpbGw9IiM5YTQzNGQiIG9wYWNpdHk9Ii41Ii8+PC9nPjwvZz4KPGcgdHJhbnNmb3JtPSJ0cmFuc2xhdGUoMzMwIDYxMCkgc2NhbGUoMC44NSkiPjxnIHN0cm9rZS1saW5lam9pbj0icm91bmQiPjxwYXRoIGQ9Ik0zMiAxMTggUTM4IDk4IDgyIDEwMCBMMTUwIDEwOCBRMTc0IDExNCAxNzIgMTMyIEwxNzIgMTM4IEwzMCAxMzggWiIgZmlsbD0iIzFFMUUxRSIgc3Ryb2tlPSIjMTQxNDE0IiBzdHJva2Utd2lkdGg9IjIiLz4KICAgIDxyZWN0IHg9IjI4IiB5PSIxMzYiIHdpZHRoPSIxNDgiIGhlaWdodD0iMTIiIHJ4PSI0IiBmaWxsPSIjMTQxNDE0Ii8+CiAgICA8cGF0aCBkPSJNMTAwIDEwNCBRMTIwIDExNCAxNDYgMTEwIiBmaWxsPSJub25lIiBzdHJva2U9IiMyYzJjMmMiIHN0cm9rZS13aWR0aD0iMyIvPjwvZz48L2c+Cjwvc3ZnPg==', 'base64'), 'image/svg+xml', now() - interval '30 days 0 minutes', 'c508ca2e-749c-5f7a-9d49-341fa6907081', now() - interval '30 days 0 minutes', now() - interval '4 days 0 minutes', null)
on conflict do nothing;
insert into inspiration_product (inspiration_id, position, product_id)
values ('6e03b57a-d7be-509d-9f00-7abbb6e8116b', 1, '7df789ee-2e56-5e20-a48d-9923a710a0b0') on conflict do nothing;
insert into inspiration_product (inspiration_id, position, product_id)
values ('6e03b57a-d7be-509d-9f00-7abbb6e8116b', 2, 'bebc8338-a031-508f-a7ca-04ec309e75f0') on conflict do nothing;
insert into inspiration_product (inspiration_id, position, product_id)
values ('6e03b57a-d7be-509d-9f00-7abbb6e8116b', 3, 'b7efbd66-b0e5-53b3-aa9d-b7d3311011ff') on conflict do nothing;

-- Demandes sur occasion (module occasions, ADR 0022), reprises du back office ; sans photos (ses visuels sont des SVG)
insert into occasion_request (id, subscriber_id, type, occasion_date, budget, description, created_at, answer_message, answered_by, curator_name, answered_at)
values ('fb597419-e6ac-5b73-bc14-a89e257e5517', '39fda081-2679-548a-b494-0c4be4d9bc74', 'WEDDING', current_date + 24, 25000, 'Mariage d''un ami proche, cérémonie laïque en extérieur puis dîner. Dress code « chic décontracté ». Je ne veux rien de trop serré, il y aura de la danse.', now() - interval '5 days 0 minutes', 'Bonjour Inès,

Pour un mariage en extérieur, j''ai cherché un équilibre entre élégance et chaleur. Je vous propose une base qui laisse bouger pour la danse, et une pièce plus chaude pour la cérémonie en extérieur.

Le total reste sous votre budget de 250 €, livraison comprise si vous regroupez chez Zara en retrait magasin. Si vous préférez une option plus colorée, dites-le-moi en réponse et j''ajuste.

Léa', 'c508ca2e-749c-5f7a-9d49-341fa6907081', 'Léa', now() - interval '2 days 0 minutes')
on conflict do nothing;
insert into occasion_option (occasion_id, position, title) values ('fb597419-e6ac-5b73-bc14-a89e257e5517', 1, '') on conflict do nothing;
insert into occasion_option_product (occasion_id, option_position, position, product_id)
values ('fb597419-e6ac-5b73-bc14-a89e257e5517', 1, 1, '43457b30-beb0-5d06-8800-1c52f62343f7') on conflict do nothing;
insert into occasion_option_product (occasion_id, option_position, position, product_id)
values ('fb597419-e6ac-5b73-bc14-a89e257e5517', 1, 2, '4b2056a6-6c2f-538a-8751-b6b5fe7c7c00') on conflict do nothing;
insert into occasion_option_product (occasion_id, option_position, position, product_id)
values ('fb597419-e6ac-5b73-bc14-a89e257e5517', 1, 3, 'b9257326-e2bc-5ee5-b50c-f06a4cc37d2a') on conflict do nothing;
insert into occasion_option_product (occasion_id, option_position, position, product_id)
values ('fb597419-e6ac-5b73-bc14-a89e257e5517', 1, 4, '053054c4-958d-58b1-a677-bd7a24853869') on conflict do nothing;
insert into occasion_request (id, subscriber_id, type, occasion_date, budget, description, created_at, answer_message, answered_by, curator_name, answered_at)
values ('c2acc69b-04ce-5ca0-b09b-b0896adc872f', '39fda081-2679-548a-b494-0c4be4d9bc74', 'JOB_INTERVIEW', current_date + 12, 15000, 'Entretien dans une agence de communication. Je veux paraître sérieuse sans avoir l''air déguisée. J''ai déjà un pantalon noir que j''aime beaucoup.', now() - interval '0 days 0 minutes', null, null, null, null)
on conflict do nothing;
insert into occasion_request (id, subscriber_id, type, occasion_date, budget, description, created_at, answer_message, answered_by, curator_name, answered_at)
values ('cfe30495-4ad3-53db-b486-ed056a9fa650', 'a6133fff-c4e8-5e2a-891f-d49b00016357', 'TRIP', current_date + 6, 20000, 'Week-end de trois jours à Lisbonne. Je voyage avec un bagage cabine : je cherche des pièces qui se combinent entre elles, et une tenue un peu habillée pour un dîner.', now() - interval '1 days 0 minutes', null, null, null, null)
on conflict do nothing;
insert into occasion_request (id, subscriber_id, type, occasion_date, budget, description, created_at, answer_message, answered_by, curator_name, answered_at)
values ('73a19ee3-f258-56ab-b1f3-1e9eba737a04', '5c687f5e-0fd2-5db0-987e-2e1f77d71e68', 'CEREMONY', current_date + 20, 18000, 'Baptême de ma nièce, à l''église puis au restaurant. Je ne porte jamais de robe : plutôt un ensemble pantalon, élégant mais confortable pour rester assise longtemps.', now() - interval '2 days 0 minutes', null, null, null, null)
on conflict do nothing;

-- Commandes (module commerce, ADR 0024), reprises du back office ; dates relatives au premier chargement
insert into customer_order (id, number, subscriber_id, created_at, items_subtotal, shipping_total, service_fee, total, full_name, line1, line2, postal_code, city)
values ('f93f9f73-3e70-52e3-ae98-87a65232e32c', 'SK-' || to_char(now() - interval '51 hours', 'YYMMDD') || '-' || lpad(nextval('customer_order_number')::text, 5, '0'), 'a1051759-1677-5116-951c-b571d2aefd7d', now() - interval '51 hours', 10193, 0, 499, 10692, 'Théo', '8 rue des Tanneurs', null, '69002', 'Lyon')
on conflict do nothing;
insert into retailer_order (order_id, retailer, subtotal, shipping_mode, pickup_point_id, pickup_point_name, pickup_point_address, shipping_cost, status, retailer_order_number, placed_at, placed_by, placed_by_name, shipped_at, delivered_at)
values ('f93f9f73-3e70-52e3-ae98-87a65232e32c', 'ASOS', 6598, 'HOME_STANDARD', null, null, null, 0, 'TO_PLACE', null, null, null, null, null, null)
on conflict do nothing;
insert into order_line (id, order_id, retailer, position, product_id, brand, name, image_url, price, size)
select '44400a70-849c-56d7-9179-0572ee2b9b17', 'f93f9f73-3e70-52e3-ae98-87a65232e32c', 'ASOS', 1, p.id, p.brand, p.name, p.image_url, p.price_cents, '42' from product p where p.id = 'ba77d688-4988-504e-bbee-dcc7fa8f0a18'
on conflict do nothing;
insert into order_line (id, order_id, retailer, position, product_id, brand, name, image_url, price, size)
select 'ce6e9c14-e801-54dd-9ae7-52a7601f14a3', 'f93f9f73-3e70-52e3-ae98-87a65232e32c', 'ASOS', 2, p.id, p.brand, p.name, p.image_url, p.price_cents, 'M' from product p where p.id = '75b2b74f-7e4c-5626-9cb3-91ae67023636'
on conflict do nothing;
insert into retailer_order (order_id, retailer, subtotal, shipping_mode, pickup_point_id, pickup_point_name, pickup_point_address, shipping_cost, status, retailer_order_number, placed_at, placed_by, placed_by_name, shipped_at, delivered_at)
values ('f93f9f73-3e70-52e3-ae98-87a65232e32c', 'ZARA', 3595, 'STORE_PICKUP', '4404f590-1da3-3ad8-a702-aeb519359d08', 'Zara — Paris Centre', '1 rue de la Démo, 75001 Paris', 0, 'PLACED', 'ZR-48211907', now() - interval '31 hours', '7289e930-e9af-51b8-81ee-69d371ae7694', 'Axel', null, null)
on conflict do nothing;
insert into order_line (id, order_id, retailer, position, product_id, brand, name, image_url, price, size)
select '662a2170-cf18-5508-982c-f1a13e1d0b88', 'f93f9f73-3e70-52e3-ae98-87a65232e32c', 'ZARA', 1, p.id, p.brand, p.name, p.image_url, p.price_cents, '42' from product p where p.id = 'fd4ab0d4-ff85-51be-98cd-2334ebf43e1d'
on conflict do nothing;
insert into customer_order (id, number, subscriber_id, created_at, items_subtotal, shipping_total, service_fee, total, full_name, line1, line2, postal_code, city)
values ('9ce69fdf-d7d1-55be-8eb6-8b9dddab03c5', 'SK-' || to_char(now() - interval '41 hours', 'YYMMDD') || '-' || lpad(nextval('customer_order_number')::text, 5, '0'), '39fda081-2679-548a-b494-0c4be4d9bc74', now() - interval '41 hours', 5980, 395, 0, 6375, 'Inès', '14 rue de la Roquette', null, '75011', 'Paris')
on conflict do nothing;
insert into retailer_order (order_id, retailer, subtotal, shipping_mode, pickup_point_id, pickup_point_name, pickup_point_address, shipping_cost, status, retailer_order_number, placed_at, placed_by, placed_by_name, shipped_at, delivered_at)
values ('9ce69fdf-d7d1-55be-8eb6-8b9dddab03c5', 'UNIQLO', 5980, 'RELAY_STANDARD', '5470a799-bb92-3400-82d6-6f59ea46624b', 'Relais — Tabac du Marché', '12 rue de la Démo, 75011 Paris', 395, 'TO_PLACE', null, null, null, null, null, null)
on conflict do nothing;
insert into order_line (id, order_id, retailer, position, product_id, brand, name, image_url, price, size)
select '928a0282-917d-587f-903d-adb19689d528', '9ce69fdf-d7d1-55be-8eb6-8b9dddab03c5', 'UNIQLO', 1, p.id, p.brand, p.name, p.image_url, p.price_cents, 'S' from product p where p.id = 'e086e081-d1d7-5c4a-a265-629aab2e591f'
on conflict do nothing;
insert into order_line (id, order_id, retailer, position, product_id, brand, name, image_url, price, size)
select '4b7f9c1f-8ba3-56c3-b32c-ca2fab86de71', '9ce69fdf-d7d1-55be-8eb6-8b9dddab03c5', 'UNIQLO', 2, p.id, p.brand, p.name, p.image_url, p.price_cents, 'TU' from product p where p.id = '8f5dbaa9-15e1-5dc3-816d-f880c28a0fdc'
on conflict do nothing;
insert into customer_order (id, number, subscriber_id, created_at, items_subtotal, shipping_total, service_fee, total, full_name, line1, line2, postal_code, city)
values ('481622d3-f4f0-587b-af4b-b437549fee2a', 'SK-' || to_char(now() - interval '72 hours', 'YYMMDD') || '-' || lpad(nextval('customer_order_number')::text, 5, '0'), '0cd786c8-13ba-5a0b-b412-ba55be5239ec', now() - interval '72 hours', 3999, 795, 0, 4794, 'Nora', '27 quai Saint-Vincent', null, '69001', 'Lyon')
on conflict do nothing;
insert into retailer_order (order_id, retailer, subtotal, shipping_mode, pickup_point_id, pickup_point_name, pickup_point_address, shipping_cost, status, retailer_order_number, placed_at, placed_by, placed_by_name, shipped_at, delivered_at)
values ('481622d3-f4f0-587b-af4b-b437549fee2a', 'ASOS', 3999, 'HOME_EXPRESS', null, null, null, 795, 'PLACED', 'ASOS-993120554', now() - interval '63 hours', '0b0d559c-795d-5f3c-ad8e-3200152678b0', 'Cédric', null, null)
on conflict do nothing;
insert into order_line (id, order_id, retailer, position, product_id, brand, name, image_url, price, size)
select 'da7a426e-5117-5408-8ce0-2f8cb8548925', '481622d3-f4f0-587b-af4b-b437549fee2a', 'ASOS', 1, p.id, p.brand, p.name, p.image_url, p.price_cents, 'S' from product p where p.id = 'b2af5de1-fc8f-55c1-bb17-eb2d8bd364f6'
on conflict do nothing;
insert into customer_order (id, number, subscriber_id, created_at, items_subtotal, shipping_total, service_fee, total, full_name, line1, line2, postal_code, city)
values ('003c5cdb-4750-5bee-bafe-fea089b68c71', 'SK-' || to_char(now() - interval '144 hours', 'YYMMDD') || '-' || lpad(nextval('customer_order_number')::text, 5, '0'), 'bada6588-8810-5f2a-9802-800049e64403', now() - interval '144 hours', 6980, 0, 0, 6980, 'Hugo', '5 rue Esquermoise', null, '59800', 'Lille')
on conflict do nothing;
insert into retailer_order (order_id, retailer, subtotal, shipping_mode, pickup_point_id, pickup_point_name, pickup_point_address, shipping_cost, status, retailer_order_number, placed_at, placed_by, placed_by_name, shipped_at, delivered_at)
values ('003c5cdb-4750-5bee-bafe-fea089b68c71', 'UNIQLO', 6980, 'HOME_STANDARD', null, null, null, 0, 'SHIPPED', 'UQ-20261121-7781', now() - interval '138 hours', '7289e930-e9af-51b8-81ee-69d371ae7694', 'Axel', now() - interval '94 hours', null)
on conflict do nothing;
insert into order_line (id, order_id, retailer, position, product_id, brand, name, image_url, price, size)
select '7b3c4c8b-4387-5e3e-b0a2-527863df8245', '003c5cdb-4750-5bee-bafe-fea089b68c71', 'UNIQLO', 1, p.id, p.brand, p.name, p.image_url, p.price_cents, 'M' from product p where p.id = '64ea4b52-0c73-5109-a01e-dc0627f915b2'
on conflict do nothing;
insert into order_line (id, order_id, retailer, position, product_id, brand, name, image_url, price, size)
select '59359ade-40aa-5d87-adb2-1f1312efc62f', '003c5cdb-4750-5bee-bafe-fea089b68c71', 'UNIQLO', 2, p.id, p.brand, p.name, p.image_url, p.price_cents, 'M' from product p where p.id = '1a352eb1-1209-5988-b046-460f698e3494'
on conflict do nothing;
insert into customer_order (id, number, subscriber_id, created_at, items_subtotal, shipping_total, service_fee, total, full_name, line1, line2, postal_code, city)
values ('e411fce6-0fa5-5e41-8518-89a28a8ffc85', 'SK-' || to_char(now() - interval '288 hours', 'YYMMDD') || '-' || lpad(nextval('customer_order_number')::text, 5, '0'), '39fda081-2679-548a-b494-0c4be4d9bc74', now() - interval '288 hours', 9585, 295, 0, 9880, 'Inès', '14 rue de la Roquette', null, '75011', 'Paris')
on conflict do nothing;
insert into retailer_order (order_id, retailer, subtotal, shipping_mode, pickup_point_id, pickup_point_name, pickup_point_address, shipping_cost, status, retailer_order_number, placed_at, placed_by, placed_by_name, shipped_at, delivered_at)
values ('e411fce6-0fa5-5e41-8518-89a28a8ffc85', 'ZARA', 2595, 'HOME_STANDARD', null, null, null, 295, 'DELIVERED', 'ZR-47750312', now() - interval '284 hours', '0b0d559c-795d-5f3c-ad8e-3200152678b0', 'Cédric', now() - interval '258 hours', now() - interval '208 hours')
on conflict do nothing;
insert into order_line (id, order_id, retailer, position, product_id, brand, name, image_url, price, size)
select 'b9f076dc-1761-57a8-9b71-eeff0c3639f6', 'e411fce6-0fa5-5e41-8518-89a28a8ffc85', 'ZARA', 1, p.id, p.brand, p.name, p.image_url, p.price_cents, 'M' from product p where p.id = 'a21f70c3-f6a6-5f1b-8b54-a8c51cad41ef'
on conflict do nothing;
insert into retailer_order (order_id, retailer, subtotal, shipping_mode, pickup_point_id, pickup_point_name, pickup_point_address, shipping_cost, status, retailer_order_number, placed_at, placed_by, placed_by_name, shipped_at, delivered_at)
values ('e411fce6-0fa5-5e41-8518-89a28a8ffc85', 'UNIQLO', 6990, 'STORE_PICKUP', '705ef545-cb07-3198-a59f-839682b9be2a', 'Uniqlo — Paris Rive Gauche', '20 boulevard Fictif, 75006 Paris', 0, 'DELIVERED', 'UQ-20261115-1204', now() - interval '284 hours', '0b0d559c-795d-5f3c-ad8e-3200152678b0', 'Cédric', now() - interval '262 hours', now() - interval '218 hours')
on conflict do nothing;
insert into order_line (id, order_id, retailer, position, product_id, brand, name, image_url, price, size)
select 'f793a86f-72a6-5d84-9f1c-9ad64298cc52', 'e411fce6-0fa5-5e41-8518-89a28a8ffc85', 'UNIQLO', 1, p.id, p.brand, p.name, p.image_url, p.price_cents, 'S' from product p where p.id = '3178d21f-0c6c-58c8-b775-854a9a455e25'
on conflict do nothing;
insert into customer_order (id, number, subscriber_id, created_at, items_subtotal, shipping_total, service_fee, total, full_name, line1, line2, postal_code, city)
values ('a99348bd-eb74-5074-9b1d-d42028069125', 'SK-' || to_char(now() - interval '360 hours', 'YYMMDD') || '-' || lpad(nextval('customer_order_number')::text, 5, '0'), '052b3465-cae2-55d8-8f35-1329e36a71ac', now() - interval '360 hours', 8798, 0, 499, 9297, 'Lina', '3 allée des Platanes', null, '31000', 'Toulouse')
on conflict do nothing;
insert into retailer_order (order_id, retailer, subtotal, shipping_mode, pickup_point_id, pickup_point_name, pickup_point_address, shipping_cost, status, retailer_order_number, placed_at, placed_by, placed_by_name, shipped_at, delivered_at)
values ('a99348bd-eb74-5074-9b1d-d42028069125', 'ASOS', 8798, 'RELAY_STANDARD', '1d982a30-2a06-317c-8bb2-1e5592b77b1a', 'Relais — Presse Saint-Maur', '48 avenue Fictive, 75011 Paris', 0, 'DELIVERED', 'ASOS-991877302', now() - interval '348 hours', '7289e930-e9af-51b8-81ee-69d371ae7694', 'Axel', now() - interval '320 hours', now() - interval '264 hours')
on conflict do nothing;
insert into order_line (id, order_id, retailer, position, product_id, brand, name, image_url, price, size)
select '741e053f-0c0b-5551-bf02-b5af5f8587ec', 'a99348bd-eb74-5074-9b1d-d42028069125', 'ASOS', 1, p.id, p.brand, p.name, p.image_url, p.price_cents, 'M' from product p where p.id = '86675527-1a41-55dc-834e-17e710bec9ef'
on conflict do nothing;
insert into order_line (id, order_id, retailer, position, product_id, brand, name, image_url, price, size)
select 'bbf3f082-16e2-589a-b734-3dc93f944dc3', 'a99348bd-eb74-5074-9b1d-d42028069125', 'ASOS', 2, p.id, p.brand, p.name, p.image_url, p.price_cents, 'M' from product p where p.id = '7d5ec8a0-05a9-520d-b7ad-f0d135a0484a'
on conflict do nothing;

-- Essais des abonnés de démonstration remis à zéro
delete from try_on where subscriber_id in ('39fda081-2679-548a-b494-0c4be4d9bc74', '0cd786c8-13ba-5a0b-b412-ba55be5239ec', 'a6133fff-c4e8-5e2a-891f-d49b00016357', 'eca4adf0-68b7-5ac7-8c80-c4a2d349ef69', 'bada6588-8810-5f2a-9802-800049e64403', '5c687f5e-0fd2-5db0-987e-2e1f77d71e68', '9c12052b-58b2-5f08-909a-39a929d23229', '9a5342ed-a3b2-51d1-bf33-e4a9006a87c0', '6049e276-84eb-5a49-99e7-98992a50b067', '08316949-63e4-58cb-81d2-ee944e10a313', '052b3465-cae2-55d8-8f35-1329e36a71ac', 'a1051759-1677-5116-951c-b571d2aefd7d', '99f311bf-287b-55ca-83f5-b3f60ad25937', '545d82cf-3d89-5d14-8d39-4dda99fe0f00', '02064f69-e7a9-597f-ab29-7a84c6813974', '215f18c8-26b5-5d83-8e6d-f0464dc612a3', '9e7bcf11-9683-5c6f-bd4f-5c6f017c41e6', '971f83ad-7a26-5686-bcf4-28aaa5c05549', '2aac39e8-4558-5f52-914a-8b010f889160', '52ad221e-dfe7-5137-9949-3f760c66a206', 'f8f0b341-dbd0-5523-987b-5822d4a6ecd0', '449adf34-d75c-5602-b41a-fe57302e7ebb', 'da948538-5987-5943-810d-1af5afbd242f', 'f4d13966-48a5-5dc5-8df3-ce8a1d45a5a5', 'aca6eae8-3883-59b3-8641-9ff59d934ef2', '1587d762-2557-5525-a9b0-62efffb04cc6', '2e699c39-830f-543f-b72d-1e7af46315b5', '69fb899e-7fee-550b-ab73-ac06e4cdb1ec', 'c007c9dc-eb28-52a4-9af0-e0532d5ce277', '788cea06-696f-51f3-b27e-97dabab2e5f4', '84986597-e712-510e-93b2-f2b69f1e12dc', 'e6f410e6-c32c-5c2c-ae9b-e757205513a8', '1a24e4d5-63b4-5a71-b548-02a812628828', '1f2a2b92-f24a-5c4a-8fc8-d4681de46ffc', '6ed7b302-84a8-5518-a4f5-9c9fc4dea2e7', '4f32aa19-d48d-5c39-9520-2d216f738825', '3a962bf4-c73b-5580-b327-4a82a264068f', 'b2ccfa01-29c9-5863-b405-cc7cfed66ef8', '32f8f265-447f-5b74-a90a-fdc2342aa6cf', 'f531ae03-3c45-5543-b0c3-3ce4cb2355dc', '613ca50e-54f2-5f5e-ba98-68133d4cb8c9', 'bc7936e2-13dc-5856-9bf3-a087e1663135', '802681e1-e4bb-5525-bf0b-47cb7cb9ea46', '21595a3b-3cc9-5b3f-b72f-b3f96609d78f', '9c7237e7-45df-57dd-a6cc-9898c3821952', 'cf8d6a4f-6c54-578f-8776-156e6b5fa8a6');
