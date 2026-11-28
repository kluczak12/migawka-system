ALTER TABLE ticket
    ADD CONSTRAINT chk_zone_or_line
--         BTRIM usuwa spacje z początku i końca
        CHECK ((NULLIF(BTRIM(zone), '') IS NOT NULL) <> (NULLIF(BTRIM(line_name), '') IS NOT NULL));