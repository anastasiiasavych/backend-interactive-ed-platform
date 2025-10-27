-- Add modules and lessons for "Основи першої домедичної допомоги"
-- First module: Вступ до першої допомоги
INSERT INTO modules (title, description, course_id, order_in_course, duration_minutes)
SELECT 'Вступ до першої допомоги', 'Базові принципи та важливість першої допомоги', 
       (SELECT id FROM courses WHERE title = 'Основи першої домедичної допомоги'), 
       1, 30
WHERE NOT EXISTS (
    SELECT 1 FROM modules m 
    JOIN courses c ON m.course_id = c.id
    WHERE c.title = 'Основи першої домедичної допомоги' 
    AND m.title = 'Вступ до першої допомоги'
);

-- Add contents for first module
WITH first_aid_intro_module AS (
    SELECT m.id 
    FROM modules m 
    JOIN courses c ON m.course_id = c.id 
    WHERE c.title = 'Основи першої домедичної допомоги' 
    AND m.title = 'Вступ до першої допомоги'
)
INSERT INTO contents (title, content_type, content_text, module_id, order_in_module, duration_minutes)
VALUES 
    ('Що таке перша допомога?', 'LESSON', 'Перша допомога - це комплекс термінових заходів, спрямованих на порятунок життя і здоров''я постраждалого.', (SELECT id FROM first_aid_intro_module), 1, 10),
    ('Правові аспекти надання першої допомоги', 'LESSON', 'Законодавча база та відповідальність при наданні першої допомоги.', (SELECT id FROM first_aid_intro_module), 2, 10),
    ('Базове обладнання', 'LESSON', 'Огляд необхідного обладнання та матеріалів для надання першої допомоги.', (SELECT id FROM first_aid_intro_module), 3, 10);

-- Second module: Серцево-легенева реанімація
INSERT INTO modules (title, description, course_id, order_in_course, duration_minutes)
SELECT 'Серцево-легенева реанімація', 'Техніки СЛР та порядок дій при зупинці серця', 
       (SELECT id FROM courses WHERE title = 'Основи першої домедичної допомоги'), 
       2, 60
WHERE NOT EXISTS (
    SELECT 1 FROM modules m 
    JOIN courses c ON m.course_id = c.id
    WHERE c.title = 'Основи першої домедичної допомоги' 
    AND m.title = 'Серцево-легенева реанімація'
);

WITH cpr_module AS (
    SELECT m.id 
    FROM modules m 
    JOIN courses c ON m.course_id = c.id 
    WHERE c.title = 'Основи першої домедичної допомоги' 
    AND m.title = 'Серцево-легенева реанімація'
)
INSERT INTO contents (title, content_type, content_text, module_id, order_in_module, duration_minutes)
VALUES 
    ('Визначення зупинки серця', 'LESSON', 'Як розпізнати зупинку серця та оцінити стан постраждалого.', (SELECT id FROM cpr_module), 1, 15),
    ('Техніка компресій грудної клітки', 'LESSON', 'Правильне виконання компресій грудної клітки при СЛР.', (SELECT id FROM cpr_module), 2, 15),
    ('Штучне дихання', 'LESSON', 'Техніка проведення штучного дихання при СЛР.', (SELECT id FROM cpr_module), 3, 15),
    ('Практичні сценарії', 'INTERACTIVE', 'Інтерактивні сценарії з надання СЛР в різних ситуаціях.', (SELECT id FROM cpr_module), 4, 15);

-- Third module: Кровотечі та рани
INSERT INTO modules (title, description, course_id, order_in_course, duration_minutes)
SELECT 'Кровотечі та рани', 'Зупинка кровотеч та обробка ран різних типів', 
       (SELECT id FROM courses WHERE title = 'Основи першої домедичної допомоги'), 
       3, 45
WHERE NOT EXISTS (
    SELECT 1 FROM modules m 
    JOIN courses c ON m.course_id = c.id
    WHERE c.title = 'Основи першої домедичної допомоги' 
    AND m.title = 'Кровотечі та рани'
);

WITH bleeding_module AS (
    SELECT m.id 
    FROM modules m 
    JOIN courses c ON m.course_id = c.id 
    WHERE c.title = 'Основи першої домедичної допомоги' 
    AND m.title = 'Кровотечі та рани'
)
INSERT INTO contents (title, content_type, content_text, module_id, order_in_module, duration_minutes)
VALUES 
    ('Види кровотеч', 'LESSON', 'Класифікація кровотеч та їх особливості.', (SELECT id FROM bleeding_module), 1, 15),
    ('Зупинка кровотечі', 'LESSON', 'Методи тимчасової зупинки кровотечі.', (SELECT id FROM bleeding_module), 2, 15),
    ('Обробка ран', 'LESSON', 'Правильна обробка та перев''язка ран.', (SELECT id FROM bleeding_module), 3, 15);

-- Add modules and lessons for "Безпека в надзвичайних ситуаціях"
-- First module: Оцінка ризиків
INSERT INTO modules (title, description, course_id, order_in_course, duration_minutes)
SELECT 'Оцінка ризиків', 'Виявлення та оцінка потенційних загроз', 
       (SELECT id FROM courses WHERE title = 'Безпека в надзвичайних ситуаціях'), 
       1, 45
WHERE NOT EXISTS (
    SELECT 1 FROM modules m 
    JOIN courses c ON m.course_id = c.id
    WHERE c.title = 'Безпека в надзвичайних ситуаціях' 
    AND m.title = 'Оцінка ризиків'
);

WITH risk_assessment_module AS (
    SELECT m.id 
    FROM modules m 
    JOIN courses c ON m.course_id = c.id 
    WHERE c.title = 'Безпека в надзвичайних ситуаціях' 
    AND m.title = 'Оцінка ризиків'
)
INSERT INTO contents (title, content_type, content_text, module_id, order_in_module, duration_minutes)
VALUES 
    ('Типи надзвичайних ситуацій', 'LESSON', 'Класифікація надзвичайних ситуацій та їх характеристики.', (SELECT id FROM risk_assessment_module), 1, 15),
    ('Аналіз загроз', 'LESSON', 'Методика виявлення та оцінки потенційних загроз.', (SELECT id FROM risk_assessment_module), 2, 15),
    ('Превентивні заходи', 'LESSON', 'Планування та впровадження превентивних заходів безпеки.', (SELECT id FROM risk_assessment_module), 3, 15);

-- Second module: План евакуації
INSERT INTO modules (title, description, course_id, order_in_course, duration_minutes)
SELECT 'План евакуації', 'Розробка та виконання плану евакуації', 
       (SELECT id FROM courses WHERE title = 'Безпека в надзвичайних ситуаціях'), 
       2, 45
WHERE NOT EXISTS (
    SELECT 1 FROM modules m 
    JOIN courses c ON m.course_id = c.id
    WHERE c.title = 'Безпека в надзвичайних ситуаціях' 
    AND m.title = 'План евакуації'
);

WITH evacuation_module AS (
    SELECT m.id 
    FROM modules m 
    JOIN courses c ON m.course_id = c.id 
    WHERE c.title = 'Безпека в надзвичайних ситуаціях' 
    AND m.title = 'План евакуації'
)
INSERT INTO contents (title, content_type, content_text, module_id, order_in_module, duration_minutes)
VALUES 
    ('Складання плану евакуації', 'LESSON', 'Основні компоненти та етапи розробки плану евакуації.', (SELECT id FROM evacuation_module), 1, 15),
    ('Маршрути евакуації', 'LESSON', 'Визначення та позначення шляхів евакуації.', (SELECT id FROM evacuation_module), 2, 15),
    ('Тренування евакуації', 'INTERACTIVE', 'Практичні сценарії проведення евакуації.', (SELECT id FROM evacuation_module), 3, 15);

-- Third module: Засоби захисту
INSERT INTO modules (title, description, course_id, order_in_course, duration_minutes)
SELECT 'Засоби захисту', 'Використання індивідуальних та колективних засобів захисту', 
       (SELECT id FROM courses WHERE title = 'Безпека в надзвичайних ситуаціях'), 
       3, 45
WHERE NOT EXISTS (
    SELECT 1 FROM modules m 
    JOIN courses c ON m.course_id = c.id
    WHERE c.title = 'Безпека в надзвичайних ситуаціях' 
    AND m.title = 'Засоби захисту'
);

WITH protection_module AS (
    SELECT m.id 
    FROM modules m 
    JOIN courses c ON m.course_id = c.id 
    WHERE c.title = 'Безпека в надзвичайних ситуаціях' 
    AND m.title = 'Засоби захисту'
)
INSERT INTO contents (title, content_type, content_text, module_id, order_in_module, duration_minutes)
VALUES 
    ('Індивідуальні засоби захисту', 'LESSON', 'Огляд та правила використання індивідуальних засобів захисту.', (SELECT id FROM protection_module), 1, 15),
    ('Колективні засоби захисту', 'LESSON', 'Типи та особливості колективних засобів захисту.', (SELECT id FROM protection_module), 2, 15),
    ('Практичне застосування', 'INTERACTIVE', 'Відпрацювання навичок використання засобів захисту.', (SELECT id FROM protection_module), 3, 15);

-- Add modules and lessons for "Психологічна стійкість в кризових ситуаціях"
-- First module: Розуміння стресу
INSERT INTO modules (title, description, course_id, order_in_course, duration_minutes)
SELECT 'Розуміння стресу', 'Механізми стресу та його вплив на організм', 
       (SELECT id FROM courses WHERE title = 'Психологічна стійкість в кризових ситуаціях'), 
       1, 45
WHERE NOT EXISTS (
    SELECT 1 FROM modules m 
    JOIN courses c ON m.course_id = c.id
    WHERE c.title = 'Психологічна стійкість в кризових ситуаціях' 
    AND m.title = 'Розуміння стресу'
);

WITH stress_module AS (
    SELECT m.id 
    FROM modules m 
    JOIN courses c ON m.course_id = c.id 
    WHERE c.title = 'Психологічна стійкість в кризових ситуаціях' 
    AND m.title = 'Розуміння стресу'
)
INSERT INTO contents (title, content_type, content_text, module_id, order_in_module, duration_minutes)
VALUES 
    ('Що таке стрес?', 'LESSON', 'Визначення стресу та його види.', (SELECT id FROM stress_module), 1, 15),
    ('Фізіологія стресу', 'LESSON', 'Як організм реагує на стрес.', (SELECT id FROM stress_module), 2, 15),
    ('Наслідки хронічного стресу', 'LESSON', 'Вплив тривалого стресу на здоров''я.', (SELECT id FROM stress_module), 3, 15);

-- Second module: Техніки саморегуляції
INSERT INTO modules (title, description, course_id, order_in_course, duration_minutes)
SELECT 'Техніки саморегуляції', 'Методи управління стресом та емоціями', 
       (SELECT id FROM courses WHERE title = 'Психологічна стійкість в кризових ситуаціях'), 
       2, 60
WHERE NOT EXISTS (
    SELECT 1 FROM modules m 
    JOIN courses c ON m.course_id = c.id
    WHERE c.title = 'Психологічна стійкість в кризових ситуаціях' 
    AND m.title = 'Техніки саморегуляції'
);

WITH self_regulation_module AS (
    SELECT m.id 
    FROM modules m 
    JOIN courses c ON m.course_id = c.id 
    WHERE c.title = 'Психологічна стійкість в кризових ситуаціях' 
    AND m.title = 'Техніки саморегуляції'
)
INSERT INTO contents (title, content_type, content_text, module_id, order_in_module, duration_minutes)
VALUES 
    ('Дихальні вправи', 'LESSON', 'Техніки дихання для зниження стресу.', (SELECT id FROM self_regulation_module), 1, 15),
    ('Методи релаксації', 'LESSON', 'Прогресивна м''язова релаксація та інші техніки.', (SELECT id FROM self_regulation_module), 2, 15),
    ('Медитація', 'LESSON', 'Основи медитативних практик.', (SELECT id FROM self_regulation_module), 3, 15),
    ('Практичні вправи', 'INTERACTIVE', 'Відпрацювання технік саморегуляції.', (SELECT id FROM self_regulation_module), 4, 15);

-- Third module: Психологічна допомога іншим
INSERT INTO modules (title, description, course_id, order_in_course, duration_minutes)
SELECT 'Психологічна допомога іншим', 'Навички надання психологічної підтримки в кризових ситуаціях', 
       (SELECT id FROM courses WHERE title = 'Психологічна стійкість в кризових ситуаціях'), 
       3, 45
WHERE NOT EXISTS (
    SELECT 1 FROM modules m 
    JOIN courses c ON m.course_id = c.id
    WHERE c.title = 'Психологічна стійкість в кризових ситуаціях' 
    AND m.title = 'Психологічна допомога іншим'
);

-- Add contents for Психологічна допомога іншим module
INSERT INTO contents (title, content_type, content_text, module_id, order_in_module, duration_minutes)
SELECT 'Принципи надання допомоги', 'LESSON', 'Основні правила надання психологічної допомоги.', 
       m.id, 1, 15
FROM modules m 
JOIN courses c ON m.course_id = c.id 
WHERE c.title = 'Психологічна стійкість в кризових ситуаціях' 
AND m.title = 'Психологічна допомога іншим'
AND NOT EXISTS (
    SELECT 1 FROM contents c 
    WHERE c.module_id = m.id 
    AND c.title = 'Принципи надання допомоги'
);

INSERT INTO contents (title, content_type, content_text, module_id, order_in_module, duration_minutes)
SELECT 'Активне слухання', 'LESSON', 'Техніки активного слухання та емпатії.', 
       m.id, 2, 15
FROM modules m 
JOIN courses c ON m.course_id = c.id 
WHERE c.title = 'Психологічна стійкість в кризових ситуаціях' 
AND m.title = 'Психологічна допомога іншим'
AND NOT EXISTS (
    SELECT 1 FROM contents c 
    WHERE c.module_id = m.id 
    AND c.title = 'Активне слухання'
);

INSERT INTO contents (title, content_type, content_text, module_id, order_in_module, duration_minutes)
SELECT 'Практика комунікації', 'INTERACTIVE', 'Рольові ігри та сценарії надання психологічної допомоги.', 
       m.id, 3, 15
FROM modules m 
JOIN courses c ON m.course_id = c.id 
WHERE c.title = 'Психологічна стійкість в кризових ситуаціях' 
AND m.title = 'Психологічна допомога іншим'
AND NOT EXISTS (
    SELECT 1 FROM contents c 
    WHERE c.module_id = m.id 
    AND c.title = 'Практика комунікації'
);;
