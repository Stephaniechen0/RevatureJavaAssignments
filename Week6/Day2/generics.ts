function displayAny(value : any) {
    return value;
}

const result1 = displayAny(1);
console.log(result1);

function display<T>(value : T) : T {
    return value;
}

const r1 = display<number>(2);
const r2 = display<string>("hoiii");
const r3 = display<boolean>(true);
const r4 = display(2);

// infers to datatype
console.log(r4);

function getFirst<T>(items: T[]) : T | undefined {
    return items[0];
}

console.log(getFirst([1, 2, 3]));
console.log(getFirst(["Q", "R", "E"]));
console.log(getFirst([true, false, false]));

function combine<T, U>(first : T, second : U): [T, U] {
    return [first, second];
}

const student = combine<string, number>("Alice", 20);
const employee = combine<number, string>(101, "Mike");

console.log(student);
console.log(employee);

function getLengthOfPastArray<T>(arr : T[]) : number {
    return arr.length;
}

console.log(getLengthOfPastArray<number>([1, 2, 3, 4]));
console.log(getLengthOfPastArray<string>(["Q", "R"]));
console.log(getLengthOfPastArray<boolean>([true, false, false]));

function getLongest<T extends {length : number}>(first : T, second : T) : T {
    return first.length > second.length ? first : second;
}

console.log(getLongest("Three", "Two"));
console.log(getLongest([5, 6, 7], [1, 2]));

// not allowed
// console.log(getLongest(true, false));

class Box<T> {
    private value : T;
    
    constructor(value : T) {
        this.value = value;
    }

    getValue() : T {
        return this.value;
    }
}

const boxedString : Box<string> = new Box("HelloBox");
console.log(boxedString);
console.log(boxedString.getValue());

const boxedNum : Box<number> = new Box(1);
console.log(boxedNum);
console.log(boxedNum.getValue());

const boxedBool : Box<boolean> = new Box(true);
console.log(boxedBool);
console.log(boxedBool.getValue());

interface Container<T = string> {
    value : T;
}

const stringContainer : Container = {value : "someString"};
console.log(stringContainer.value);

const numberContainer : Container<number> = {value: 1};