function login(username) {
    return new Promise((resolve, reject) => {
        setTimeout(() => {
            if (username == "") {
                reject("Username cannot be empty");
            } else {
                resolve({
                    id: 1,
                    name: username
                });
            }
        }, 500);
    });
}

login("Stephanie")
    .then(user => console.log(user))
    .catch(error => console.log(error))
    .finally(() => console.log("Done."));

login("")
    .then(user => console.log(user))
    .catch(error => console.log(error))
    .finally(() => console.log("Done."));

function getCart(user) {
    return new Promise((resolve, reject) => {
        setTimeout(() => {
            if (user) {
                resolve([
                    { item: "Pen", price: 20, qty: 5 },
                    { item: "Book", price: 350, qty: 2 },
                    { item: "Bag", price: 900, qty: 1 }
                ]);
            } else {
                reject("User is not valid.");
            }
        }, 500);
    });
}

let user = { id: 1, name: "Stephanie" };
getCart(user)
    .then(cart => console.log(cart))
    .catch(error => console.log(error))
    .finally(() => console.log("Done."));
getCart("")
    .then(cart => console.log(cart))
    .catch(error => console.log(error))
    .finally(() => console.log("Done."));

function placeOrder(cart) {
    return new Promise((resolve, reject) => {
        setTimeout(() => {
            if (cart) {
                let numItems = cart.reduce((total, item) => total + item.qty, 0);
                let totalPrice = cart.reduce(
                    (total, item) => total + (item.price * item.qty),
                    0
                );
                resolve(`Order placed successfully!\tNumber of items: ${numItems}\tTotal: $${totalPrice}`);
            } else {
                reject("Cart not valid.");
            }
        }, 500);
    });
}

placeOrder([
    { item: "Pen", price: 20, qty: 5 },
    { item: "Book", price: 350, qty: 2 },
    { item: "Bag", price: 900, qty: 1 }
])
    .then(receipt => console.log(receipt))
    .catch(error => console.log(error))
    .finally(() => console.log("Done."));

placeOrder()
    .then(receipt => console.log(receipt))
    .catch(error => console.log(error))
    .finally(() => console.log("Done."));