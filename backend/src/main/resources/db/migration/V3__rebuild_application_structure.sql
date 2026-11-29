DROP TABLE IF EXISTS ticket_activation;
DROP TABLE IF EXISTS application;


ALTER TABLE resident
    ALTER COLUMN first_name TYPE VARCHAR(70),
    ALTER COLUMN last_name TYPE VARCHAR(70);

ALTER TABLE app_user
    ALTER COLUMN first_name TYPE VARCHAR(70),
    ALTER COLUMN last_name TYPE VARCHAR(70),
    ALTER COLUMN username TYPE VARCHAR(70);


CREATE TABLE application (
    application_id SERIAL PRIMARY KEY,
    applicant_id INTEGER NOT NULL REFERENCES resident(resident_id),
    beneficiary_id INTEGER NOT NULL REFERENCES resident(resident_id),
    received_date DATE NOT NULL DEFAULT CURRENT_DATE
);

CREATE INDEX idx_application_received_date ON application(received_date);


CREATE TABLE application_item (
    application_item_id SERIAL PRIMARY KEY,
    application_id INTEGER NOT NULL REFERENCES application(application_id),
    ticket_id INTEGER NOT NULL REFERENCES ticket(ticket_id),
    decision VARCHAR(20) NOT NULL DEFAULT 'PENDING'
        CHECK (decision IN ('PENDING', 'APPROVED', 'REJECTED')),
    workflow_status VARCHAR(30) NOT NULL DEFAULT 'SUBMITTED'
        CHECK (workflow_status IN ('SUBMITTED', 'PROCESSING', 'READY_FOR_PICKUP', 'COLLECTED', 'REJECTED'))
);


CREATE TABLE ticket_activation (
    ticket_activation_id SERIAL PRIMARY KEY,
    application_item_id INTEGER NOT NULL UNIQUE REFERENCES application_item(application_item_id),
    ticket_price_id INTEGER NOT NULL REFERENCES ticket_price(ticket_price_id),
    transport_card_id INTEGER,
    activation_date DATE NOT NULL,
    valid_from DATE,
    valid_until DATE,
    CHECK ((valid_from IS NULL AND valid_until IS NULL)
        OR (valid_from IS NOT NULL AND valid_until IS NOT NULL AND valid_until >= valid_from))
);
