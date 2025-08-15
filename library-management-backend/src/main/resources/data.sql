-- Seed Members
INSERT INTO members (full_name, email, membership_date) VALUES
('Alice Johnson','alice@example.com', CURRENT_DATE)
ON CONFLICT DO NOTHING;

INSERT INTO members (full_name, email, membership_date) VALUES
('Bob Smith','bob@example.com', CURRENT_DATE)
ON CONFLICT DO NOTHING;

-- Seed Books
INSERT INTO books (title, author, isbn, total_copies, available_copies, created_at, updated_at) VALUES
('Clean Code', 'Robert C. Martin', '9780132350884', 5, 5, NOW(), NOW())
ON CONFLICT DO NOTHING;

INSERT INTO books (title, author, isbn, total_copies, available_copies, created_at, updated_at) VALUES
('Effective Java', 'Joshua Bloch', '9780134685991', 3, 3, NOW(), NOW())
ON CONFLICT DO NOTHING;