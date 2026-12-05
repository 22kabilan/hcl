CREATE TABLE Students (
    Student_ID VARCHAR(10) PRIMARY KEY,
    Student_Name VARCHAR(100) NOT NULL,
    Student_Email VARCHAR(100) UNIQUE NOT NULL,
    Department VARCHAR(50) NOT NULL
);

CREATE TABLE Faculty (
    Faculty_ID VARCHAR(10) PRIMARY KEY,
    Faculty_Name VARCHAR(100) NOT NULL,
    Faculty_Email VARCHAR(100) UNIQUE NOT NULL
);

CREATE TABLE Courses (
    Course_ID VARCHAR(10) PRIMARY KEY,
    Course_Title VARCHAR(100) NOT NULL,
    Course_Fee DECIMAL(10, 2) NOT NULL,
    Faculty_ID VARCHAR(10) NOT NULL,
    FOREIGN KEY (Faculty_ID) REFERENCES Faculty(Faculty_ID)
);

CREATE TABLE Registrations (
    Registration_ID VARCHAR(10) PRIMARY KEY,
    Student_ID VARCHAR(10) NOT NULL,
    Course_ID VARCHAR(10) NOT NULL,
    Semester VARCHAR(20) NOT NULL,
    UNIQUE (Student_ID, Course_ID, Semester),
    FOREIGN KEY (Student_ID) REFERENCES Students(Student_ID),
    FOREIGN KEY (Course_ID) REFERENCES Courses(Course_ID)
);

INSERT INTO Students VALUES
('S101', 'Aarav Sharma', 'aarav@college.edu', 'IT'),
('S102', 'Priya Nair', 'priya@college.edu', 'IT'),
('S103', 'Karthik Raj', 'karthik@college.edu', 'CSE'),
('S104', 'Meera Das', 'meera@college.edu', 'ECE');

INSERT INTO Faculty VALUES
('F201', 'Dr. R. Rao', 'rao@college.edu'),
('F202', 'Prof. S. Iyer', 'iyer@college.edu'),
('F203', 'Dr. M. Menon', 'menon@college.edu');

INSERT INTO Courses VALUES
('CS301', 'Database Management Systems', 5000.00, 'F201'),
('CS302', 'Operating Systems', 4500.00, 'F202'),
('CS303', 'Computer Networks', 4800.00, 'F203');

INSERT INTO Registrations VALUES
('REG001', 'S101', 'CS301', 'Fall 2026'),
('REG002', 'S101', 'CS302', 'Fall 2026'),
('REG003', 'S102', 'CS301', 'Fall 2026'),
('REG004', 'S103', 'CS302', 'Fall 2026'),
('REG005', 'S103', 'CS303', 'Fall 2026'),
('REG006', 'S104', 'CS301', 'Fall 2026'),
('REG007', 'S104', 'CS303', 'Fall 2026');
