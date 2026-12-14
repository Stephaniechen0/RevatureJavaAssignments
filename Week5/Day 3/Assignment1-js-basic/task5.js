function factorial(num) {
    if (num == 0) {
        return 0;
    }

    var sum = 1;
    for (i = 1; i <= num; i++) {
        sum *= i;
    }
    return sum;
}

console.log(factorial(0));
console.log(factorial(10));