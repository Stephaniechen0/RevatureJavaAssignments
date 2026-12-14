// callback function
function greet() {
    console.log("Hello JS");
}

// higher-order function accepts callback function as parameter
function process(callback) {
    console.log("Process started");
    callback();
}

process(greet);