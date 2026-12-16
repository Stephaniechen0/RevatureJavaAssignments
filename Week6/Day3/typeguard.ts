// typeguard is a runtime check

// CASE 1: typeof === typeguard
function formatValue(value : string | number) {
    if (typeof value === "string") {
        return value.toUpperCase();
    } else {
        return value.toFixed();
    }
}

console.log(formatValue("String Type"));
console.log(formatValue(1971));

// CASE 2: instanceof
function describeError(error : unknown) : string {
    if (error instanceof TypeError) {
        return "TypeError: " + error.message;
    } else if (error instanceof Error) {
        return "Error: " + error.message;
    } else {
        return "Mystery";
    }
}

console.log(describeError(new TypeError("Wrong Type")));
console.log(describeError(new Error("Bad Error")));
console.log(describeError("No error"));

function formatDate(input : Date | string) : string {
    if (input instanceof Date) {
        return input.toDateString();
    } else {
        return input;
    }
}

console.log(formatDate(new Date(Date.now())));
console.log(formatDate("Hi"));

type Fish = {
    name: string,
    swim: () => string
}

type Bird = {
    name: string,
    fly: () => string
}

// CASE 3: IN operator
function move(animal : Fish | Bird) : string {
    if ("swim" in animal) {
        return animal.swim();
    } else if ("fly" in animal) {
        return animal.fly();
    } else {
        return "Not an animal we've seen.";
    }
}

console.log(move({
    name: "Red Snapper",
    swim: () => {
        return "Swish Swish";
    }
}))

console.log(move({
    name: "Crow",
    fly: () => {
        return "Caw Caw";
    }
}))


// CASE 4: Truthiness
function greet(name : string | undefined) : string {
    if (name) {
        return "Hello" + name;
    } else {
        return "Hello, guest.";
    }
}

console.log(greet(undefined));
console.log(greet("Alice"));
// empty string is falsy
console.log(greet(""));

// null is not string/undefined
// console.log(greet(null));

function showCount(count : number | undefined) : string {
    if (count) {
        return `${count}`;
    } else {
        return "No count";
    }
}

console.log(showCount(4));
console.log(showCount(undefined));
console.log(showCount(0));

// CASE 5: Array.isArray
function toList(input : string | string[]) : string[] {
    if (Array.isArray(input)) {
        return input;
    } else {
        return [input];
    }
}

console.log(toList("Plank"));
console.log(toList(["Array", "As", "Parameter"]));

console.log(typeof NaN);
console.log(3/0);
console.log(0/0);
// console.log(9/"Hello");
console.log(Number("Hello"));