var x = 1;
console.log(x);
if (true) {
    var x = 2;
    console.log(x);
}
console.log(x);

// block level scope
let y = 10;
console.log(y);
if (true) {
    let y = 20;
    console.log(y);
}
console.log(y);

console.log("=== DATATYPES ===");

let n = 123;
console.log(n);
let m = 123.123;
console.log(m);

// dividing by 0 returns infinity
console.log(n/0);

// dividing strings/non numbers returns NotANumber NaN
console.log("Jamie"/0);

let str = "Hello";
let str2 = "Hello";
let str3 = `Embedding ${str2}`;
console.log(str3);

let b = true;
let c = false;
console.log(`b: ${b}, c: ${c}`)

let d = 2 > 3;
console.log(d);

let h = null;
console.log(h);

console.log(typeof undefined);
console.log(typeof str);
console.log(typeof 10n);
console.log(typeof true);
console.log(typeof null);