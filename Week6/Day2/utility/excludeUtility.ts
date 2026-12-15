export {};

type Status = "PENDING" | "APPROVED" | "REJECTED" | "CANCELLED";

type ActiveStatus = Exclude<Status, "CANCELLED">;
// type ActiveStatus = Exclude<Status, "CANCELLED" | "REJECTED">;

let status1 : ActiveStatus = "PENDING";
let status2 : ActiveStatus = "REJECTED";

// CANCELLED not allowed
// let status3 : ActiveStatus = "CANCELLED";