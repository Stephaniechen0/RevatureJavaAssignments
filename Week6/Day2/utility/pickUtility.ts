export {};

interface Employee {
    id : number;
    name : string;
    salary : number;
    department : string;
}

const emp1 : Employee = {id: 101, name: "Alice", salary: 100000, department: "fashion"};

type PickedEmployee = Pick<Employee, "id" | "name">;

const emp2 : PickedEmployee = {id: 300, name: "Michael"};

console.log(emp2);