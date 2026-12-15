// promise is data type that is not initialized with value
// assigns value later

// Awaited<T> extract resolved value type from Promise
function getEmployeeName() : Promise<string> {
    return Promise.resolve("Jace");
}

type EmployeeName = Awaited<ReturnType<typeof getEmployeeName>>;

let name1 : EmployeeName = "Lily";
console.log(name1);
console.log(typeof name1);