CREATE TABLE IF NOT EXISTS public.categories
(
    id SMALLINT,
    name VARCHAR(255),
    PRIMARY KEY (id)
);

CREATE TABLE IF NOT EXISTS public.products
(
    id BIGINT,
    name VARCHAR(255),
    price DECIMAL(10, 2),
    category_id SMALLINT,
    PRIMARY KEY (id),
    FOREIGN KEY (category_id)
        REFERENCES public.categories (id)
        ON UPDATE CASCADE
        ON DELETE CASCADE
)