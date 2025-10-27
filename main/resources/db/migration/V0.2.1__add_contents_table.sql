-- Create content_type enum type
CREATE TYPE content_type AS ENUM ('LESSON', 'QUIZ', 'INTERACTIVE', 'VIDEO');

-- Create contents table
CREATE TABLE IF NOT EXISTS contents (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    content_type content_type NOT NULL,
    content_text TEXT,
    module_id BIGINT NOT NULL REFERENCES modules(id) ON DELETE CASCADE,
    order_in_module INT NOT NULL,
    duration_minutes INT DEFAULT 15,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- Create index for better performance on lookups
CREATE INDEX idx_contents_module_id ON contents(module_id);

-- Add trigger for updated_at
CREATE TRIGGER update_contents_updated_at
BEFORE UPDATE ON contents
FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();
