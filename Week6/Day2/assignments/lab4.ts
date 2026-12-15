export {};

interface Customer {
    id : number;
    name : string;
    email : string;
    password : string;
}

type PickedCustomer = Pick<Customer, "name" | "email">;
type OmitCustomer = Omit<Customer, "password">;

const cust1 : PickedCustomer = {name: "Steph", email: "email@gmail.com"};
const cust2 : OmitCustomer = {id: 1, name: "StephAgain", email: "email@again.com"};

// const cust2 : OmitCustomer = {id: 1, name: "StephAgain", email: "email@again.com", password: "secret"};

console.log(cust1);
console.log(cust2);
