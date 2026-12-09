function myFunct(a, b) {
    return a / b;
}

const myFunctVal = myFunct(10, 20);
console.log(`Result: ${myFunctVal}`);

const square = function (x) {
    return x * x;
}

const squareVal = square(4);
console.log(squareVal);

function toCelsius(fahrenheit) {
    return (fahrenheit - 32) * 5 / 9;
}

let tempFahrenheit = 32;
console.log(`Temp in Celsius is ${toCelsius(tempFahrenheit)}`);

// Arrow Functions
const hello = () => { return "Hello World"; }
console.log(`hello: ${hello()}`);

// Arrow function with parameter
const hello1 = (val) => { return `Hello ${val}`; }
console.log(`hello1: ${hello1("Cognizant")}`);