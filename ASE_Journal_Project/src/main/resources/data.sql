USE journal;

delete
from entry;

INSERT INTO entry (title, module, week, content, confidence)
VALUES
-- Agile Project Management
('Agile Principles Overview', 'AGILE_PROJECT_MANAGEMENT', 'WEEK_1', 'Introduction to agile values and principles.', 'HIGH'),
('Sprint Planning Workshop', 'AGILE_PROJECT_MANAGEMENT', 'WEEK_3', 'Hands-on sprint planning session with backlog grooming.', 'VERY_HIGH'),
('Agile Tools Overview', 'AGILE_PROJECT_MANAGEMENT', 'WEEK_9', 'Exploring Scrum and Kanban.', 'MEDIUM'),

-- Cyber Security
('Cyber Threat Landscape', 'CYBER_SECURITY', 'WEEK_1', 'Overview of modern cyber threats and vulnerabilities.', 'HIGH'),
('Penetration Testing', 'CYBER_SECURITY', 'WEEK_6', 'Ethical hacking and vulnerability scanning.', 'HIGH'),
('Cloud Security', 'CYBER_SECURITY', 'WEEK_10', 'SQL injections and why cookies are bad.', 'VERY_HIGH'),

-- Commercial Applications with Java
('Java Layered vs Hexagonal', 'COMMERCIAL_APPLICATIONS_WITH_JAVA', 'WEEK_2', 'Leanring why java has two different frameworks, neither wrong but hexagonal is my favourite.', 'MEDIUM'),
('Spring Boot Setup', 'COMMERCIAL_APPLICATIONS_WITH_JAVA', 'WEEK_4', 'Creating RESTful services using Spring Boot.', 'LOW'),
('Unit tests and full container testing', 'COMMERCIAL_APPLICATIONS_WITH_JAVA', 'WEEK_12', 'Learning how to do unit test and full container tests on components.', 'HIGH');