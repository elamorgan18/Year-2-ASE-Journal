USE journal;

drop table if exists entry;

CREATE TABLE entry (
                       id BIGINT AUTO_INCREMENT PRIMARY KEY,
                       title VARCHAR(255) NOT NULL,
                       module VARCHAR(50),
                       week VARCHAR(50),
                       content TEXT,
                       questions TEXT,
                       date_created DATETIME DEFAULT CURRENT_TIMESTAMP,
                       confidence VARCHAR(50)
);