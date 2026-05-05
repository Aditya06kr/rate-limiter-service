CREATE TABLE plans (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name VARCHAR(255) NOT NULL UNIQUE,
    max_requests INTEGER NOT NULL,
    window_size_ms BIGINT NOT NULL,
    description VARCHAR(500),
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW()
);

INSERT INTO plans (name, max_requests, window_size_ms, description) VALUES
    ('FREE', 100, 60000, 'Free tier: 100 requests per minute'),
    ('PRO', 10000, 60000, 'Pro tier: 10,000 requests per minute'),
    ('ENTERPRISE', 1000000, 60000, 'Enterprise tier: 1M requests per minute');