USE journal;

DELETE FROM entry;

INSERT INTO entry (title, module, week, content, questions, confidence)
VALUES
-- Agile Project Management
('Agile Principles Overview', 'AGILE_PROJECT_MANAGEMENT', 'WEEK_1', 'Introduction to agile values and principles.', 'How do agile principles differ from traditional project management approaches?', 'HIGH'),
('Sprint Planning Workshop', 'AGILE_PROJECT_MANAGEMENT', 'WEEK_3', 'Hands-on sprint planning session with backlog grooming.', 'What challenges did I face during sprint planning, and how did I address them?', 'VERY_HIGH'),
('Agile Tools Overview', 'AGILE_PROJECT_MANAGEMENT', 'WEEK_9', 'Exploring Scrum and Kanban.', 'Which agile tool (Scrum or Kanban) do I prefer and why?', 'MEDIUM'),

-- Cyber Security
('Cyber Threat Landscape', 'CYBER_SECURITY', 'WEEK_1', 'Overview of modern cyber threats and vulnerabilities.','Which cyber threats seem most relevant to my field of interest?', 'HIGH'),
('Penetration Testing', 'CYBER_SECURITY', 'WEEK_6', 'Ethical hacking and vulnerability scanning.', 'What ethical considerations should be taken into account during penetration testing?',
    'HIGH'),
('Cloud Security', 'CYBER_SECURITY', 'WEEK_10', 'SQL injections and why cookies are bad.', 'Are there are any cookies I can trust?', 'VERY_HIGH'),

-- Commercial Applications with Java
('Java Layered vs Hexagonal', 'COMMERCIAL_APPLICATIONS_WITH_JAVA', 'WEEK_2', 'Leanring why java has two different frameworks, neither wrong but hexagonal is my favourite.', 'Which framework is most popular?', 'MEDIUM'),
('Spring Boot Setup', 'COMMERCIAL_APPLICATIONS_WITH_JAVA', 'WEEK_4', 'Creating RESTful services using Spring Boot.', 'What is REST?', 'LOW'),
('Unit tests and full container testing', 'COMMERCIAL_APPLICATIONS_WITH_JAVA', 'WEEK_12', 'Learning how to do unit test and full container tests on components.', 'Are full container tests the best?', 'HIGH');



DELETE FROM users_roles;
DELETE FROM users;
DELETE FROM roles;

-- Insert standard roles
INSERT INTO roles (id, name) VALUES (1, 'ROLE_USER');
INSERT INTO roles (id, name) VALUES (2, 'ROLE_ADMIN');


-- Passwords are BCrypt-hashed:
-- 'admin' hash: $2a$12$zKMHlbOC7UXOLCdq5ZibC.ANCzcxgpoGbode97Dc2Fi1zakG2fP6O
-- 'user' hash:    $2a$12$J1s9zHrJiu9VKV8J7FFXJ.U0ArVGE.9h3R94.a0OGx7a7ast0bcYi

INSERT INTO users (id, username, password, full_name, email, enabled) VALUES
    (101, 'admin_user', '$2a$12$zKMHlbOC7UXOLCdq5ZibC.ANCzcxgpoGbode97Dc2Fi1zakG2fP6O', 'Super Administrator', "superadmin@google.com", TRUE);


INSERT INTO users (id, username, password, full_name, email, enabled) VALUES
    (102, 'standard_user', '$2a$12$J1s9zHrJiu9VKV8J7FFXJ.U0ArVGE.9h3R94.a0OGx7a7ast0bcYi', 'Standard Application User', "standarduser@yahoo.com", TRUE);


-- Assign roles to users
-- admin_user (ID 101): ROLE_USER (ID 1), ROLE_ADMIN (ID 2)
INSERT INTO users_roles (user_id, role_id) VALUES
                                               (101, 1),
                                               (101, 2);

-- standard_user (ID 102): ROLE_USER (ID 1)
INSERT INTO users_roles (user_id, role_id) VALUES
    (102, 1);