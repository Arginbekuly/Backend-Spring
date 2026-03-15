ALTER TABLE posts ADD COLUMN updated_at TIMESTAMP;
UPDATE posts SET updated_at = created_at WHERE updated_at IS NULL;
ALTER TABLE posts ALTER COLUMN updated_at SET NOT NULL;