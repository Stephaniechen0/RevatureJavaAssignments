// First-class functions can be stored in variables.
let multiplyByTwo = function (number) {
    return number * 2;
};

// They can be passed as arguments to another function.
function processNumber(number, operation) {
    let result = operation(number);
    console.log("Result:", result);
}

processNumber(5, multiplyByTwo);
processNumber(8, multiplyByTwo);

// They can also be returned by another function.
function createMultiplier(multiplier) {
    return function (number) {
        return number * multiplier;
    };
}

let multiplyByThree = createMultiplier(3);

console.log("Three times 4:", multiplyByThree(4));
console.log("Three times 10:", multiplyByThree(10));