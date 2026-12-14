export {};

class Book {
    title : string = "";
    author : string = "";

    constructor(title : string, author : string) {
        this.title = title;
        this.author = author;
    }

    getInfo() : string {
        return `${this.title} by ${this.author}`
    }
}

let b = new Book("Blah", "AuthorBlah");
console.log(b.getInfo());

class LibraryMember {
    readonly memberId : string = "";
    private borrowedCount : number = 0;

    constructor(memberId : string) {
        this.memberId = memberId
    }

    borrow() {
        if (this.borrowedCount >= 3) {
            console.log("Limit reached: you can borrow only 3 books");
        } else {
            this.borrowedCount++;
        }
    }

    getBorrowedCount() : number {
        return this.memberId + " has borrowed " + this.borrowedCount;
    }
}

let member = new LibraryMember("M-101");
member.borrow();
member.borrow();
member.borrow();
member.borrow();
console.log(member.getBorrowedCount());
// member.memberId = "asdfasdf";
// console.log(member.borrowedCount);

class Laptop {
    public brand : string = "";
    private price : number = 0;

    constructor(brand : string, price : number) {
        this.brand = brand;
        this.price = price;
    }

    priceAfterDiscount(percent : number) : number {
        return this.price - (this.price * percent);
    }
}

let lap = new Laptop("Dell", 50000);
console.log(lap.brand + " after 10% discount: " + lap.priceAfterDiscount(0.10));

class Result {
    private _score = 0;

    setScore(value : number) {
        if (value < 0 || value > 100) {
            console.log(`Invalid score: ${value}`);
        } else {
            this._score = value;
        }
    }

    getGrade() : string {
        if (this._score >= 90) {
            return "A";
        } else if (this._score >= 75) {
            return "B";
        } else if (this._score >= 50) {
            return "C";
        } else {
            return "F";
        }
    }
}

let res = new Result();
res.setScore(120);
res.setScore(82);
console.log("Grade: " + res.getGrade());

class IdGenerator {
    static nextId = 1;

    static generate() : string {
        let temp = this.nextId;
        this.nextId += 1;
        return `EMP-${temp}`;
    }
}

console.log(IdGenerator.generate());
console.log(IdGenerator.generate());
console.log(IdGenerator.generate());

class Employee {
    name : string = "";
    salary : number = 0;

    constructor(name : string, salary : number) {
        this.name = name;
        this.salary = salary;
    }

    describe() {
        return `${this.name} earns $${this.salary}`;
    }
}

class Manager extends Employee {
    teamSize : number = 0;

    constructor(name : string, salary : number, teamSize : number) {
        super(name, salary);
        this.teamSize = teamSize;
    }

    describe(): string {
        return super.describe() + " and manages " + this.teamSize + " people"
    }
}

let emp = new Employee("Bob", 123000.22);
let man = new Manager("Job", 999999.22, 5);
console.log(emp.describe());
console.log(man.describe());

abstract class Vehicle {
    name : string = "";

    constructor(name : string) {
        this.name = name;
    }

    abstract wheels() : number;

    info() : string {
        return `${this.name} has ${this.wheels()} wheels`;
    }
}

class Car extends Vehicle {
    wheels() : number {
        return 4;
    }
}

class Bike extends Vehicle {
    wheels() : number {
        return 2;
    }
}

const vehicles : Vehicle[] = [new Car("Car"), new Bike("Bike")];
vehicles.forEach(vehicle => console.log(vehicle.info()));
// const veh = new Vehicle("Test");

interface Payable {
    pay(amount : number) : string;
}

class UpiPyament implements Payable {
    UPIid : string = "";

    constructor(UPIid : string) {
        this.UPIid = UPIid;
    }

    pay(amount : number) : string {
        return `Paid ${amount} using UPI (${this.UPIid})`;
    }
}

class CardPayment implements Payable {
    fourDigits : string = "";

    constructor(fourDigits : string) {
        this.fourDigits = fourDigits;
    }

    pay(amount : number) : string {
        return `Paid ${amount} using card ending ${this.fourDigits}`;
    }
}

let upi = new UpiPyament("asha@Bank");
let card = new CardPayment("1234");
console.log(upi.pay(500));
console.log(card.pay(500));

/*
abstract class: template that child classes must have + can implement inside
interface: template that child classes must have
*/