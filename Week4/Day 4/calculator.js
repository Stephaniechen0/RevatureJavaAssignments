function add(a, b) {
    console.log("Addition called:");
    return (a + b);
}

function sub(a, b) {
    console.log("Subtraction called:");
    return (a - b);
}

function mult(a, b) {
    console.log("Multiplication called:");
    return (a * b);
}

function div(a, b) {
    console.log("Division called:");
    return (a / b);
}

function calculator(callback, a, b) {
    // console.log("Calculator opened...");
    let res = callback(a, b);
    return res;
}

console.log(calculator(add, 1, 2));
console.log(calculator(sub, 1, 2));
console.log(calculator(mult, 1, 2));
console.log(calculator(div, 1, 2));
