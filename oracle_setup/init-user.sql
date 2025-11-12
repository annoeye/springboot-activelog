-- 1. Tạo user 'activelog_db' với mật khẩu 'Welcome123'
CREATE USER activelog_db IDENTIFIED BY Welcome123;

-- 2. Cấp các quyền cơ bản
GRANT CONNECT, RESOURCE TO activelog_db;

-- 3. Cấp hạn ngạch
ALTER USER activelog_db QUOTA UNLIMITED ON USERS;

-- Thoát
EXIT;

-- docker exec -it springboot-activelog-oracle sqlplus sys/j90tAIfTTUkKXi68r23fAu@//localhost:1521/XEPDB1 as sysdba