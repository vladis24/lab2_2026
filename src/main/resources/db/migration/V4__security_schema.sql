-- Таблиця ролей
CREATE TABLE roles (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE
);

-- Оновлюємо таблицю користувачів (додаємо email та username, якщо їх не було)
-- Якщо таблиця user_profile вже має ці поля, просто переконайся у назвах
ALTER TABLE user_profile ADD COLUMN email VARCHAR(255);
ALTER TABLE user_profile RENAME COLUMN user_profile_id TO id; -- Згідно зі схемою лаби 2

-- Таблиця зв'язку (Users <-> Roles)
CREATE TABLE users_roles (
    user_id TEXT REFERENCES user_profile(id),
    role_id BIGINT REFERENCES roles(id),
    PRIMARY KEY (user_id, role_id)
);

-- Додаємо ролі
INSERT INTO roles (name) VALUES ('ROLE_USER'), ('ROLE_ADMIN');