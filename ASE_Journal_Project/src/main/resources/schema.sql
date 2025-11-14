-- USE journal;

DROP TRIGGER IF EXISTS before_entry_update;
DROP TABLE IF EXISTS entry_history;
drop table if exists entry;
DROP VIEW IF EXISTS user_authorities;
DROP TABLE IF EXISTS users_roles;
DROP TABLE IF EXISTS users;
DROP TABLE IF EXISTS roles;
DROP TABLE IF EXISTS entry;

CREATE TABLE users (
                       id BIGINT NOT NULL AUTO_INCREMENT,
                       username VARCHAR(50) NOT NULL UNIQUE,
                       password VARCHAR(255) NOT NULL,
                       full_name VARCHAR(100) NULL,
                       email VARCHAR(255) UNIQUE,
                       enabled BOOLEAN NOT NULL DEFAULT TRUE,-- 1=enabled, 0=disabled
                       PRIMARY KEY (id)
);


CREATE TABLE roles (
                       id INT NOT NULL AUTO_INCREMENT,
                       name VARCHAR(50) NOT NULL UNIQUE,
                       PRIMARY KEY (id)
);

-- Links users to their assigned roles.
CREATE TABLE users_roles (
                             user_id BIGINT NOT NULL,
                             role_id INT NOT NULL,
                             PRIMARY KEY (user_id, role_id),

                             FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE,
                             FOREIGN KEY (role_id) REFERENCES roles (id) ON DELETE CASCADE
);


CREATE VIEW IF NOT EXISTS user_authorities AS
SELECT
    u.username AS username,
    r.name AS authority
FROM
    users u
        INNER JOIN
    users_roles ur ON u.id = ur.user_id
        INNER JOIN
    roles r ON ur.role_id = r.id;


CREATE TABLE entry (
                       id BIGINT AUTO_INCREMENT PRIMARY KEY,
                       title VARCHAR(255) NOT NULL,
                       module VARCHAR(50),
                       week VARCHAR(50),
                       content TEXT,
                       questions TEXT,
                       date_created DATETIME DEFAULT CURRENT_TIMESTAMP,
                       confidence VARCHAR(50),
                       user_id BIGINT NOT NULL,
                       deleted BOOLEAN DEFAULT FALSE,
                       CONSTRAINT fk_entries_user FOREIGN KEY (user_id) REFERENCES users(id)
);


CREATE TABLE entry_history (
                               history_id BIGINT AUTO_INCREMENT PRIMARY KEY,
                               entry_id BIGINT NOT NULL,
                               title VARCHAR(255) NOT NULL,
                               module VARCHAR(50),
                               week VARCHAR(50),
                               content TEXT,
                               questions TEXT,
                               date_created DATETIME,
                               confidence VARCHAR(50),
                               user_id BIGINT NOT NULL,
                               archived_at DATETIME DEFAULT CURRENT_TIMESTAMP,
                               deleted BOOLEAN DEFAULT FALSE,
                               CONSTRAINT fk_entry_history_user FOREIGN KEY (user_id) REFERENCES users(id),
                               CONSTRAINT fk_entry_history_entry FOREIGN KEY (entry_id) REFERENCES entry(id)
);

-- CREATE TRIGGER before_entry_update
--     BEFORE UPDATE ON entry
--     FOR EACH ROW
--     INSERT INTO entry_history (
--         entry_id,
--         title,
--         module,
--         week,
--         content,
--         questions,
--         date_created,
--         confidence,
--         user_id
--     )
--     VALUES (
--                OLD.id,
--                OLD.title,
--                OLD.module,
--                OLD.week,
--                OLD.content,
--                OLD.questions,
--                OLD.date_created,
--                OLD.confidence,
--                OLD.user_id
--            );

