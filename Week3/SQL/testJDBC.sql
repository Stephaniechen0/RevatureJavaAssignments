USE cognizant;
DROP TABLE IF EXISTS users;

CREATE TABLE IF NOT EXISTS users (
	id BIGINT PRIMARY KEY,
    firstname VARCHAR(100),
    lastname VARCHAR(100),
	email VARCHAR(150)
);

INSERT INTO users VALUES (1, "Malcolm", "LastName", "123@gmail.com");
INSERT INTO users VALUES (2, "Balcolm", "LastName", "123@gmail.com");

COMMIT;

SELECT * FROM users;