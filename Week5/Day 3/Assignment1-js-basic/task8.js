function countVowels(str) {
    var splitString = str.split("");
    var vowelStrings = splitString.filter((x) => x == "a" || x == "A" || x == "e" || x == "E" || x == "i" || x == "I" || x == "o" || x == "O" || x == "u" || x == "U");
    console.log(`Number of vowels: ${vowelStrings.length}`);
    console.log(`New string: ${vowelStrings.join("")}`);
}

countVowels("HellooooHayHiiUUzzzzz!");