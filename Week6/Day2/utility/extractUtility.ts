export {};

type Status = "PENDING" | "APPROVED" | "REJECTED" | "CANCELLED";

type ApprovedStatus = Extract<Status, "APPROVED">;

let status1 : ApprovedStatus = "APPROVED";
console.log(status1);

// only APPROVED is extracted
// let status2 : ApprovedStatus = "CANCELLED";
