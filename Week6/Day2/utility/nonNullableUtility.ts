export {};

type EmployeeName = string | null | undefined;

type RealEmployeeName = NonNullable<EmployeeName>;

let name1 : RealEmployeeName = "Jane";

// NULL not allowed
// let name2 : RealEmployeeName = null;

// UNDEFINED can't be assigned to string
// let name2 : RealEmployeeName = undefined;

interface Employee {
    id : number;
    name : string;
    salary : number;
    department : string;
}

type ValidEmployee = {
    id : number;
    name: NonNullable<Employee>;
    salary : NonNullable<number>;
    department : string;
}

let emp1 : Employee = {id: 101, name: "Alice", salary: 100000, department: "fashion"};
console.log(emp1);

// NULL not allowed
// let emp2 : Employee = {id: 101, name: "Alice", salary: null, department: "fashion"};
