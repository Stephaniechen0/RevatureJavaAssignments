export {};

interface Book {
    id : number;
    title : string;
    author : string;
    price : number;
}

type UpdateBook = Partial<Book>;

const bookObj : UpdateBook = {
    id : 1,
    title : "Some Book Name",
    author : "Random author",
    price : 10000
};

console.log("Original Book Price : " + bookObj.price);

const updateObj : UpdateBook = {
    price : 1
};

console.log("Updated Book Price : " + updateObj.price);