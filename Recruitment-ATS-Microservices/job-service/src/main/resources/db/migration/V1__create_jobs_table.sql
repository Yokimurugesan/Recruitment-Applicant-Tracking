
CREATE TABLE jobs (
                      id BIGSERIAL PRIMARY KEY,
                      title VARCHAR(150) NOT NULL,
                      description TEXT NOT NULL,
                      department VARCHAR(100) NOT NULL,
                      location VARCHAR(100) NOT NULL,
                      experience_required INTEGER NOT NULL CHECK (experience_required >= 0),
                      salary NUMERIC(12, 2) CHECK (salary >= 0),
                      status VARCHAR(20) NOT NULL DEFAULT 'OPEN'
                          CHECK (status IN ('OPEN', 'CLOSED', 'ON_HOLD')),
                      created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                      updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_jobs_status ON jobs(status);
CREATE INDEX idx_jobs_department ON jobs(department);
CREATE INDEX idx_jobs_location ON jobs(location);
