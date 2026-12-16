interface UserInterface {
    id : number,
    name : string
}

type UserType = {
    id : number,
    name : string
}

const user1 : UserInterface = {id: 240, name: "Walter"};
const user2 : UserType = {id: 300, name: "Dumbo"};

// interchangability is possible if interface and type have same STRUCTURE
const user3 : UserInterface = user2;
const user4 : UserType = user1;

console.log(user1);
console.log(user2);
console.log(user3);
console.log(user4);

interface Person {
    name: string
}

interface Employee extends Person {
    id: number
}

type PersonT = {
    name: string
}

type EmployeeT = {id: number} & PersonT;

const emp1 : Employee = {id: 99, name: "Emily"};
const emp2 : EmployeeT = {id: 100, name: "Bobby"};

console.log(emp1);
console.log(emp2);

// can we extend interface with a TYPE?
interface Manager extends PersonT {
    teams: string[]
}

const manager1 : Manager = {name: "Kesha", teams:["salvage", "engineering"]};
console.log(manager1);

// only types can use union
type id = string | number;
const id1 : id = "9898-M";
const id2 : id = 12093;

console.log(id1);
console.log(id2);

// literal union
type Status = "ACTIVE" | "INACTIVE" | "BANNED";
const status1 : Status = "ACTIVE";

// tuples
type Point = [x: number, y: number];
const source : Point = [0, 0];

console.log(source.keys());

// function type
type Greeter = (nameof: string) => string; 
const greet : Greeter = (name: string) => {
    return "Welcome, " + name;
}
console.log(greet("Marie"));

// read only interfaces
interface Order {
    readonly id: string,
    readonly createdAt: Date,
    status: "PENDING" | "SHIPPED" | "CANCELLED",
    notes?: string; // optional
}

const order1 : Order = {id: "UM121", createdAt: new Date(2026, 12, 16), status: "PENDING"};
console.log(order1);

order1.status = "SHIPPED";
order1.notes = "Checked";
console.log(order1);

// interface extending a type
interface Settings {
    theme: "LIGHT" | "DARK";
    formSize: number
}

const set1 : Settings = {
    theme: "LIGHT",
    formSize: 20
};

set1.formSize = 30;
console.log(set1.formSize);

// treated as read only within this function
function printSetting(setting : Readonly<Settings>) : void {
    // setting.formSize = 99;
}

printSetting(set1);
set1.formSize = 0;
