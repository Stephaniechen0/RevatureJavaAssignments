function add(a, b) {
    console.log(a + b);
}

function sub(a, b) {
    console.log(a - b);
}

function mult(a, b) {
    console.log(a * b);
}

function div(a, b) {
    console.log(a / b);
}

function calculator(callback, a, b) {
    console.log("Calculator opened...");
    callback(a, b);
}

calculator(add, 1, 2);
calculator(sub, 1, 2);
calculator(mult, 1, 2);
calculator(div, 1, 2);