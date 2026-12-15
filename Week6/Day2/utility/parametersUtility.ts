// Parameters<T> extract parameters of function
// returns tuple (each element has its own datatype)
function employeeDetails(id : number, name : string, salary : number, department : string) {
    console.log(`id: ${id}, name: ${name}, salary: $${salary}, department: ${department}`);
}

type EmployeeParameter = Parameters<typeof employeeDetails>;

let emp : EmployeeParameter = [100, "steph", 90000, "finance"];
console.log(emp);

// no swaps allowed
// let emp : EmployeeParameter = [100, 90000, "steph", "finance"];

