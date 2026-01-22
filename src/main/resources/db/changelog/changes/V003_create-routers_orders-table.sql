create table routers_orders (
        orders_id uuid not null unique,
        router_id uuid not null,
        primary key (orders_id, router_id)
    );

alter table if exists routers_orders
       add constraint FKeyjml1edspm3j5a5s0wsueb4q
       foreign key (orders_id)
       references orders;

alter table if exists routers_orders
       add constraint FK6q4ued9q7y5lvpmwb4728ih0d
       foreign key (router_id)
       references routers;

