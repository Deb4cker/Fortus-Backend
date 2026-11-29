BEGIN;

CREATE SCHEMA IF NOT EXISTS public;

CREATE TABLE public.categories (
    id BIGINT NOT NULL,
    image_url VARCHAR(255),
    name VARCHAR(255),
    CONSTRAINT categories_pkey PRIMARY KEY (id)
);

CREATE TABLE public.equipment (
    id BIGINT NOT NULL,
    image_url VARCHAR(255),
    name VARCHAR(255),
    weight DOUBLE PRECISION NOT NULL,
    CONSTRAINT equipment_pkey PRIMARY KEY (id)
);

CREATE TABLE public.users (
    id BIGINT NOT NULL,
    email VARCHAR(255),
    first_name VARCHAR(255),
    last_name VARCHAR(255),
    mid_name VARCHAR(255),
    password VARCHAR(255),
    salt VARCHAR(255),
    CONSTRAINT users_pkey PRIMARY KEY (id)
);

CREATE TABLE public.exercise (
    id BIGINT NOT NULL,
    difficulty_level SMALLINT,
    image_url VARCHAR(255),
    name VARCHAR(255),
    repetitions INTEGER NOT NULL,
    suggested_time VARCHAR(255),
    video_url VARCHAR(255),
    category_id BIGINT,
    CONSTRAINT exercise_pkey PRIMARY KEY (id),
    CONSTRAINT exercise_difficulty_level_check
        CHECK (difficulty_level >= 0 AND difficulty_level <= 2),
    CONSTRAINT fk_exercise_category
        FOREIGN KEY (category_id) REFERENCES public.categories (id)
);

CREATE TABLE public.exercise_equipment (
    id BIGINT NOT NULL,
    equipment_id BIGINT NOT NULL,
    exercise_id BIGINT NOT NULL,
    CONSTRAINT exercise_equipment_pkey PRIMARY KEY (id),
    CONSTRAINT fk_exercise_equipment_equipment
        FOREIGN KEY (equipment_id) REFERENCES public.equipment (id),
    CONSTRAINT fk_exercise_equipment_exercise
        FOREIGN KEY (exercise_id) REFERENCES public.exercise (id)
);

CREATE TABLE public.training (
    id BIGINT NOT NULL,
    date DATE,
    day_of_week SMALLINT,
    description VARCHAR(255),
    duration_time_millis BIGINT NOT NULL,
    status BOOLEAN NOT NULL,
    user_id BIGINT NOT NULL,
    CONSTRAINT training_pkey PRIMARY KEY (id),
    CONSTRAINT training_day_of_week_check
        CHECK (day_of_week >= 0 AND day_of_week <= 6),
    CONSTRAINT fk_training_user
        FOREIGN KEY (user_id) REFERENCES public.users (id)
);

CREATE TABLE public.training_exercise (
    id BIGINT NOT NULL,
    exercise_order INTEGER,
    sets INTEGER,
    exercise_id BIGINT NOT NULL,
    training_id BIGINT NOT NULL,
    CONSTRAINT training_exercise_pkey PRIMARY KEY (id),
    CONSTRAINT fk_training_exercise_exercise
        FOREIGN KEY (exercise_id) REFERENCES public.exercise (id),
    CONSTRAINT fk_training_exercise_training
        FOREIGN KEY (training_id) REFERENCES public.training (id)
);

-- Hibernate/JPA sequence generators use an allocation size of 50 here.
CREATE SEQUENCE public.categories_seq
    START WITH 1 INCREMENT BY 50 NO MINVALUE NO MAXVALUE CACHE 1;

CREATE SEQUENCE public.equipment_seq
    START WITH 1 INCREMENT BY 50 NO MINVALUE NO MAXVALUE CACHE 1;

CREATE SEQUENCE public.exercise_seq
    START WITH 1 INCREMENT BY 50 NO MINVALUE NO MAXVALUE CACHE 1;

CREATE SEQUENCE public.exercise_equipment_seq
    START WITH 1 INCREMENT BY 50 NO MINVALUE NO MAXVALUE CACHE 1;

CREATE SEQUENCE public.training_seq
    START WITH 1 INCREMENT BY 50 NO MINVALUE NO MAXVALUE CACHE 1;

CREATE SEQUENCE public.training_exercise_seq
    START WITH 1 INCREMENT BY 50 NO MINVALUE NO MAXVALUE CACHE 1;

CREATE SEQUENCE public.users_seq
    START WITH 1 INCREMENT BY 50 NO MINVALUE NO MAXVALUE CACHE 1;

COMMIT;
