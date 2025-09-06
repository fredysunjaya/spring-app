ALTER TABLE IF EXISTS public.users
    DROP COLUMN state;

ALTER TABLE IF EXISTS public.addresses
    ADD COLUMN state character varying(255) NOT NULL;