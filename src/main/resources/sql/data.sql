BEGIN;

INSERT INTO public.categories (id, image_url, name) VALUES
(1, 'https://images.unsplash.com/photo-1534438327276-14e5300c3a48', 'Peito'),
(2, 'https://images.unsplash.com/photo-1583454110551-21f2fa2afe61', 'Costas'),
(3, 'https://images.unsplash.com/photo-1571019613454-1cb2f99b2d8b', 'Pernas'),
(4, 'https://images.unsplash.com/photo-1581009146145-b5ef050c2e1e', 'Ombros'),
(5, 'https://images.unsplash.com/photo-1517836357463-d25dfeac3438', 'Braços e Abdômen');

INSERT INTO public.equipment (id, image_url, name, weight) VALUES
(1, 'https://images.unsplash.com/photo-1534438327276-14e5300c3a48', 'Barra Olímpica', 20),
(2, 'https://images.unsplash.com/photo-1583454110551-21f2fa2afe61', 'Anilhas', 5),
(3, 'https://images.unsplash.com/photo-1581009146145-b5ef050c2e1e', 'Halteres', 10),
(4, 'https://images.unsplash.com/photo-1534438327276-14e5300c3a48', 'Barra W', 8),
(5, 'https://images.unsplash.com/photo-1534438327276-14e5300c3a48', 'Banco Reto', 15),
(6, 'https://images.unsplash.com/photo-1534438327276-14e5300c3a48', 'Banco Regulável', 20),
(7, 'https://images.unsplash.com/photo-1534438327276-14e5300c3a48', 'Rack de Agachamento', 80),
(8, 'https://images.unsplash.com/photo-1583454110551-21f2fa2afe61', 'Máquina de Pulley', 100),
(9, 'https://images.unsplash.com/photo-1571019613454-1cb2f99b2d8b', 'Máquina de Leg Press', 150),
(10, 'https://images.unsplash.com/photo-1571019613454-1cb2f99b2d8b', 'Cadeira Extensora', 100),
(11, 'https://images.unsplash.com/photo-1571019613454-1cb2f99b2d8b', 'Mesa Flexora', 100),
(12, 'https://images.unsplash.com/photo-1581009146145-b5ef050c2e1e', 'Corda para Tríceps', 1);

INSERT INTO public.exercise
(id, difficulty_level, image_url, name, repetitions, suggested_time, video_url, category_id) VALUES
(1, 1, NULL, 'Supino Reto com Barra', 10, '90s', 'https://www.youtube.com/watch?v=WPM5e8Xv69A', 1),
(2, 1, NULL, 'Supino Inclinado com Halteres', 12, '90s', NULL, 1),
(3, 0, NULL, 'Crucifixo com Halteres', 12, '60s', NULL, 1),
(4, 1, NULL, 'Crossover na Polia', 15, '60s', NULL, 1),
(5, 0, NULL, 'Puxada Frontal', 12, '90s', NULL, 2),
(6, 2, NULL, 'Remada Curvada com Barra', 10, '90s', NULL, 2),
(7, 1, NULL, 'Remada Baixa na Polia', 12, '75s', NULL, 2),
(8, 2, NULL, 'Agachamento Livre', 10, '120s', 'https://www.youtube.com/embed/R2dMsNhN3DE', 3),
(9, 1, NULL, 'Leg Press 45 Graus', 12, '90s', NULL, 3),
(10, 0, NULL, 'Cadeira Extensora', 15, '60s', NULL, 3),
(11, 0, NULL, 'Mesa Flexora', 12, '60s', NULL, 3),
(12, 2, NULL, 'Levantamento Terra Romeno', 10, '120s', NULL, 3),
(13, 0, NULL, 'Panturrilha em Pé', 15, '45s', NULL, 3),
(14, 1, NULL, 'Desenvolvimento com Halteres', 10, '90s', NULL, 4),
(15, 0, NULL, 'Elevação Lateral com Halteres', 15, '60s', NULL, 4),
(16, 1, NULL, 'Rosca Direta com Barra W', 12, '60s', NULL, 5),
(17, 0, NULL, 'Rosca Martelo com Halteres', 12, '60s', NULL, 5),
(18, 0, NULL, 'Tríceps na Polia com Corda', 15, '60s', NULL, 5),
(19, 1, NULL, 'Abdominal na Polia', 15, '45s', NULL, 5),
(20, 0, NULL, 'Prancha Abdominal', 1, '45s', NULL, 5);

INSERT INTO public.exercise_equipment (id, equipment_id, exercise_id) VALUES
(1, 1, 1),
(2, 2, 1),
(3, 5, 1),
(4, 3, 2),
(5, 6, 2),
(6, 3, 3),
(7, 5, 3),
(8, 8, 4),
(9, 8, 5),
(10, 1, 6),
(11, 2, 6),
(12, 8, 7),
(13, 1, 8),
(14, 2, 8),
(15, 7, 8),
(16, 9, 9),
(17, 10, 10),
(18, 11, 11),
(19, 1, 12),
(20, 2, 12),
(21, 3, 14),
(22, 6, 14),
(23, 3, 15),
(24, 4, 16),
(25, 3, 17),
(26, 8, 18),
(27, 12, 18),
(28, 8, 19);

INSERT INTO public.users
(id, email, first_name, last_name, mid_name, password, salt) VALUES
(1, 'john@email.com', 'John', 'Green', NULL, 'jN3Avwl8vsM3rgnKBGEFuroqJjVuTVN4partvK1Yi0c=', 'lCP9XEaAMLlABX7OuTrp5A=='),
(2, 'mary@email.com', 'Mary', 'Brown', NULL, 'jN3Avwl8vsM3rgnKBGEFuroqJjVuTVN4partvK1Yi0c=', 'lCP9XEaAMLlABX7OuTrp5A=='),
(3, 'paul@email.com', 'Paul', 'Harry', NULL, 'jN3Avwl8vsM3rgnKBGEFuroqJjVuTVN4partvK1Yi0c=', 'lCP9XEaAMLlABX7OuTrp5A=='),
(4, 'jessica@email.com', 'Jessica', 'Banks', NULL, 'jN3Avwl8vsM3rgnKBGEFuroqJjVuTVN4partvK1Yi0c=', 'lCP9XEaAMLlABX7OuTrp5A=='),
(5, 'kevin@email.com', 'Kevin', 'Dalton', NULL, 'jN3Avwl8vsM3rgnKBGEFuroqJjVuTVN4partvK1Yi0c=', 'lCP9XEaAMLlABX7OuTrp5A==');

INSERT INTO public.training
(id, date, day_of_week, description, duration_time_millis, status, user_id) VALUES
(1, '2026-11-30', 1, 'Push Day - Peito, Ombros e Tríceps', 3600000, TRUE, 1),
(2, '2026-12-01', 2, 'Pull Day - Costas e Bíceps', 3600000, TRUE, 2),
(3, '2026-12-02', 3, 'Leg Day - Pernas e Glúteos', 4500000, TRUE, 3),
(4, '2026-12-03', 4, 'Upper Body - Parte Superior', 3600000, TRUE, 4),
(5, '2026-12-04', 5, 'Lower Body - Parte Inferior', 4200000, TRUE, 5);

INSERT INTO public.training_exercise
(id, exercise_order, sets, exercise_id, training_id) VALUES
(1, 1, 4, 1, 1),
(2, 2, 3, 2, 1),
(3, 3, 3, 3, 1),
(4, 4, 3, 14, 1),
(5, 5, 3, 18, 1),
(6, 1, 4, 5, 2),
(7, 2, 3, 6, 2),
(8, 3, 3, 7, 2),
(9, 4, 3, 16, 2),
(10, 5, 3, 17, 2),
(11, 1, 4, 8, 3),
(12, 2, 3, 9, 3),
(13, 3, 3, 10, 3),
(14, 4, 3, 11, 3),
(15, 5, 3, 12, 3),
(16, 6, 4, 13, 3),
(17, 1, 3, 1, 4),
(18, 2, 3, 5, 4),
(19, 3, 3, 14, 4),
(20, 4, 3, 15, 4),
(21, 5, 3, 16, 4),
(22, 1, 3, 8, 5),
(23, 2, 3, 12, 5),
(24, 3, 3, 9, 5),
(25, 4, 3, 11, 5),
(26, 5, 4, 13, 5);

SELECT setval('public.categories_seq', 101, false);
SELECT setval('public.equipment_seq', 101, false);
SELECT setval('public.exercise_seq', 101, false);
SELECT setval('public.exercise_equipment_seq', 101, false);
SELECT setval('public.training_seq', 101, false);
SELECT setval('public.training_exercise_seq', 101, false);
SELECT setval('public.users_seq', 101, false);

COMMIT;