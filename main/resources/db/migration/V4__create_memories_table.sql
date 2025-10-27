-- Create memories table
CREATE TABLE IF NOT EXISTS memories (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    content TEXT,
    user_id BIGINT NOT NULL,
    course_id BIGINT,
    created_at TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    CONSTRAINT fk_memories_user
        FOREIGN KEY(user_id) 
        REFERENCES users(id)
        ON DELETE CASCADE,
    CONSTRAINT fk_memories_course
        FOREIGN KEY(course_id)
        REFERENCES courses(id)
        ON DELETE SET NULL
);

-- Create indexes for better performance
CREATE INDEX IF NOT EXISTS idx_memories_user_id ON memories(user_id);
CREATE INDEX IF NOT EXISTS idx_memories_created_at ON memories(created_at);

-- Add comments to the table and columns
COMMENT ON TABLE memories IS 'Stores user memories or notes related to courses';
COMMENT ON COLUMN memories.id IS 'Primary key';
COMMENT ON COLUMN memories.title IS 'Title of the memory';
COMMENT ON COLUMN memories.content IS 'Content of the memory';
COMMENT ON COLUMN memories.user_id IS 'Reference to the user who created the memory';
COMMENT ON COLUMN memories.course_id IS 'Optional reference to the course this memory is related to';
COMMENT ON COLUMN memories.created_at IS 'Timestamp when the memory was created';
