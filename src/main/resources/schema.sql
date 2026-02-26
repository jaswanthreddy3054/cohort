CREATE DATABASE IF NOT EXISTS coach_db;
USE coach_db;

-- 1. COHORT TABLE (Derived from 'Cohort DB.csv')
-- This stores the master details of the batch.
CREATE TABLE cohort (
    cohort_code VARCHAR(20) PRIMARY KEY,  -- From 'Cohort code'
    coach_name VARCHAR(100),              -- From 'Coach'
    location VARCHAR(100),                -- From 'Location'
    start_date DATE,                      -- From 'Training start date'
    end_date DATE,                        -- From 'Training end date'
    
    -- Calculated field: This can be auto-updated based on the Candidate table
    active_genc_count INT DEFAULT 0,      
    
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 2. CANDIDATE TABLE (Derived from 'Candidate DB.csv')
-- Stores the individual GenC associates found in the second file.
CREATE TABLE candidate (
    associate_id VARCHAR(20) PRIMARY KEY, -- From 'Associate Id'
    name VARCHAR(100) NOT NULL,           -- From 'Name'
    email VARCHAR(100) NOT NULL,          -- From 'Cognizant Email ID'
    cohort_code VARCHAR(20) NOT NULL,     -- From 'Cohort code'
    
    -- Link back to the Cohort
    FOREIGN KEY (cohort_code) REFERENCES cohort(cohort_code) ON DELETE CASCADE,
    INDEX idx_cohort (cohort_code)
);

-- 3. STAKEHOLDER MASTER (Trainers/Mentors)
-- Stores the pool of available Trainers, Mentors, and Buddy Mentors.
CREATE TABLE stakeholder (
    emp_id VARCHAR(20) PRIMARY KEY,       -- From 'Tech trainer ID', 'Mentor ID', etc.
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    type ENUM('INTERNAL', 'EXTERNAL') DEFAULT 'INTERNAL',
    active BOOLEAN DEFAULT TRUE
);

-- 4. COHORT ASSIGNMENT (The Linker)
-- This maps Stakeholders to Cohorts. 
-- It allows us to "Add/Delete" trainers while keeping history.
CREATE TABLE cohort_assignment (
    assignment_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    cohort_code VARCHAR(20) NOT NULL,
    emp_id VARCHAR(20) NOT NULL,
    
    -- Role is critical to distinguish Tech Trainer vs Mentor vs Buddy
    role ENUM('TECH_TRAINER', 'MENTOR', 'BUDDY_MENTOR', 'BH_TRAINER') NOT NULL,
    
    assigned_date DATE DEFAULT (CURRENT_DATE),
    unassigned_date DATE,
    is_active BOOLEAN DEFAULT TRUE,
    
    FOREIGN KEY (cohort_code) REFERENCES cohort(cohort_code),
    FOREIGN KEY (emp_id) REFERENCES stakeholder(emp_id)
);

-- 5. EFFORT LOG (The Daily Tracker)
CREATE TABLE effort_log (
    log_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    cohort_code VARCHAR(20) NOT NULL,
    emp_id VARCHAR(20) NOT NULL,
    log_date DATE NOT NULL,
    hours DECIMAL(4,1) NOT NULL,
    mode ENUM('VIRTUAL', 'IN_PERSON') NOT NULL,
    virtual_reason VARCHAR(255),
    area_of_work VARCHAR(255),
    updated_by VARCHAR(50),
    
    FOREIGN KEY (cohort_code) REFERENCES cohort(cohort_code),
    FOREIGN KEY (emp_id) REFERENCES stakeholder(emp_id)
);