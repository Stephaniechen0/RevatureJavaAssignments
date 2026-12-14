export {};

enum Direction {
    Up,
    Down,
    Left,
    Right
}

console.log(Direction.Up + " " + Direction.Down + " " + Direction.Left + " " + Direction.Right);

enum Priority {
    Low = 1,
    Medium,
    High
}

enum HttpStatus {
    OK = 200,
    NotFound = 404,
    ServerError = 500
}

console.log(Priority.Low + " " + Priority.Medium + " " + Priority.High + " | " + HttpStatus.NotFound);

console.log(Direction[2]);
console.log("Saved value 3 means: " + Priority[3]);

function isUrgent(priority : Priority) : boolean {
    if (priority >= 3) {
        return true;
    } else {
        return false;
    }
}

console.log(isUrgent(Priority.Low) + " " + isUrgent(Priority.High));

enum OrderStatus {
    Pending = "PENDING", 
    Shipped = "SHIPPED",
    Delivered ="DELIVERED"
}

let status : OrderStatus = OrderStatus.Pending;
status = OrderStatus.Shipped;
// status = "SHIPPED";
console.log(status);

function getMessage(s : OrderStatus) : string {
    switch (s) {
        case OrderStatus.Pending:
            return "Your order is being prepared";
        case OrderStatus.Shipped:
            return "Your order is on the way";
        case OrderStatus.Delivered:
            return "Your orderhas arrived";
    }
}

console.log(getMessage(OrderStatus.Shipped));

console.log(Object.values(OrderStatus));
console.log(Object.keys(Direction));
console.log(Object.keys(Direction).filter(key => isNaN(Number(key))));

function toOrderStatus(input : string) : OrderStatus | undefined {
    switch(input) {
        case "PENDING": return OrderStatus.Pending;
        case "SHIPPED": return OrderStatus.Shipped;
        case "DELIVERED": return OrderStatus.Delivered;
        default: return undefined;
    }
}

console.log("DELIVERED");
console.log("LOST");

/*
numeric enum: easier to filter through, actual number values/auto values
string enum: descriptive values
*/