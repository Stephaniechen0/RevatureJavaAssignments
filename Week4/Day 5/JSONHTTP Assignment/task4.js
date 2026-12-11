const stock = {
    pen: 10,
    book: 3,
    bag: 0
};

function checkStock(item, qty) {
    return new Promise(function(resolve, reject) {
        setTimeout(() => {
            if (qty <= stock[item]) {
                resolve(`${qty} ${item}(s) available`);
            } else {
                reject(`Out of stock: ${item}`);
            }
        }, 1000);
    });
}

console.log("Checking stock ...")

checkStock("pen", 100)
    .then(result => console.log(result))
    .catch(error => console.log(error))
    .finally(() => console.log("Stock check complete"));

checkStock("pen", 1)
    .then(result => console.log(result))
    .catch(error => console.log(error))
    .finally(() => console.log("Stock check complete"));

/* 
checking stock
checkStock calls: 100 -> 1
    finally for each
*/