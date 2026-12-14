function isValidJSON(text) {
    try {
        let strJSON = JSON.parse(text);
        console.log("Valid JSON:", strJSON);
        return true;
    } catch (error) {
        console.log(error.message);
        return false;
    }
}

isValidJSON('{"name": "Asha", "age": 25}');
isValidJSON("{'name': 'Asha'}");
isValidJSON('{"name": "Asha", "age": 25,}');
isValidJSON('[1, 2, 3]');
isValidJSON('{name: "Asha"}');