function calculateInterest(principal, rate, time) {
    return (principal * rate * time) / 100;
}

var interest = calculateInterest(123, 2, 10);
console.log(`Simple interest: $${interest}`);
console.log(`Total amount: $${interest + 123}`)