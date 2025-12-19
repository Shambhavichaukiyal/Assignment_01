CREATE TABLE users (
    user_id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL
);

CREATE TABLE groups (
    group_id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    created_by BIGINT REFERENCES users(user_id)
);

CREATE TABLE group_members (
    group_id BIGINT REFERENCES groups(group_id),
    user_id BIGINT REFERENCES users(user_id),
    PRIMARY KEY (group_id, user_id)
);

CREATE TABLE balances (
    id BIGSERIAL PRIMARY KEY,
    from_user_id BIGINT REFERENCES users(user_id),
    to_user_id BIGINT REFERENCES users(user_id),
    group_id BIGINT REFERENCES groups(group_id),
    amount DECIMAL(10,2),
    UNIQUE(from_user_id, to_user_id, group_id)
);
