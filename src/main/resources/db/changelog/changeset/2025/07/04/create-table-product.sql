--liquibase formatted sql
--changeset Nadareyshvili Pavel:2025-07-04-create-table-product

create table if not exists products
(
    id uuid primary key default gen_random_uuid(),
    user_id uuid not null,
    name varchar(255) not null unique,
    description text,
    feature jsonb,
    created_at timestamp not null default now()
)