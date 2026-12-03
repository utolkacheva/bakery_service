CREATE TABLE products (
    id UUID PRIMARY KEY,
    name TEXT NOT NULL CHECK (TRIM(name) <> ''),
    category TEXT NOT NULL CHECK (TRIM(category) <> ''),
    price NUMERIC NOT NULL CHECK (price > 0)
);

CREATE TABLE ingredients (
    id UUID PRIMARY KEY,
    name TEXT NOT NULL CHECK (TRIM(name) <> ''),
    unit TEXT NOT NULL CHECK (TRIM(unit) <> ''),
    quantity NUMERIC NOT NULL CHECK (quantity >= 0)
);

CREATE TABLE recipes (
    id UUID PRIMARY KEY,
    product_id UUID NOT NULL UNIQUE,
    FOREIGN KEY (product_id) REFERENCES products (id)
);

CREATE TABLE recipe_ingredients (
    recipe_id UUID NOT NULL,
    ingredient_id UUID NOT NULL,
    amount NUMERIC NOT NULL CHECK (amount > 0),

    PRIMARY KEY (recipe_id, ingredient_id),

    FOREIGN KEY (recipe_id) REFERENCES recipes (id)
        ON DELETE CASCADE,

    FOREIGN KEY (ingredient_id) REFERENCES ingredients (id)
);

CREATE TABLE orders (
    id UUID PRIMARY KEY,
    product_id UUID NOT NULL,
    quantity INTEGER NOT NULL CHECK (quantity > 0),
    total_price NUMERIC NOT NULL CHECK (total_price > 0),
    status TEXT NOT NULL CHECK (
        status IN ('NEW', 'READY', 'CANCELLED')
    ),

    FOREIGN KEY (product_id) REFERENCES products (id)
);

CREATE TABLE production_batches (
    id UUID PRIMARY KEY,
    order_id UUID NOT NULL UNIQUE,
    completed_at TIMESTAMP NOT NULL,
    status TEXT NOT NULL CHECK (status = 'COMPLETED'),

    FOREIGN KEY (order_id) REFERENCES orders (id)
);
