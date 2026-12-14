let myPromise = new Promise(function(resolve, reject) {
    let payment = true;
    if (payment) {
        resolve("payment success");
    } else {
        reject("payment failed");
    }
});

myPromise
    .then(function(result) {
        console.log(result)
    })
    .catch(function(error) {
        console.log(error);
    });
console.log("payment in progress");

// no promise used
let payment = true;
if (payment) {
    console.log("payment success");
} else {
    console.log("payment failed");
}
console.log("payment in progress NO PROMISE");