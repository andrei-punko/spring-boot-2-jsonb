-- The "ts" column and its indexes are not exposed anywhere, so drop them.
alter table articles drop column ts;
drop index if exists article_date_created_idx;
