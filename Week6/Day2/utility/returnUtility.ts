export {};

// retrieve return type of function
function getEmployeeName() : string {
    return "AnyName";
}

type EmployeeName = ReturnType<typeof getEmployeeName>;
console.log(typeof getEmployeeName);

let name1 : EmployeeName = "Gordon";
console.log(typeof name1);

function getSalary() : number {
    return 9999;
}

type Salary = ReturnType<typeof getSalary>;
console.log(typeof getSalary);

let salary1 : Salary = 90000;
console.log(typeof salary1);

// let salary2 : Salary = null;
