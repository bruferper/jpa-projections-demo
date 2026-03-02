CREATE TABLE authors (
     id SERIAL NOT NULL PRIMARY KEY,
     name VARCHAR(100) NOT NULL,
     email VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE posts (
    id BIGSERIAL NOT NULL PRIMARY KEY,
    title VARCHAR(100) NOT NULL,
    content TEXT,
    author_id INTEGER NOT NULL,
    CONSTRAINT fk_posts_authors FOREIGN KEY (author_id) REFERENCES authors (id)
);

CREATE TABLE tags (
    id SERIAL NOT NULL PRIMARY KEY,
    name VARCHAR(100) NOT NULL
);

CREATE TABLE posts_tags (
    post_id INTEGER NOT NULL,
    tags_id INTEGER NOT NULL,
    CONSTRAINT pk_posts_tags PRIMARY KEY (post_id, tags_id),
    CONSTRAINT posts_tags_posts_fk FOREIGN KEY (post_id) REFERENCES posts (id),
    CONSTRAINT posts_tags_tags_fk FOREIGN KEY (tags_id) REFERENCES tags (id)
);

CREATE TABLE categories (
    id SERIAL NOT NULL PRIMARY KEY,
    name VARCHAR(50) NOT NULL
);

CREATE TABLE posts_categories (
    post_id INTEGER NOT NULL,
    category_id INTEGER NOT NULL,
    assigned_date TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    CONSTRAINT posts_categories_pk PRIMARY KEY (post_id, category_id),
    CONSTRAINT posts_categories_posts_fk FOREIGN KEY (post_id) REFERENCES posts (id),
    CONSTRAINT posts_categories_categories_fk FOREIGN KEY (category_id) REFERENCES categories (id)
);