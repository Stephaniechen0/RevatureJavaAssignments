function operations(arr) {
    console.log(`SUM: ${arr.reduce((total, x) => total + x, 0)}`);
    console.log(`LARGEST: ${Math.max(...arr)}`);
    console.log(`EVENS ONLY: ${arr.filter((x) => x % 2 == 0)}`);
}

operations([1, 2, 3, 4, 5, 8, 10]);