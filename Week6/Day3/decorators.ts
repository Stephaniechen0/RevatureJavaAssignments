function EmployeeInfo(constructor: Function) {
    console.log("decorator has executed.");
    console.log("class name: " + constructor.name);
    console.log("employee class has been registered.");
}

function ExecutionLogger(originalMethod: any, context : ClassMethodDecoratorContext) {
    return function (this: any, ...args: any[]) {
        console.log("method decorator executed.");
        console.log("method name: " + String(context.name));
        console.log("argument count: " + args.length);
        console.log("arguments:", args);
    }
}

@EmployeeInfo
class Employee {
    id: number;
    name: string;
    department: string;
    
    constructor(id: number, name: string, department: string) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    @ExecutionLogger
    displayDetails() {
        console.log(`${this.id}, ${this.name}, ${this.department}`);
    }

    @ExecutionLogger
    changeDepartment(newDepartment: string) {
        this.department = newDepartment;
    }
}

const emp1 : Employee = new Employee(234, "sc", "sldjkf");
emp1.displayDetails();
emp1.changeDepartment("Admin");


