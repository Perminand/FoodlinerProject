create table orders (
        weight integer,
        id uuid not null,
        address varchar(255),
        name varchar(255),
        primary key (id)
    )