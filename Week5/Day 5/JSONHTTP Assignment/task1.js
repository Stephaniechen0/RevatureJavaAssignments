let product = {
    id: 0,
    name: "Logitech Mouse",
    price: 50.00,
    inStock: true,
    tags: ["electronics", "computer"],
    createdOn: new Date(),
    discount: undefined,
    getLabel() {
        return this.name + ": $" + this.price
    }
}

let strData = JSON.stringify(product);
console.log(strData);

let parseData = JSON.parse(strData);
console.log(parseData);

/*
getLabel() is removed because JSON.stringify() doesn't serialize functions.
Discount is removed because JSON.stringify() ignores undefined.
createdOn is removed because parse can't convert back into Date object, remains a string.
*/