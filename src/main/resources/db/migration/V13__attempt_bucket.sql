-- Compteurs de la limitation des tentatives (ADR 0028), partagés par toutes les instances de l'API.
-- Schéma imposé par Bucket4j (PostgreSQLSelectForUpdateBasedProxyManager) : état sérialisé du seau,
-- et date d'expiration en millisecondes depuis l'époque Unix, au-delà de laquelle la ligne est purgée.
-- L'identifiant est l'empreinte SHA-256 de la clé : ni e-mail ni adresse IP en clair dans la table.
create table attempt_bucket (
    id         text   primary key,
    state      bytea,
    expires_at bigint
);
create index attempt_bucket_expires_at on attempt_bucket (expires_at);
