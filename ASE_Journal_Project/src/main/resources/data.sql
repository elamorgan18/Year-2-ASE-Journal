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