class Employee {
    constructor(name, id, salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    getDetails() {
        console.log(`Name: ${this.name}, ID: ${this.id}, Salary: ${this.salary}`)
    }
}

class PermanentEmployee extends Employee {
    constructor(name, id, salary, bonus) {
        super(name, id, salary);
        this.bonus = bonus;
    }

    getDetails() {
        super.getDetails();
        console.log(`Bonus: ${this.bonus}`)
        console.log(`Total salary: ${this.salary + this.bonus}`)
    }
}
let emp = new Employee("Bob", 0, 12.33, 1.90);
emp.getDetails();

let permEmp = new PermanentEmployee("steph", 1, 100.23, 10.00);
permEmp.getDetails();