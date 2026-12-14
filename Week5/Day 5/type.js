"use strict";
let username = "Hello";
let age = 12;
console.log(username, age);
let flag = true;
console.log(flag);
function addNums(a, b) {
    return a + b;
}
let result = addNums(1, 2);
console.log(result);
// any type of data type
let data = 100;
data = "Heloo type";
console.log(data);
let value = "welcome";
console.log(value);
value = 100;
if (typeof value === "string") {
    console.log(value.toUpperCase());
}
else {
    console.log("Not a string.");
}
function display() {
    console.log("display");
}
display();
let uName = "Steph";
console.log(uName);
uName = null;
console.log(uName);
let newAge;
console.log(newAge);
newAge = 90;
console.log(newAge);
function throwError() {
    throw new Error("Something wrong");
}
throwError();
