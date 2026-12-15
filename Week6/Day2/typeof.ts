export {};

interface Employee {
    id : number;
    name : string;
    salary : number;
    department : string;
}

type EmployeeKey = keyof Employee;
let key1 : EmployeeKey = "id";
let key2 : EmployeeKey = "name";
let key3 : EmployeeKey = "salary";
let key4 : EmployeeKey = "department";

// error: EmployeeKey doesn't have "not in it" in range
// let key5 : EmployeeKey = "not in it";

console.log(key1);
console.log(key2);
console.log(key3);
console.log(key4);

function displayEmployeeProperty(key : keyof Employee) : void {
    console.log(key);
}

displayEmployeeProperty("name");
displayEmployeeProperty("salary");
displayEmployeeProperty("department");

// error: keyof Employee doens't have this as valid value
// displayEmployeeProperty("does not exist");


