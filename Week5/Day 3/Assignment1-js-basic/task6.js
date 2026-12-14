function reversal(str) {
    var splitString = str.split("");
    var reversedSplit = splitString.toReversed();
    return reversedSplit.join("");
}

console.log(reversal("Hello!!"));