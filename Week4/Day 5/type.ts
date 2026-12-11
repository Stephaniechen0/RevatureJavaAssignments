let username : string = "Hello";
let age : number = 12;
console.log(username, age);

let flag : boolean = true;
console.log(flag);

function addNums(a : number, b : number) {
    return a + b;
}

let result = addNums(1, 2);
console.log(result);

// any type of data type
let data : any = 100;
data = "Heloo type";
console.log(data);

let value : unknown = "welcome";
console.log(value);

value = 100;
if (typeof value === "string") {
    console.log(value.toUpperCase());
} else {
    console.log("Not a string.");
}

function display() : void {
    console.log("display");
}

display();

// UNION
let uName : string | null = "Steph";
console.log(uName);
uName = null;
console.log(uName);

let newAge : number | undefined;
console.log(newAge);
newAge = 90;
console.log(newAge);

// never means function never successfully finishes/returns a value
function throwError() : never {
    throw new Error("Something wrong");
}
// throwError();

function display2(input : number | string) {
    console.log(input);
}

display2(123);
display2("hweorjklsdf");
