enum Roles {
    Admin,
    Manager,
    QA,
    Developer,
    User
}

// console.log(Roles.Admin);
// console.log(Roles.Manager);
// console.log(Roles.Developer);
// console.log(Roles.User);

enum HTTPStatusCode {
    OK = 200,
    NotFound = 404,
    Server = 500
}

// console.log(HTTPStatusCode.OK);
// console.log(HTTPStatusCode.NotFound);
// console.log(HTTPStatusCode.Server);

// console.log(Roles);

let myRole : Roles = Roles.Developer;
console.log(myRole);

function canDeploy(role : Roles) {
    return role <= Roles.Manager;
}

console.log(canDeploy(Roles.Admin));
console.log(canDeploy(Roles.QA));
// console.log(canDeploy(Roles.Tester));

// list all keys in enum
console.log(Object.keys(Roles));