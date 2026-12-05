-- Additional P1-only data: a second post by alex_dev to verify newest-first ordering.
-- This script runs only for P1SocialPostRepositoryTest; production data.sql remains unchanged.
insert into social_post
(content, status, created_at, likes_count, comment_count, author_profile_id)
values
('A newer post by Alex for the P1 query test.', 'PUBLISHED', '2026-10-25 09:00:00', 1, 0, 1);
