DROP DATABASE IF EXISTS TaskManagerDB;
CREATE DATABASE TaskManagerDB;
USE TaskManagerDB;


CREATE TABLE users(
	id BIGINT NOT NULL PRIMARY KEY AUTO_INCREMENT,
    nickname VARCHAR(255) NOT NULL,
    email VARCHAR(255) CHECK(email LIKE '%_@%_.__%'),
    age INT unsigned CHECK(age > 0),
    rol INT,
    userpassword VARCHAR(255)
);

CREATE TABLE panel(
	id BIGINT NOT NULL PRIMARY KEY AUTO_INCREMENT,
    panelName VARCHAR(255) NOT NULL,
    panelDescription VARCHAR(255),
    userId BIGINT,
    CONSTRAINT fk_panel_user
	FOREIGN KEY (userId)
	REFERENCES users(id)
	ON DELETE CASCADE
);

CREATE TABLE task(
	id BIGINT NOT NULL PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(255) NOT NULL,
    content longtext,
    panelId BIGINT,
     CONSTRAINT fk_task_panel
	FOREIGN KEY (panelId)
	REFERENCES panel(id)
	ON DELETE CASCADE
);