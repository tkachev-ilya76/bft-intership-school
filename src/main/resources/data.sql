TRUNCATE TABLE schedule_entries, teachers, classes RESTART IDENTITY CASCADE;

-- Учителя
INSERT INTO teachers (last_name, first_name, middle_name) VALUES
    ('Спиридонов', 'Егор', 'Денисович'),
    ('Горденко', 'Павел', 'Васильевич'),
    ('Панаскин', 'Роман', 'Андреевич'),
    ('Бидлингмаер', 'Эрик', '');


-- Классы
INSERT INTO classes (name) VALUES
    ('9Д'),
    ('9Е'),
    ('11Г');


-- Расписание для 9Д (id=1) на понедельник
INSERT INTO schedule_entries
    (subject, day_of_week, start_time, end_time, classroom, class_id, teacher_id)
VALUES
    ('Обществознание',  'MONDAY', '08:00', '08:40', '201', 1, 1),
    ('Русский язык','MONDAY', '08:50', '09:30', '105', 1, 2),
    ('История',     'MONDAY', '10:00', '10:40', '312', 1, 3),
    ('Физика',      'TUESDAY','08:00', '08:40', '208', 1, 4),
    ('Математика',  'TUESDAY','08:50', '09:30', '201', 1, 1);


-- Расписание для 9Е (id=2) на понедельник
INSERT INTO schedule_entries
    (subject, day_of_week, start_time, end_time, classroom, class_id, teacher_id)
VALUES
    ('Русский язык','MONDAY', '08:00', '08:40', '105', 2, 2),
    ('Математика',  'MONDAY', '08:50', '09:30', '201', 2, 1);
