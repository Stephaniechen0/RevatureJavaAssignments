let given1 = 5;
let given2 = 4;
let given3 = 5;

if (given1 > given2 && given1 > given3) {
    console.log("First number is greatest.")
} else if (given2 > given1 && given2 > given3) {
    console.log("Second number is greatest.")
} else if (given3 > given2 && given3 > given1){
    console.log("Third number is greatest.")
} else if (given3 > given2 && given3 == given1){
    console.log("First and third numbers are greatest.")
} else if (given2 > given1 && given2 == given3){
    console.log("Second and third numbers are greatest.")
} else if (given1 > given3 && given1 == given2){
    console.log("First and second numbers are greatest.")
}