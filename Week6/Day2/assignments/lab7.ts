export {};

interface LibraryItem {
    id : number;
    title : string;
    author : string;
    copies : number;
    isbn? : string;
}

type NewItem = Omit<LibraryItem, "id">;
type ItemUpdate = Partial<NewItem>;
type ItemSummary = Pick<LibraryItem, "title" | "author">;
type CatalogRecord = Readonly<Required<LibraryItem>>;

type Loan = [
    itemId: number,
    borrower: string,
    days: number
];

const inventory: LibraryItem[] = [];
let nextId = 1;

function addItem(item : NewItem) : void {
    inventory.push({id: nextId, ...item});
    nextId++;
}

function updateItem(id : number, changes: ItemUpdate) {
    const index = inventory.findIndex(item => item.id === id);

    if (index == -1) {
        console.log("Not found.");
    }
    return inventory[index] = {...inventory[index], ...changes};
}

function getField<K extends keyof LibraryItem>(item : LibraryItem, key : K) : LibraryItem[K] {
    return item[key];
}

function toSummary(item : LibraryItem) : ItemSummary {
    return { title: item.title, author: item.author }; 
}

function toCatalogRecord(item: LibraryItem): CatalogRecord {
    return { ...item, isbn: item.isbn ?? "N/A" };
}

let item1 : NewItem = {
    title: "Clean Code", 
    author: "Robert C. Martin",
    copies: 3,
    isbn: "12312312312"
};
addItem(item1);

let item2 : NewItem = {
    title: "Refactoring", 
    author: "Martin Fowler",
    copies: 2,
    isbn: "6786788886"
};
addItem(item2);

console.log("Inventory:");
console.log(`${getField(inventory[0], "id")}. "${getField(inventory[0], "title")}" by ${getField(inventory[0], "author")} (${getField(inventory[0], "copies")} copies)`);
console.log(`${getField(inventory[1], "id")}. "${getField(inventory[1], "title")}" by ${getField(inventory[1], "author")} (${getField(inventory[1], "copies")} copies)`);

console.log();

const updated = updateItem(2, { copies: 5 });
console.log(`Updated copies of ${updated?.title}: ${updated?.copies}`)

const loans : Loan[] = [
    [1, "Amit", 14],
    [2, "Priya", 7]
];

console.log();

console.log("Loans:");
loans.forEach(([itemId, borrower, days]) => {
    const item = inventory.find(item => item.id === itemId);

    if (item) {
        console.log(`${borrower} borrowed "${item.title}" for ${days} days`);
    }
});

console.log();

const record = toCatalogRecord(inventory[1]);
console.log(`Catalog Record: ${record.id} | ${record.title} | ISBN: ${record.isbn}`);


