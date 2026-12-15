"use strict";
function displayAny(value) {
    return value;
}
const result1 = displayAny(1);
console.log(result1);
function display(value) {
    return value;
}
const r1 = display(2);
const r2 = display("hoiii");
const r3 = display(true);
const r4 = display(2);
// infers to datatype
console.log(r4);
function getFirst(items) {
    return items[0];
}
console.log(getFirst([1, 2, 3]));
console.log(getFirst(["Q", "R", "E"]));
console.log(getFirst([true, false, false]));
function combine(first, second) {
    return [first, second];
}
const student = combine("Alice", 20);
const employee = combine(101, "Mike");
console.log(student);
console.log(employee);
function getLengthOfPastArray(arr) {
    return arr.length;
}
console.log(getLengthOfPastArray([1, 2, 3]));
console.log(getLengthOfPastArray(["Q", "R", "E"]));
console.log(getLengthOfPastArray([true, false, false]));
