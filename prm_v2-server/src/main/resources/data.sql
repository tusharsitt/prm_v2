-- 1. Clean slate: Truncate tables and restart identity/sequences if applicable
TRUNCATE TABLE user_roles, role_permissions, users, roles, permissions, skills CASCADE;

-- Optional: Reset sequences to start from 1 if your DB supports it
-- ALTER SEQUENCE permissions_seq RESTART WITH 1;
-- ALTER SEQUENCE roles_seq RESTART WITH 1;
-- ALTER SEQUENCE users_seq RESTART WITH 1;

---

-- 2. Insert Permissions
INSERT INTO permissions (id, name, created_at, updated_at) VALUES
                                                         (nextval('permissions_seq'), 'CREATE_USER', now(), now()),
                                                         (nextval('permissions_seq'), 'VIEW_EMPLOYEES', now(), now()),
                                                         (nextval('permissions_seq'), 'MANAGE_EMPLOYEE_SKILLS', now(), now()),
                                                         (nextval('permissions_seq'), 'DEACTIVATE_USER', now(), now()),
                                                         (nextval('permissions_seq'), 'ASSIGN_MANAGER', now(), now()),
                                                         (nextval('permissions_seq'), 'VIEW_PROJECTS', now(), now()),
                                                         (nextval('permissions_seq'), 'MANAGE_PROJECTS', now(), now()),
                                                         (nextval('permissions_seq'), 'MANAGE_MILESTONES', now(), now()),
                                                         (nextval('permissions_seq'), 'VIEW_ALLOCATIONS', now(), now());

-- 3. Insert Roles
INSERT INTO roles (id, name, created_at, updated_at) VALUES
                                                         (nextval('roles_seq'), 'Admin', now(), now()),
                                                         (nextval('roles_seq'), 'Manager', now(), now()),
                                                         (nextval('roles_seq'), 'Employee', now(), now());

---

-- 4. Map Admin Role to its Permissions
INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id, p.id
FROM roles r, permissions p
WHERE r.name = 'Admin'
  AND p.name IN ('CREATE_USER', 'VIEW_EMPLOYEES', 'MANAGE_EMPLOYEE_SKILLS', 'DEACTIVATE_USER', 'ASSIGN_MANAGER',
                 'VIEW_PROJECTS', 'MANAGE_PROJECTS', 'MANAGE_MILESTONES', 'VIEW_ALLOCATIONS');

---

-- 5. Insert Admin User
INSERT INTO users (id, full_name, username, password_hash, email, is_active, password_expiry_date, created_at, updated_at)
VALUES (
           nextval('users_seq'),
           'System Administrator',
           'admin',
           '$2b$12$6xejChwX7e566qOkLUf30erpqeQ8sUgkazTlfPafbYWMsQ/JWDTje',
           'admin@prm.local',
           true,
           CURRENT_DATE - 1,
           now(),
           now()
       );

-- 6. Map Admin User to Admin Role
INSERT INTO user_roles (user_id, role_id, created_by, created_at, updated_at)
SELECT u.id, r.id, u.id, now(), now()
FROM users u, roles r
WHERE u.username = 'admin' AND r.name = 'Admin';

-- 7. Seed Admin User's Profile (bypasses AuthService.register(), so the
--    UserRegisteredEvent listener that normally creates this never runs for it)
INSERT INTO user_profiles (user_id, department, created_at, updated_at)
SELECT u.id, 'Management', now(), now()
FROM users u
WHERE u.username = 'admin';

---

-- 8. Seed Skills
INSERT INTO skills (id, name, category, created_at, updated_at) VALUES
                                                         (nextval('skills_seq'), 'Java', 'Backend', now(), now()),
                                                         (nextval('skills_seq'), 'Spring Boot', 'Backend', now(), now()),
                                                         (nextval('skills_seq'), 'PostgreSQL', 'Backend', now(), now()),
                                                         (nextval('skills_seq'), 'React', 'Frontend', now(), now()),
                                                         (nextval('skills_seq'), 'TypeScript', 'Frontend', now(), now()),
                                                         (nextval('skills_seq'), 'Docker', 'DevOps', now(), now()),
                                                         (nextval('skills_seq'), 'Kubernetes', 'DevOps', now(), now()),
                                                         (nextval('skills_seq'), 'Selenium', 'QA', now(), now()),
                                                         (nextval('skills_seq'), 'Manual Testing', 'QA', now(), now());