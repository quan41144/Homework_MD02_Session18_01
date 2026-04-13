create table product (
    product_id serial primary key,
    product_name varchar(100) not null unique,
    product_price float not null check (product_price > 0),
    product_title varchar(200) not null,
    product_created date not null,
    product_catalog varchar(100) not null,
    product_status boolean default true
);

create or replace function product_list()
returns table (
	id int,
	name varchar,
	price float,
	title varchar,
	created date,
	catalog varchar,
	status boolean
)
language plpgsql 
as $$
begin
    return query 
    select product_id, product_name, product_price, product_title, product_created, product_catalog, product_status
    from product order by product_id;
end;
$$;

create or replace function is_catalog_exists(
	p_catalog varchar
)
returns void 
language plpgsql 
as $$
begin
    if exists (select 1 from product where product_catalog = p_catalog) then
        raise notice 'danh mục % có tồn tại!', p_catalog;
    else
        raise notice 'danh mục % không tồn tại!', p_catalog;
    end if;
end;
$$;

create or replace function add_product(
    p_name varchar, 
	p_price float, 
	p_title varchar, 
	p_created date, 
	p_catalog varchar, 
	p_status boolean
) returns void 
language plpgsql 
as $$
begin
    if exists (select 1 from product where product_name = p_name) then
        raise exception 'đã tồn tại sản phẩm % !', p_name;
    end if;
    insert into product(product_name, product_price, product_title, product_created, product_catalog, product_status) 
    values (p_name, p_price, p_title, p_created, p_catalog, p_status);
end;
$$;

create or replace function update_product(
    p_id int, 
	p_name varchar, 
	p_price float, 
	p_title varchar, 
	p_created date, 
	p_catalog varchar, 
	p_status boolean
) returns void 
language plpgsql 
as $$
begin
    if not exists (select 1 from product where product_id = p_id) then
        raise exception 'sản phẩm có id % không tồn tại!', p_id;
    end if;
    update product set 
        product_name = p_name, product_price = p_price, product_title = p_title,
        product_created = p_created, product_catalog = p_catalog, product_status = p_status
    where product_id = p_id;
end;
$$;

create or replace function delete_product(
	p_id int
)
returns void 
language plpgsql 
as $$
begin
    if not exists (select 1 from product where product_id = p_id) then
        raise exception 'sản phẩm có id % không tồn tại!', p_id;
    end if;
    delete from product where product_id = p_id;
end;
$$;

create or replace function info_product_by_id(
	p_id int
)
returns table (
	id int, 
	name varchar,
	price float,
	title varchar, 
	created date,
	catalog varchar,
	status boolean
)
language plpgsql 
as $$
begin
    return query 
    select product_id, product_name, product_price, product_title, product_created, product_catalog, product_status
    from product where product_id = p_id;
end;
$$;

create or replace function info_product_by_name(
	p_name varchar
)
returns table (
	id int, 
	name varchar,
	price float, 
	title varchar,
	created date,
	catalog varchar,
	status boolean
)
language plpgsql 
as $$
begin
    return query 
    select product_id, product_name, product_price, product_title, product_created, product_catalog, product_status
    from product where product_name = p_name;
end;
$$;

create or replace function count_catalog()
returns table (
	catalog_name varchar, 
	total_cnt bigint
)
language plpgsql 
as $$
begin
    return query 
    select product_catalog, count(*) from product group by product_catalog;
end;
$$;