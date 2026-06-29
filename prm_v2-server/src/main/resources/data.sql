INSERT INTO permissions (id, name, created_at, updated_at)
SELECT nextval('permissions_seq'), 'CREATE_USER', now(), now()
WHERE NOT EXISTS (SELECT 1 FROM permissions WHERE name = 'CREATE_USER');

INSERT INTO roles (id, name, created_at, updated_at)
SELECT nextval('roles_seq'), 'Admin', now(), now()
WHERE NOT EXISTS (SELECT 1 FROM roles WHERE name = 'Admin');

INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id, p.id
FROM roles r, permissions p
WHERE r.name = 'Admin' AND p.name = 'CREATE_USER'
  AND NOT EXISTS (
      SELECT 1 FROM role_permissions rp WHERE rp.role_id = r.id AND rp.permission_id = p.id
  );

INSERT INTO users (id, full_name, username, password_hash, email, is_active, password_expiry_date, created_at, updated_at)
SELECT nextval('users_seq'), 'System Administrator', 'admin',
       '$2a$10$wOEgYKPF2tq.suZCr/UWMOskRj8odcJuiEYvNfBwi7ev6Lrgd79.C',
       'admin@prm.local', true, CURRENT_DATE - 1, now(), now()
WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'admin');

INSERT INTO user_roles (user_id, role_id, created_by, created_at, updated_at)
SELECT u.id, r.id, u.id, now(), now()
FROM users u, roles r
WHERE u.username = 'admin' AND r.name = 'Admin'
  AND NOT EXISTS (
      SELECT 1 FROM user_roles ur WHERE ur.user_id = u.id AND ur.role_id = r.id
  );
