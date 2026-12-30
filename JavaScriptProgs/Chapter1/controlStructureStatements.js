//JavaScript Control Statements

function absoluteValue(numberOne) {
    if (numberOne > 0) {
        return numberOne * 5;
    }
    else {
        return -(numberOne * 5);
    }
}
console.log(absoluteValue(100));
console.log(absoluteValue(5) === absoluteValue(-5));


//Looping an Array (for loop)

function sum(array) {
    let sum = 0;
    for(let x of array) {
        sum += x;
    }
    return sum;
}
const primes =[1, 5, 6, 9, 4];
console.log(sum(primes));


//While loop

function factorial(number) {
    let product = 1;
    while(number > 1) {
        product *= number;
        number--
    }
    return product;
}
console.log(factorial(5));

//For loop

function factoriall(number) {
    let initialFacto = 1
    for (let count = 1; count <= number; count++) {
        initialFacto = initialFacto * count
    }
    return initialFacto;
}
console.log(factoriall(4))
