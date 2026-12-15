export {};

interface Employee {
    id : number;
    name : string;
    salary : number;
    department : string;
}

type OmittedEmployee = Omit<Employee, "department">;

// error: unknown parameter
// const emp1 : OmittedEmployee = {id: 900, name: "Kira", salary: 900000, department: ""};
const emp1 : OmittedEmployee = {id: 900, name: "Kira", salary: 900000};
console.log(emp1);
