-- Create user_role enum type
CREATE TYPE user_role AS ENUM ('USER', 'ADMIN');

-- Create difficulty enum type
CREATE TYPE difficulty_level AS ENUM ('BEGINNER', 'INTERMEDIATE', 'ADVANCED');

-- Create users table
CREATE TABLE IF NOT EXISTS users (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(50),
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    first_name VARCHAR(50),
    last_name VARCHAR(50),
    phone_number VARCHAR(20),
    avatar_url VARCHAR(255),
    role VARCHAR(20) NOT NULL DEFAULT 'USER',
    enabled BOOLEAN NOT NULL DEFAULT true,
    last_login TIMESTAMP WITH TIME ZONE,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- Create courses table
CREATE TABLE IF NOT EXISTS courses (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    thumbnail_url VARCHAR(255),
    difficulty difficulty_level NOT NULL,
    is_published BOOLEAN DEFAULT FALSE,
    average_rating DOUBLE PRECISION DEFAULT 0.0,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- Create modules table
CREATE TABLE IF NOT EXISTS modules (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    duration_minutes INT DEFAULT 30,
    course_id BIGINT REFERENCES courses(id),
    order_in_course INT NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- Create user_courses table for many-to-many relationship
CREATE TABLE IF NOT EXISTS user_courses (
    user_id BIGINT REFERENCES users(id),
    course_id BIGINT REFERENCES courses(id),
    PRIMARY KEY (user_id, course_id)
);

-- Insert admin user if not exists
INSERT INTO users (email, password, first_name, last_name, role, enabled)
SELECT 'admin@example.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'Admin', 'User', 'ADMIN', true
WHERE NOT EXISTS (SELECT 1 FROM users WHERE email = 'admin@example.com');

-- Insert test user if not exists
INSERT INTO users (email, password, first_name, last_name, role, enabled)
SELECT 'testuser@example.com', '$2a$10$urQwHZbMBziGCzpbJZLFw.R0Uhpg1zt70h3AJb.dDWlAbI78YjzQ2', 'Test', 'User', 'USER', true
WHERE NOT EXISTS (SELECT 1 FROM users WHERE email = 'testuser@example.com');

-- Insert sample courses if they don't exist
INSERT INTO courses (title, description, thumbnail_url, difficulty, is_published)
SELECT 'Основи першої домедичної допомоги', 
       'Навчіться основним навичкам надання першої допомоги у надзвичайних ситуаціях. Курс охоплює базові техніки, які можуть врятувати життя.',
       'https://images.unsplash.com/photo-1576091160550-2173dba999ef?auto=format&fit=crop&w=500',
       'BEGINNER',
       true
WHERE NOT EXISTS (SELECT 1 FROM courses WHERE title = 'Основи першої домедичної допомоги');

INSERT INTO courses (title, description, thumbnail_url, difficulty, is_published)
SELECT 'Безпека в надзвичайних ситуаціях',
       'Вивчіть основні принципи безпеки та правила поведінки під час різних надзвичайних ситуацій. Курс включає практичні поради та інструкції.',
       'https://images.unsplash.com/photo-1582213782179-e0d53f982ca?auto=format&fit=crop&w=500',
       'INTERMEDIATE',
       true
WHERE NOT EXISTS (SELECT 1 FROM courses WHERE title = 'Безпека в надзвичайних ситуаціях');

INSERT INTO courses (title, description, thumbnail_url, difficulty, is_published)
SELECT 'Психологічна стійкість в кризових ситуаціях',
       'Дізнайтеся, як зберігати спокій та ясність мислення в стресових ситуаціях. Курс допоможе розвинути емоційну стійкість.',
       'https://images.unsplash.com/photo-1569437061241-a848be43cc82?auto=format&fit=crop&w=500',
       'ADVANCED',
       true
WHERE NOT EXISTS (SELECT 1 FROM courses WHERE title = 'Психологічна стійкість в кризових ситуаціях');

-- Sample modules for the first course
INSERT INTO modules (title, description, course_id, order_in_course, duration_minutes)
SELECT 'Вступ до першої допомоги', 'Базові принципи та важливість першої допомоги', c.id, 1, 30
FROM courses c WHERE c.title = 'Основи першої домедичної допомоги'
AND NOT EXISTS (SELECT 1 FROM modules WHERE title = 'Вступ до першої допомоги');

INSERT INTO modules (title, description, course_id, order_in_course, duration_minutes)
SELECT 'Базові техніки реанімації', 'Основи СЛР та техніки реанімації', c.id, 2, 45
FROM courses c WHERE c.title = 'Основи першої домедичної допомоги'
AND NOT EXISTS (SELECT 1 FROM modules WHERE title = 'Базові техніки реанімації');

INSERT INTO modules (title, description, course_id, order_in_course, duration_minutes)
SELECT 'Зупинка кровотечі', 'Методи зупинки різних типів кровотеч', c.id, 3, 40
FROM courses c WHERE c.title = 'Основи першої домедичної допомоги'
AND NOT EXISTS (SELECT 1 FROM modules WHERE title = 'Зупинка кровотечі');

-- Sample modules for the second course
INSERT INTO modules (title, description, course_id, order_in_course, duration_minutes)
SELECT 'Оцінка ризиків', 'Як виявляти та оцінювати потенційні загрози', c.id, 1, 35
FROM courses c WHERE c.title = 'Безпека в надзвичайних ситуаціях'
AND NOT EXISTS (SELECT 1 FROM modules WHERE title = 'Оцінка ризиків');

INSERT INTO modules (title, description, course_id, order_in_course, duration_minutes)
SELECT 'План евакуації', 'Розробка та виконання плану евакуації', c.id, 2, 50
FROM courses c WHERE c.title = 'Безпека в надзвичайних ситуаціях'
AND NOT EXISTS (SELECT 1 FROM modules WHERE title = 'План евакуації');

INSERT INTO modules (title, description, course_id, order_in_course, duration_minutes)
SELECT 'Комплект екстреної допомоги', 'Що повинно бути в аварійному комплекті', c.id, 3, 30
FROM courses c WHERE c.title = 'Безпека в надзвичайних ситуаціях'
AND NOT EXISTS (SELECT 1 FROM modules WHERE title = 'Комплект екстреної допомоги');

-- Sample modules for the third course
INSERT INTO modules (title, description, course_id, order_in_course, duration_minutes)
SELECT 'Розуміння стресу', 'Механізми стресу та його вплив на організм', c.id, 1, 40
FROM courses c WHERE c.title = 'Психологічна стійкість в кризових ситуаціях'
AND NOT EXISTS (SELECT 1 FROM modules WHERE title = 'Розуміння стресу');

INSERT INTO modules (title, description, course_id, order_in_course, duration_minutes)
SELECT 'Техніки самоконтролю', 'Практичні методи управління стресом', c.id, 2, 45
FROM courses c WHERE c.title = 'Психологічна стійкість в кризових ситуаціях'
AND NOT EXISTS (SELECT 1 FROM modules WHERE title = 'Техніки самоконтролю');

INSERT INTO modules (title, description, course_id, order_in_course, duration_minutes)
SELECT 'Медитація та релаксація', 'Базові техніки медитації та розслаблення', c.id, 3, 35
FROM courses c WHERE c.title = 'Психологічна стійкість в кризових ситуаціях'
AND NOT EXISTS (SELECT 1 FROM modules WHERE title = 'Медитація та релаксація');

-- Create function to update updated_at timestamp
CREATE OR REPLACE FUNCTION update_updated_at_column()
RETURNS TRIGGER AS $$
BEGIN
    NEW.updated_at = NOW();
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

-- Create triggers for updated_at
CREATE TRIGGER update_users_updated_at
BEFORE UPDATE ON users
FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

CREATE TRIGGER update_courses_updated_at
BEFORE UPDATE ON courses
FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

CREATE TRIGGER update_modules_updated_at
BEFORE UPDATE ON modules
FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();
