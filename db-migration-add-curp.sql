-- Migration: add CURP column to pacientes and unique index

ALTER TABLE pacientes
    ADD COLUMN curp VARCHAR(18);

-- Set NOT NULL if you are OK with existing rows needing a value; otherwise fill values first.
-- ALTER TABLE pacientes ALTER COLUMN curp SET NOT NULL;

CREATE UNIQUE INDEX ux_pacientes_curp ON pacientes (curp);

-- After creating the column, if you want to enforce NOT NULL at DB level and there are no nulls:
-- ALTER TABLE pacientes ALTER COLUMN curp SET NOT NULL;

-- Notes:
-- 1) If the table name or schema differs, adjust accordingly.
-- 2) Run this migration in your DB client (psql) while the application is stopped or in maintenance mode.
