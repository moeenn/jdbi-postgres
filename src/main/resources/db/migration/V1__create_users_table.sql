create table users (
  id uuid primary key
  , email varchar (100) not null
  , name varchar (100) null
  , password varchar (255) not null
  , created_at timestamp not null default now()
  , deleted_at timestamp null
  , constraint user_email_unique unique (email)
  , constraint user_role_enum check (role in ('ADMIN', 'CUSTOMER'))
);

create index users_email_idx on users (email);