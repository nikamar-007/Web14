INSERT INTO users(login, password)
VALUES ('student', '12345')
ON CONFLICT (login) DO NOTHING;

INSERT INTO tickets(user_id, title, description, status)
SELECT id, 'Лабораторная работа 1', 'Тестовый тикет для проверки UnitTest из 4 лабораторной', 'OPEN'
FROM users
WHERE login = 'student'
  AND NOT EXISTS (SELECT 1 FROM tickets WHERE title = 'Лабораторная работа 1');
