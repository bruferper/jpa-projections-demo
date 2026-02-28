INSERT INTO tags (id, name) VALUES
(1, 'Technology'),
(2, 'Automotive'),
(3, 'Yerba Mate'),
(4, 'General content');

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