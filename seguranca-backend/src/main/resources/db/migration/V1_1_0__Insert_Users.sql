CREATE EXTENSION IF NOT EXISTS pgcrypto;

-- senha de todos: 123456 (o crypt com 'bf' gera o mesmo BCrypt que o Spring valida)
INSERT INTO public.tb_user ("name", email, "password", "role") VALUES
	('Ana Aluna', 'aluno@unichristus.edu.br', crypt('123456', gen_salt('bf', 10)), 'ALUNO'),
	('Paulo Professor', 'professor@unichristus.edu.br', crypt('123456', gen_salt('bf', 10)), 'PROFESSOR'),
	('Bia Bibliotecária', 'bibliotecario@unichristus.edu.br', crypt('123456', gen_salt('bf', 10)), 'BIBLIOTECARIO');
