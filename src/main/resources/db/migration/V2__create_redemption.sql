-- =====================================================================================
-- AI-GENERATED: written by Claude (AI) for speed of development, reviewed by the author.
-- =====================================================================================

CREATE TABLE redemption (
    id          BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    campaign_id BIGINT       NOT NULL REFERENCES campaign (id),
    user_id     VARCHAR(50)  NOT NULL,
    order_id    VARCHAR(50)  NOT NULL,
    amount      BIGINT       NOT NULL,
    created_at  TIMESTAMPTZ  NOT NULL DEFAULT now(),
    UNIQUE (campaign_id, user_id)
);
