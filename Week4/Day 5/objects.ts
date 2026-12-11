class person {
    name : string = "";
    age : number = 0;

    displayDetails : Function = () => {
        console.log(this.name);
    }
}

let myPerson : person = new person();
myPerson.name = "bob";
myPerson.age = 100;

console.log(`Name: ${myPerson.name}, Age: ${myPerson.age}`);

myPerson.name = "charlie";
myPerson.age = 34;
// myPerson.phoneNumber = 1113330000;       // Not allowed
console.log(`Name: ${myPerson.name}, Age: ${myPerson.age}`);

myPerson.displayDetails();

let product : {
    productId : number;
    productName : string;
    price : number;
} = {
    productId : 100,
    productName : "M&Ms",
    price : 10
};

console.log(product)