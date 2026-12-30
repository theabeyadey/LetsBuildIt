//JavaScript Data Types

//1. Integers
//2. Real Numbers
//3. Strings
//4. Booleans
//5. No Values
//6. Undefined
//7. Objects
//8. Arrays

//object
let book = {topic: "JavaScript", edition: 7};

//where book and edition are properties while JavaScript and 7 are values

console.log(book.topic);
console.log(book.edition);
console.log(book["topic"]);
console.log(book["edition"]);

console.log("Book Topic:", book.topic);
console.log("Book Edition", book.edition);

book.author = "Abiodun";

console.log(book);

//Object with arrays as properties

let data = {
    trialOne: [3, 5, 7, 9],
    trialTwo: [1, 3, 6, 8]
};

let dataPro = {
    trialOne: [[3, 5], [7, 9]],
    trialTwo: [[1, 3], [6, 8]]
};

console.log(data);
console.log(dataPro);
