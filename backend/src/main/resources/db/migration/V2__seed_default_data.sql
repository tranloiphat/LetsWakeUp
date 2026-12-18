INSERT INTO users (id, email, password_hash, full_name)
VALUES (1, 'default@letswakeup.local', 'PLACEHOLDER_HASH_PHASE_5', 'Default User');

INSERT INTO bathroom_items (user_id, name, prompt_hint, icon_key, is_active) VALUES
(1, 'Bàn chải đánh răng', 'A toothbrush used for brushing teeth, typically near a bathroom sink', 'toothbrush', 1),
(1, 'Kem đánh răng', 'A tube of toothpaste in a bathroom', 'toothpaste', 1),
(1, 'Gương', 'A bathroom mirror mounted above or near a sink', 'mirror', 1),
(1, 'Khăn mặt', 'A small face towel or hand towel hanging in a bathroom', 'towel', 1),
(1, 'Bồn rửa mặt', 'A bathroom sink or washbasin with a faucet', 'sink', 1),
(1, 'Sữa rửa mặt', 'A facial cleanser tube or bottle near a bathroom sink', 'cleanser', 1);
