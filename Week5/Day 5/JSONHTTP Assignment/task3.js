const orderJSON = '{"orderId": 1042, "customer": {"name": "Ravi", "city": "Pune"},"items": [{"item": "Pen", "price": 20, "qty": 5},{"item": "Book", "price": 350, "qty": 2},{"item": "Bag", "price": 900, "qty": 1}]}';

let orderParsed = JSON.parse(orderJSON);

console.log(`Name: ${orderParsed.customer.name}, city: ${orderParsed.customer.city}`);

let subtotal = orderParsed.items.map((i) => `${i.item} x ${i.qty} = ${i.price * i.qty}`);
console.log(`Items: ${subtotal}`)

let total = orderParsed.items.reduce((tot, j) => tot + (j.price * j.qty), 0);
console.log(`Total amount: $${total}`)

orderParsed.status = "PLACED";
let placedOrder = JSON.stringify(orderParsed, null, 2);
console.log(placedOrder);

