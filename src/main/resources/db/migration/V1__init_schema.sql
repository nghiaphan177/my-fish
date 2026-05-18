CREATE TABLE user_fishes (
    id UUID PRIMARY KEY,
    user_id UUID NOT NULL,
    tier INT NOT NULL CHECK (tier BETWEEN 1 AND 6),
    dna_sequence JSONB NOT NULL,
    current_level INT NOT NULL DEFAULT 1,
    current_exp INT NOT NULL DEFAULT 0,
    hunger_points INT NOT NULL DEFAULT 100,
    fed_count INT NOT NULL DEFAULT 0,
    breed_count INT NOT NULL DEFAULT 0,
    last_fed_at TIMESTAMPTZ,
    last_harvest TIMESTAMPTZ,
    status VARCHAR(20) NOT NULL
);

CREATE INDEX idx_user_fishes_user_id ON user_fishes(user_id);
CREATE INDEX idx_user_fishes_status ON user_fishes(status);

CREATE TABLE user_inventories (
    id UUID PRIMARY KEY,
    user_id UUID NOT NULL,
    item_template_id VARCHAR(50) NOT NULL,
    category VARCHAR(20) NOT NULL,
    quantity INT NOT NULL CHECK (quantity >= 0),
    is_bound BOOLEAN NOT NULL DEFAULT TRUE,
    decor_state JSONB
);

CREATE INDEX idx_user_inventories_user_id ON user_inventories(user_id);
CREATE INDEX idx_user_inventories_category ON user_inventories(category);
CREATE UNIQUE INDEX uniq_inventory_item ON user_inventories(user_id, item_template_id, is_bound) WHERE category != 'DECOR';

CREATE TABLE quest_templates (
    id VARCHAR(50) PRIMARY KEY,
    quest_type VARCHAR(20) NOT NULL,
    action_type VARCHAR(50) NOT NULL,
    target_value INT NOT NULL,
    rewards JSONB NOT NULL
);

CREATE INDEX idx_quest_templates_type ON quest_templates(quest_type);

CREATE TABLE user_quests (
    id UUID PRIMARY KEY,
    user_id UUID NOT NULL,
    quest_id VARCHAR(50) NOT NULL REFERENCES quest_templates(id),
    progress INT NOT NULL DEFAULT 0,
    status VARCHAR(20) NOT NULL,
    reset_at TIMESTAMPTZ
);

CREATE INDEX idx_user_quests_user_id ON user_quests(user_id);
CREATE INDEX idx_user_quests_status ON user_quests(status);
