CREATE TABLE user_aquariums (
    user_id UUID PRIMARY KEY,
    level INT NOT NULL DEFAULT 1,
    cleanliness INT NOT NULL DEFAULT 100,
    deco_score INT NOT NULL DEFAULT 0,
    last_cleaned_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);
