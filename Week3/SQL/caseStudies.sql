CREATE DATABASE IF NOT EXISTS CaseStudies;
DROP TABLE IF EXISTS Department, Employee, Employees;

CREATE TABLE Department (
    DepartmentID   INT AUTO_INCREMENT PRIMARY KEY,
    DepartmentName VARCHAR(100) NOT NULL,
    Location       VARCHAR(100)
);

CREATE TABLE Employees (
    EmployeeID   INT AUTO_INCREMENT PRIMARY KEY,
    FirstName    VARCHAR(50) NOT NULL,
    LastName     VARCHAR(50) NOT NULL,
    Salary       DECIMAL(10, 2),
    HireDate     DATE,
    DepartmentID INT,
    FOREIGN KEY (DepartmentID)
        REFERENCES Department(DepartmentID)
        ON DELETE SET NULL ON UPDATE CASCADE
);

INSERT INTO Department (DepartmentID, DepartmentName, Location)
VALUES
(1, 'IT', 'San Francisco'),
(2, 'Human Resources', 'San Jose'),
(3, 'Finance', 'Oakland'),
(4, 'Marketing', 'Los Angeles'),
(5, 'Sales', 'Fremont'),
(6, 'Operations', 'Union City');

INSERT INTO Employees (FirstName, LastName, Salary, HireDate, DepartmentID)
VALUES
  ('Sarah',  'Brown',    53000.00, '2024-05-25', 5),
  ('Laura',  'Davis',    51000.00, '2024-07-10', 3),
  ('Robert', 'Miller',   45000.00, '2024-08-01', 1),
  ('Nina',   'Anderson', 60000.00, '2024-10-05', 3),
  ('Sophia', 'Martinez', 49000.00, '2024-01-30', 6),
  ('John',   'Brown',    53000.00, '2024-02-25', 3),
  ('Liam',   'Harris',   75000.00, '2024-04-25', 5),
  ('Olivia', 'Clark',    52000.00, '2024-05-15', 2),
  ('Ethan',  'Adams',    47000.00, '2024-06-30', 6);

UPDATE Employees SET DepartmentID = 2
WHERE EmployeeID IN (3,4);

SELECT e.EmployeeID, e.FirstName,
	IFNULL(d.DepartmentName, 'Unassigned') AS Dept
FROM Employees e
LEFT JOIN Department d
	ON e.DepartmentID = d.DepartmentID;

SELECT d.DepartmentName,
	COUNT(e.EmployeeID) AS Headcount,
    SUM(e.Salary) AS TotalPayroll,
	ROUND(AVG(e.Salary), 2) AS AvgSalary
FROM Department d
LEFT JOIN Employees e ON e.DepartmentID = d.DepartmentID
GROUP BY d.DepartmentID, d.DepartmentName
ORDER BY TotalPayroll DESC;


-- SELECT * FROM Department;
-- SELECT * FROM Employees;