let myArray = [1, 2, 3, 4];
console.log(myArray);

// mutating methods, changes array content
console.log("=== MUTATING METHODS ===")

myArray.push(5);
console.log(myArray);

myArray.pop();
console.log(myArray);

myArray.shift();
console.log(myArray);

myArray.unshift(0);
console.log(myArray);

// replace 1 and 2 with 5
myArray.splice(1, 2, 5);
console.log(myArray);

myArray.sort((x, y) => y - x);
console.log(myArray);

myArray.reverse();
console.log(myArray);

// non-mutating
console.log("=== NON-MUTATING METHODS ===")

let myArray2 = [1, 2, 3, 4];
console.log(myArray);

let doubleArary = myArray2.map((x) => x * 2)
console.log(doubleArary);

let filtered = myArray2.filter((x) => x > 2)
console.log(filtered);

let sliced = myArray2.slice(1, 3)
console.log(sliced);

let myArray3 = [5, 6, 7, 8];
let concatArray = myArray2.concat(myArray3);
console.log(`${concatArray}`);

let reduced = myArray2.reduce((sum, y) => sum + y, 0);
console.log(reduced);

let res = myArray.find((x) => x > 2);
console.log(res);

let randomArray = [12, 4, 1, 545, 6, 1];

let toSortedArray = randomArray.toSorted((x, y) => y - x);
console.log(toSortedArray);

let toReversedArray = randomArray.toReversed((x, y) => y - x);
console.log(toReversedArray);