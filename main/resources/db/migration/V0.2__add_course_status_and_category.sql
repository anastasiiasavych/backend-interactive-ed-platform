-- Create content_status enum type if it doesn't exist
DO $$ 
BEGIN
    IF NOT EXISTS (SELECT 1 FROM pg_type WHERE typname = 'content_status') THEN
        CREATE TYPE content_status AS ENUM ('DRAFT', 'PUBLISHED', 'ARCHIVED', 'UNDER_REVIEW');
    END IF;
END $$;

-- Add status and category columns to courses table
ALTER TABLE courses
ADD COLUMN IF NOT EXISTS status content_status NOT NULL DEFAULT 'DRAFT',
ADD COLUMN IF NOT EXISTS category VARCHAR(255);

-- Update status based on is_published flag
UPDATE courses SET status = 'PUBLISHED' WHERE is_published = true;
UPDATE courses SET status = 'DRAFT' WHERE is_published = false;
