export {};

interface Employee {
    id : number;
    name : string;
    salary : number;
    department : string;
}

const emp1 : Employee = {id: 101, name: "Alice", salary: 100000, department: "fashion"};
console.log(emp1);

// application of partial
function updateEmployee(update : Partial<Employee>) : Employee {
    return{... emp1, ...update};
}

const updatedEmp1 = updateEmployee({salary: 99999});
console.log(updatedEmp1);

const updatedEmp2 = updateEmployee({name: "Marisa", department: "Engineering"});
console.log(updatedEmp2);