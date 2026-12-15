const input : unknown = "Hello";

// tell typeScript that value has type
const len = (input as string).length
// console.log(len);
// console.log(typeof input);
// console.log(typeof len);

const temp : unknown = 40;
const num = temp as number;
console.log(typeof num);

const numOfTemp = Number(temp);
console.log(typeof numOfTemp);

function shout(value : unknown) : string {
    if (typeof value === "string") return value.toUpperCase();
    else return "Not string";
}

// console.log(shout(temp));
// console.log(shout(numOfTemp));

const age = "25";
const newAge = age as unknown as string;
console.log(age);
console.log(`${newAge} | ${typeof newAge}`);

interface User {
    name : string,
    email : string 
}

const json = '{"name": "steph", "email": "lskdjf@gklja.com"}';
const user = JSON.parse(json) as User;