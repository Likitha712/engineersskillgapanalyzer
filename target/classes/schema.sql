-- ============================================================
-- ROLES: reference data, safe to reset every startup (unchanged
-- from before — this behavior is not touched).
-- ============================================================
DROP TABLE IF EXISTS roles;

CREATE TABLE roles (
    id INT AUTO_INCREMENT PRIMARY KEY,
    role_name VARCHAR(150) NOT NULL,
    branch VARCHAR(100) NOT NULL,
    required_skills VARCHAR(500) NOT NULL,
    UNIQUE KEY uq_role_branch (role_name, branch)
);

-- ============================================================
-- USERS + ANALYSIS HISTORY: real user data.
-- IMPORTANT: these use "CREATE TABLE IF NOT EXISTS" (no DROP),
-- so restarting the app NEVER wipes accounts or past analyses.
-- ============================================================
CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(150) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    password_hash VARCHAR(256) NOT NULL,
    password_salt VARCHAR(64) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS analysis_history (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    role_name VARCHAR(150) NOT NULL,
    branch VARCHAR(100) NOT NULL,
    match_percentage DOUBLE NOT NULL,
    gap_percentage DOUBLE NOT NULL,
    matched_skills VARCHAR(500),
    missing_skills VARCHAR(500),
    analyzed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_analysis_user FOREIGN KEY (user_id)
        REFERENCES users(id) ON DELETE CASCADE
);
