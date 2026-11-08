CREATE TABLE app_user (
    app_user_id SERIAL PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    username VARCHAR(50) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL
        CHECK (role IN ('ADMIN', 'SUPERVISOR', 'EMPLOYEE')),
    archived BOOLEAN NOT NULL DEFAULT false
);


CREATE TABLE resident (
    resident_id SERIAL PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    pesel VARCHAR(11) UNIQUE,
    archived BOOLEAN NOT NULL DEFAULT false
);


CREATE TABLE transport_operator (
    operator_id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL
);


CREATE TABLE ticket (
    ticket_id SERIAL PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    operator_id INTEGER NOT NULL REFERENCES transport_operator(operator_id),
    zone VARCHAR(50),
    line_name VARCHAR(255),
    duration_days INTEGER NOT NULL CHECK (duration_days > 0)
);


CREATE TABLE ticket_price (
    ticket_price_id SERIAL PRIMARY KEY,
    ticket_id INTEGER NOT NULL REFERENCES ticket(ticket_id),
    price NUMERIC(10,2) NOT NULL CHECK (price >= 0),
    valid_from DATE NOT NULL,
    valid_until DATE,
        CHECK (valid_until IS NULL OR valid_until >= valid_from)

);


CREATE TABLE application (
    application_id SERIAL PRIMARY KEY,
    applicant_id INTEGER NOT NULL REFERENCES resident(resident_id),
    beneficiary_id INTEGER NOT NULL REFERENCES resident(resident_id),
    ticket_id INTEGER NOT NULL REFERENCES ticket(ticket_id),
    register_number INTEGER,
    received_date DATE NOT NULL DEFAULT CURRENT_DATE,
    calendar_year INTEGER NOT NULL,
    half_year INTEGER NOT NULL
        CHECK (half_year IN (1, 2)),
    decision VARCHAR(20) NOT NULL DEFAULT 'PENDING'
        CHECK (decision IN ('PENDING', 'APPROVED', 'REJECTED')),
    workflow_status VARCHAR(30) NOT NULL DEFAULT 'SUBMITTED'
        CHECK (workflow_status IN ('SUBMITTED', 'PROCESSING', 'READY_FOR_PICKUP', 'COLLECTED', 'REJECTED'))
);


CREATE TABLE ticket_activation (
    ticket_activation_id SERIAL PRIMARY KEY,
    application_id INTEGER NOT NULL UNIQUE REFERENCES application(application_id),
    ticket_price_id INTEGER NOT NULL REFERENCES ticket_price(ticket_price_id),
    transport_card_id INTEGER,
    activation_date DATE NOT NULL,
    valid_from DATE,
    valid_until DATE,
        CHECK ((valid_from IS NULL AND valid_until IS NULL)
        OR (valid_from IS NOT NULL AND valid_until IS NOT NULL AND valid_until >= valid_from))
);


CREATE TABLE log (
    log_id SERIAL PRIMARY KEY,
    category VARCHAR(50),
    description VARCHAR(250),
    app_user_id INTEGER REFERENCES app_user(app_user_id),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);
