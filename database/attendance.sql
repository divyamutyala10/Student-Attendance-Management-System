
USE student_attendance;

INSERT INTO students
(roll_number, student_name, branch, year)
VALUES
('ECE001', 'Arun Kumar', 'ECE', 4),
('ECE002', 'Priya Sharma', 'ECE', 4),
('ECE003', 'Rahul Kumar', 'ECE', 3);

SELECT * FROM students;


INSERT INTO attendance
(student_id, attendance_date, status)
VALUES
(1, CURDATE(), 'Present'),
(2, CURDATE(), 'Absent'),
(3, CURDATE(), 'Present');


SELECT
    s.roll_number,
    s.student_name,
    a.attendance_date,
    a.status
FROM students s
JOIN attendance a
ON s.student_id = a.student_id;


SELECT
    s.roll_number,
    s.student_name,
    COUNT(a.attendance_id) AS total_days,
    SUM(a.status = 'Present') AS present_days,
    ROUND(
        SUM(a.status = 'Present') * 100.0 /
        COUNT(a.attendance_id), 2
    ) AS attendance_percentage
FROM students s
JOIN attendance a
ON s.student_id = a.student_id
GROUP BY s.student_id, s.roll_number, s.student_name;
