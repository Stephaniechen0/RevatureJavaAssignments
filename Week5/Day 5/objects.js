"use strict";
class person {
    name = "";
    age = 0;
    displayDetails = () => {
        console.log(this.name);
    };
}
let myPerson = new person();
myPerson.name = "bob";
myPerson.age = 100;
console.log(`Name: ${myPerson.name}, Age: ${myPerson.age}`);
myPerson.name = "charlie";
myPerson.age = 34;
// myPerson.phoneNumber = 1113330000;       // Not allowed
console.log(`Name: ${myPerson.name}, Age: ${myPerson.age}`);
myPerson.displayDetails();
