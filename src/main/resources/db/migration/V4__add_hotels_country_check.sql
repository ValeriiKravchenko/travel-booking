ALTER TABLE hotels
    ADD CONSTRAINT chk_hotels_country CHECK (country IN ('US', 'AU'));
