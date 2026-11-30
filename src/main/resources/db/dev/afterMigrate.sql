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
