function marks(grade) {
    switch (true) {
        case (grade >= 90):
            return "A.";
        case (grade >= 75):
            return "B.";
        case (grade >= 50):
            return "C.";
        default:
            return "Fail.";
    }
}

console.log(marks(100));
console.log(marks(89));
console.log(marks(51));
console.log(marks(49));