export {};

interface Employee {
    id : number;
    name : string;
    salary : number;
    department : string;
}

const emp1 : Readonly<Employee> = {id: 101, name: "Alice", salary: 100000, department: "fashion"};
console.log(emp1);
console.log(emp1.id);
console.log(emp1.name);
console.log(emp1.salary);
console.log(emp1.department);