-- Sample courses
INSERT INTO course (title, description, difficulty, is_published, thumbnail_url, status)
VALUES 
('Основи першої домедичної допомоги', 
 'Навчіться основним навичкам надання першої допомоги у надзвичайних ситуаціях. Курс охоплює базові техніки, які можуть врятувати життя.',
 'BEGINNER',
 true,
 'https://images.unsplash.com/photo-1576091160550-2173dba999ef?auto=format&fit=crop&w=500',
 'PUBLISHED'),

('Безпека в надзвичайних ситуаціях',
 'Вивчіть основні принципи безпеки та правила поведінки під час різних надзвичайних ситуацій. Курс включає практичні поради та інструкції.',
 'INTERMEDIATE',
 true,
 'https://images.unsplash.com/photo-1582213782179-e0d53f982ca?auto=format&fit=crop&w=500',
 'PUBLISHED'),

('Психологічна стійкість в кризових ситуаціях',
 'Дізнайтеся, як зберігати спокій та ясність мислення в стресових ситуаціях. Курс допоможе розвинути емоційну стійкість.',
 'ADVANCED',
 true,
 'https://images.unsplash.com/photo-1569437061241-a848be43cc82?auto=format&fit=crop&w=500',
 'PUBLISHED'),

('Безпека дітей: базовий курс для батьків',
 'Комплексний курс з безпеки дітей вдома та на вулиці. Включає практичні поради та інструкції для батьків.',
 'BEGINNER',
 true,
 'https://images.unsplash.com/photo-1503454537195-1dcabb73ffb9?auto=format&fit=crop&w=500',
 'PUBLISHED'),

('Кібербезпека для початківців',
 'Основи захисту персональних даних та безпечного користування інтернетом. Курс розроблено для користувачів без технічного досвіду.',
 'BEGINNER',
 true,
 'https://images.unsplash.com/photo-1550751827-4bd374c3f58b?auto=format&fit=crop&w=500',
 'PUBLISHED');

-- Sample modules for the first course
INSERT INTO module (title, description, course_id, order_in_course)
VALUES 
('Вступ до першої допомоги', 'Базові принципи та важливість першої допомоги', 1, 1),
('Базові техніки реанімації', 'Основи СЛР та техніки реанімації', 1, 2),
('Зупинка кровотечі', 'Методи зупинки різних типів кровотеч', 1, 3);

-- Sample modules for the second course
INSERT INTO module (title, description, course_id, order_in_course)
VALUES 
('Оцінка ризиків', 'Як виявляти та оцінювати потенційні загрози', 2, 1),
('План евакуації', 'Розробка та виконання плану евакуації', 2, 2),
('Комплект екстреної допомоги', 'Що повинно бути в аварійному комплекті', 2, 3);

-- Sample modules for the third course
INSERT INTO module (title, description, course_id, order_in_course)
VALUES 
('Розуміння стресу', 'Механізми стресу та його вплив на організм', 3, 1),
('Техніки самоконтролю', 'Практичні методи управління стресом', 3, 2),
('Медитація та релаксація', 'Базові техніки медитації та розслаблення', 3, 3);
