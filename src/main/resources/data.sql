INSERT INTO tags (id, name) VALUES
(1, 'TECH'),
(2, 'AUTOMOTIVE'),
(3, 'YERBAMATE'),
(4, 'HOBBIE');

INSERT INTO authors (id, name, email) VALUES
(1, 'Uncle Bob', 'elunclebob@test.com'),
(2, 'Bruno Fernández', 'bruferper@test.com');

INSERT INTO posts (id, title, content, author_id) VALUES
(1, 'Tech Layoffs', 'Big tech layoff', 1),
(2, 'F1', 'Formula 1', 2),
(3, 'Uruguayan mate', 'Yerba mate is from Uruguay', 2);

INSERT INTO posts_tags (post_id, tags_id) VALUES
(1, 1),
(2, 2),
(3, 3),
(3, 4);

INSERT INTO categories (id, name) VALUES
(1, 'General Content'),
(2, 'Home & Garden');

INSERT INTO posts_categories (post_id, category_id, assigned_date) VALUES
(1, 1, now()),
(1, 2, now()),
(2, 1, now());
