CREATE TABLE events (
    event_id VARCHAR(255) PRIMARY KEY,
    account_id VARCHAR(255) NOT NULL,
    type VARCHAR(20) NOT NULL,
    amount DOUBLE NOT NULL,
    currency VARCHAR(10),
    event_timestamp TIMESTAMP NOT NULL,
    metadata VARCHAR(4000)
);
