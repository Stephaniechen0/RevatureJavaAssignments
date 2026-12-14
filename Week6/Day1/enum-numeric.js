"use strict";
var Roles;
(function (Roles) {
    Roles[Roles["Admin"] = 0] = "Admin";
    Roles[Roles["Manager"] = 1] = "Manager";
    Roles[Roles["QA"] = 2] = "QA";
    Roles[Roles["Developer"] = 3] = "Developer";
    Roles[Roles["User"] = 4] = "User";
})(Roles || (Roles = {}));
// console.log(Roles.Admin);
// console.log(Roles.Manager);
// console.log(Roles.Developer);
// console.log(Roles.User);
var HTTPStatusCode;
(function (HTTPStatusCode) {
    HTTPStatusCode[HTTPStatusCode["OK"] = 200] = "OK";
    HTTPStatusCode[HTTPStatusCode["NotFound"] = 404] = "NotFound";
    HTTPStatusCode[HTTPStatusCode["Server"] = 500] = "Server";
})(HTTPStatusCode || (HTTPStatusCode = {}));
// console.log(HTTPStatusCode.OK);
// console.log(HTTPStatusCode.NotFound);
// console.log(HTTPStatusCode.Server);
// console.log(Roles);
let myRole = Roles.Developer;
console.log(myRole);
function canDeploy(role) {
    return role <= Roles.Manager;
}
console.log(canDeploy(Roles.Admin));
console.log(canDeploy(Roles.QA));
// console.log(canDeploy(Roles.Tester));
// list all keys in enum
console.log(Object.keys(Roles));
