export {};

interface Product {
    id : number;
    name : string;
    price : number;
    category : string;
}

type ProductKeys = keyof Product; 

const product: Product = {
    id: 1,
    name: "Laptop",
    price: 55000,
    category: "Electronics"
};

function displayProductProperty(object: Product, key : ProductKeys) {
    console.log(object[key]);
}

console.log("Product Property: id");
displayProductProperty(product, "id");
console.log();
console.log("Product Property: name");
displayProductProperty(product, "name");
console.log();
console.log("Product Property: price");
displayProductProperty(product, "price");
console.log();
console.log("Product Property: category");
displayProductProperty(product, "category");

// not allowed, brand doesn't work
// displayProductProperty(laptop, "brand");






