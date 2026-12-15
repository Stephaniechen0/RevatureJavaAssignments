export {};

interface Employee {
    id? : number;
    name? : string;
    salary? : number;
    department? : string;
}

type CompleteEmployee = Required<Employee>;

// all properties are required
const employee : CompleteEmployee = {id: 1001, name: "R", salary: 90000, department: "Security"};

console.log(employee);