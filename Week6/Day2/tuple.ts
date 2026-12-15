export {};

let person : [string, number] = ["walter", 44];

// destructuring tuple: one value to one variable
const [name, age] = person;

console.log(typeof person);
console.log(name);
console.log(age * 2);

// order of elements matter
// person [240, "Bob"];

type Point = readonly [x : number, y : number];
const origin : Point = [0, 0];

console.log(origin);

// can't reassign if constant
// origin = [1, 5];