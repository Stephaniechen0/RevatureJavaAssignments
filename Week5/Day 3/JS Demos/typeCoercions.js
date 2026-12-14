console.log("=== IMPLICIT COERCION ===");

let three = 3;
let abc = "abc";

let res = three + abc;
console.log(res);

let x = "50";
let y = 10;

// + sign for concat, -*/ for arithmetic
let sum = x + y;
let diff = x - y;
let prod = x * y;
let div = x / y;
console.log(`sum: ${sum}`);
console.log(`diff: ${diff}`);
console.log(`prod: ${prod}`);
console.log(`div: ${div}`);

let b = true;
let z = 4;
let res2 = b + z;
console.log(res2);
console.log(`Type of boolean + number: ${typeof res2}`);

console.log("=== EXPLICIT COERCION ===");

let str = "100";
let num = Number(str);
console.log(`Type of str: ${typeof str}`);
console.log(`Type of num: ${typeof num}`);
console.log(num);

let marks = 50;
let marksStr = String(marks);
console.log(`Type of marks: ${typeof marks}`);
console.log(`Type of marksStr: ${typeof marksStr}`);
console.log(marksStr);

let bNum = 1;
let boolVal = Boolean(bNum);
console.log(`Type of bNum: ${typeof bNum}`);
console.log(`Type of boolVal: ${typeof boolVal}`);
console.log(boolVal);
