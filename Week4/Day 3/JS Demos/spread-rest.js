let marks = [80, 90, 100, 86, 74];

// Spread operator: expand array into individual elements
let copy = [...marks];

console.log(marks);
console.log(copy);

// combine 2 arrays with spread
let arr1 = [1, 2, 3, 4];
let arr2 = [10, 20, 30, 40];
let arr3 = [...arr1, ...arr2];

console.log(arr3);
console.log(`Maximum element in array: ${Math.max(...arr3)}`);

// Rest operator: collecting remaining arguments
function displayStudent(name, age, ...subjects) {
    console.log(name);
    console.log(age);
    console.log(subjects);
}
displayStudent("sldjkf", 13, "Math", "phys", "history", "eng");