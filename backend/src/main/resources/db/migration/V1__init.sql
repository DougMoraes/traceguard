-- TraceGuard initial schema: products, production batches, signed serial codes and their trace events.

CREATE TABLE product (
    id          UUID PRIMARY KEY,
    sku         VARCHAR(64)  NOT NULL UNIQUE,
    name        VARCHAR(200) NOT NULL,
    description TEXT,
    created_at  TIMESTAMPTZ  NOT NULL DEFAULT now()
);

CREATE TABLE batch (
    id              UUID PRIMARY KEY,
    product_id      UUID        NOT NULL REFERENCES product (id),
    batch_number    VARCHAR(64) NOT NULL UNIQUE,
    production_date DATE        NOT NULL,
    created_at      TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE INDEX idx_batch_product_id ON batch (product_id);

CREATE TABLE code (
    id         UUID PRIMARY KEY,
    batch_id   UUID         NOT NULL REFERENCES batch (id),
    serial     VARCHAR(64)  NOT NULL UNIQUE,
    -- HMAC-SHA256 of the serial (TG-09)
    signature  VARCHAR(128) NOT NULL,
    created_at TIMESTAMPTZ  NOT NULL DEFAULT now()
);

CREATE INDEX idx_code_batch_id ON code (batch_id);

CREATE TABLE trace_event (
    id          UUID PRIMARY KEY,
    code_id     UUID        NOT NULL REFERENCES code (id),
    type        VARCHAR(16) NOT NULL CHECK (type IN ('PRODUCED', 'SHIPPED', 'RECEIVED', 'SOLD')),
    location    VARCHAR(200),
    -- Keycloak username of whoever recorded the event
    actor       VARCHAR(100),
    occurred_at TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE INDEX idx_trace_event_code_id_occurred_at ON trace_event (code_id, occurred_at);
