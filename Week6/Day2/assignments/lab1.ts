export {};

// Declare a tuple
let student : [number, string, number];
student = [101, "Amit", 85];

// order matters
// student = ["Amit", 101, 85];

// Display student details
console.log("Student ID: " + student[0]);
console.log("Student Name: " + student[1]);
console.log("Marks: " + student[2]);

// Use destructuring
 const [studentID, name, marks] = student;

// Display name in uppercase
console.log("Student Name in Uppercase: " + name.toUpperCase());