/* 
AI PROMPT:
You are an experienced javaScript developer. 
Write a program in javaScript that demos first-class functions. 
Explain and reason. Do not use complicated JS syntax.

RESPONSE:
Explanation: JavaScript functions are first-class values, meaning they can:\
Be assigned to a variable, such as multiplyByTwo.
Be passed to another function, such as processNumber.
Be returned from another function, such as createMultiplier.
In this example, createMultiplier(3) creates and returns a new function that multiplies numbers by 3.
*/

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