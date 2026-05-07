CREATE TABLE plans (
    id UUID PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE,
    max_requests INTEGER NOT NULL,
    window_size_ms BIGINT NOT NULL,
    description VARCHAR(500),
    created_at TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL
);

INSERT INTO plans (id, name, max_requests, window_size_ms, description, created_at, updated_at) VALUES
    ('018f9e1a-0000-7000-8000-000000000001', 'FREE', 100, 60000, 'Free tier: 100 requests per minute', Now(), Now()),
    ('018f9e1a-0000-7000-8000-000000000002', 'PRO', 10000, 60000, 'Pro tier: 10,000 requests per minute', Now(), Now()),
    ('018f9e1a-0000-7000-8000-000000000003', 'ENTERPRISE', 1000000, 60000, 'Enterprise tier: 1M requests per minute', Now(), Now());