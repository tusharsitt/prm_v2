-- 1. Clean slate: Truncate tables and restart identity/sequences if applicable
TRUNCATE TABLE user_roles, role_permissions, users, roles, permissions CASCADE;

-- Optional: Reset sequences to start from 1 if your DB supports it
-- ALTER SEQUENCE permissions_seq RESTART WITH 1;
-- ALTER SEQUENCE roles_seq RESTART WITH 1;
-- ALTER SEQUENCE users_seq RESTART WITH 1;

---

-- 2. Insert Permissions
INSERT INTO permissions (id, name, created_at, updated_at)
VALUES (nextval('permissions_seq'), 'CREATE_USER', now(), now());

-- 3. Insert Roles
INSERT INTO roles (id, name, created_at, updated_at) VALUES
                                                         (nextval('roles_seq'), 'Admin', now(), now()),
                                                         (nextval('roles_seq'), 'Manager', now(), now()),
                                                         (nextval('roles_seq'), 'Employee', now(), now());

---

-- 4. Map Admin Role to Create User Permission
INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id, p.id
FROM roles r, permissions p
WHERE r.name = 'Admin' AND p.name = 'CREATE_USER';

---

-- 5. Insert Admin User
INSERT INTO users (id, full_name, username, password_hash, email, is_active, password_expiry_date, created_at, updated_at)
VALUES (
           nextval('users_seq'),
           'System Administrator',
           'admin',
           '$2a$12$n.eEcdFB9guihwa5fwP0iu4YWdBSJJqHTxogTeBrgrV2T5Q62aVhm',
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