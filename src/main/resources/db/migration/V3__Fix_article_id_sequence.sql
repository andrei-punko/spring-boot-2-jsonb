-- `id serial` created its own sequence (articles_id_seq), while the application and the seed data
-- use article_id_seq. Point the column default at the sequence the application actually uses,
-- synchronize it with the existing data and drop the redundant sequence.

alter table articles alter column id set default nextval('article_id_seq');

select setval(
    'article_id_seq',
    greatest(
        coalesce((select max(id) from articles), 0),
        (select case when is_called then last_value else last_value - 1 end from article_id_seq)
    ) + 1,
    false
);

alter sequence articles_id_seq owned by none;
drop sequence articles_id_seq;
