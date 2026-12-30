//JavaScript Methods

const objectCalculator = {
    brand: 'Casio',
    power: function(base, exponential) {
        return base ** exponential
    },
    additionOfNumbers: function(numberOne, numberTwo) {
        return numberOne + numberTwo;
    }
};

console.log(objectCalculator.power(6, 2));

let numbers = [];
const arrayObject = objectCalculator.additionOfNumbers(7,8);
console.log(arrayObject);


//JavaScript Built-in Methods

let number = [];
number.push(1,2,3);     //push Built-in method
//console.log(number);

number.reverse();
console.log(number);

//Creating a method

const data = {
    trialOne: [3, 5, 7, 9],
    trialTwo: [1, 3, 6, 8],

    trialNumbers: function() {
        let trial1 = this.trialOne[0];
        let trial2 = this.trialTwo[1];
        let trial3 = this.trialOne[2];
        let trial4 = this.trialTwo[3];

        return Math.sqrt((trial1 * trial2) + (trial3 * trial4));        //Math Built in method
    }
};
console.log(data.trialNumbers());


//Method Definitions (Methods: A Deeper Look)


//Method 1: Function Expression
const student = {
    study: function() {
        console.log("Studying...");
    }
};
student.study();


//Method 2: Method Shorthand (method without function keyword)
const studentOne = {
    studyOne() {
        console.log("Studying One...");
    }
};
studentOne.studyOne();


//Method 3: Adding method later to an existing object
const studentTwo = {
    name: "Nayla"
};
studentTwo.studyTwo = function() {
    console.log("Studying Two...");
};
studentTwo.studyTwo();


//Method 3: Method by arrow function
const studentThree = {
    studyThree: () => console.log("Studying Three...")
};
studentThree.studyThree();

//
const person = {
    name: "Abiodun",

    greet: function() {
        console.log("Hello " + this.name + "!");
    }
};
person.greet();



//Method Parameters and Arguments


//1
const princess = {
    greetPrincess(RoyalName) {
        console.log("Good Morning, " + RoyalName);
    }
};
princess.greetPrincess("Nayla");


//2
const calculator = {
    numberProduct(numberOne, numberTwo) {
        return numberOne * numberTwo;
    }
};

console.log(calculator.numberProduct(8, 9));
console.log(`Product of Numbers: ${calculator.numberProduct(8, 9)}`);


//Understanding "this"

const human = {
    huName: "Idera",
    
    introduce() {
        console.log(`My name is ${this.huName}`);
    }
};
human.introduce();


//Changing object properties with this
const account = {
    balance: 100000,
    
    deposit(amount) {
        this.balance += amount;
        return this.balance;
    }
};
console.log(`Balance: ${account.deposit(500000)}`);


//Methods calling other Methods
const casioCalculator = {
    square(calnumber) {
        return calnumber * calnumber;
    },

    doubleSquare(calnumber) {
        return this.square(calnumber) * 2;
    }
};
console.log(`Double Square: ${casioCalculator.doubleSquare(4)}`);

//
const humanBeing = {
    humanName: "Ada",

    salute() {
        return this.humanName
    }
};
const sayHi = humanBeing.salute();
console.log(sayHi);


//Built-in JavaScript Methods
const text = "Good Morning, Aminat";

console.log(text.toUpperCase());
console.log(text.toLowerCase());
console.log(text.includes("Aminat"));
console.log(text.slice(0, 4));
console.log(text.replace("Aminat", "Lovie"));
console.log(text.split());
console.log(text.startsWith("Good"));
console.log(text.endsWith("Lovie"));

//trim
let oruko = "  JOANA  ";
oruko = oruko.trim().toLowerCase();
console.log(oruko);



//Array Methods (Adding and removing items)
const fruits = ["Apple", "Mango", "Orange"];

console.log(fruits);

fruits.push("Cucumber");
console.log(fruits);

fruits.pop();
console.log(fruits);

fruits.unshift("Pear");
console.log(fruits);

fruits.shift();
console.log(fruits);


//
const numbrs = [10, 20, 30, 40];
console.log(numbrs.includes(30));
console.log(numbrs.indexOf(20));

const nombers = [20, 25, 30, 35, 40];
console.log(nombers.slice(1, 4));   //The ending index is excluded. The original array stays unchanged.
console.log(nombers.splice(1, 4));  // changes the original array.


//forEach
//Runs a function for each element.
//If you only want to display each element, use forEach()
const naymes = ["Adaobi", "Mary-Jane", "Anastasia"];
naymes.forEach(function (nayme) {
   console.log(naymes);
});
naymes.forEach(nayme => console.log(naymes)); //Using an arrow function


//map
//Transforms each element and creates a new array.
//Use map() when you need transformed values.
const nomber = [1, 2, 3, 4, 5];
const doubled = nomber.map(nomber => nomber * 2);
console.log(doubled);

//find
//Returns the first element that passes a condition, or undefined.
const numba = [10, 15, 20, 25];
const resorlt = numba.find(numba => numba > 15);
console.log(resorlt);


//filter
//Creates a new array containing elements that pass a condition.
const nomba = [12, 34, 52, 23, 54];
const even = nomba.filter(nomba => nomba % 2 === 0);
console.log(even);

//reduce
//Combines elements into one result.
const nomb = [10, 15, 20, 25];
const tottal = nomb.reduce((summ, nombaa) => {
    return summ + nombaa;
}, 0);
console.log(tottal);

//some() and every()
const ages = [12, 34, 52, 23, 54];
console.log(ages.some(age => age >= 18));
console.log(ages.every(age => age >= 19));

//sort
//Use a copy if the original must remain unchanged.
const nombs = [12, 34, 52, 23, 54];
nombs.sort((a, b) => a - b);
console.log(nombs);

//For a sorted copy in modern JavaScript, use toSorted().
//const sorted = nombs.toSorted((a, b) => a - b);

//sorted and sorted copy
const original = [3, 1, 2];
const sorted = original.sort();

const sortedCopy = [...original].sort((a, b) => a - b);
console.log(sortedCopy);

//Callback: a function passed to another function to be called by it.
const numberrs = [2, 4, 8];
numberrs.map(function (numberrs) {
    return numberrs * 3;
});
console.log(numberrs);

//Callbacks are important for array methods, events, timers, and asynchronous operations.
setTimeout(() => {
  console.log("Finished!!!");
}, 1200);


//Method chaining
//means calling another method on the result of a previous method.
const resulta = "  hello world  "
    .trim()
    .toUpperCase()
    .replace("WORLD", "OMOLARA");
console.log(resulta);

//Array chaining is also useful.
const resultta = [1, 2, 3, 4, 5, 8]
    .filter(resultta => resultta % 2 === 0)
    .map(resultta => resultta + 10);
console.log(resultta);


//Methods in classes
class Car {
    constructor(brand) {
        this.brand = brand;
    }

    start() {
        return `${this.brand} is starting.`;
    }
}
const car = new Car("Toyota");
console.log(car.start());


//Static methods
class MathHelper {
  static add(a, b) {
    return a + b;
  }
};
console.log(MathHelper.add(5, 3));


//Getters and setters
//A getter reads a calculated or controlled property. A setter controls assignment.
const rectangle = {
    width: 4,
    height: 7,

    get area() {
        return this.width * this.height;
    },

    set squareSize(size) {
        this.width = size;
        this.height = size;
    }
};

console.log(rectangle.area);
rectangle.squareSize = 6;
console.log(rectangle.area);


//call(), apply(), and bind()
function introduce(greeting, punctuation) {
  return `${greeting}, I am ${this.name}${punctuation}`;
}
const pperson = { name: "Ada" };
introduce.call(pperson, "Hello", "!");
introduce.apply(pperson, ["Hello", "!"]);
const greetAda = introduce.bind(pperson, "Hello", "!");

console.log(greetAda());


//Asynchronous methods //Some methods perform operations that take time, such as requesting data from a server. //An async method always returns a promise.
const userService = {
  async getUser() {
    return { id: 1, name: "Ada" };
  }
};

userService.getUser().then(user => {
  console.log(user.name);
});

//Use await inside an async function to wait for a promise to settle.
async function showUser() {
  const user = await userService.getUser();
  console.log(user.name);
}
showUser();

//For operations that can fail, use try and catch.
async function loadData(url) {
  try {
    const response = await fetch(url);

    if (!response.ok) {
      throw new Error(`HTTP error: ${response.status}`);
    }

    return await response.json();
  } catch (error) {
    console.error(error.message);
    return null;
  }
}


//Methods in real-world applications
//Shopping cart

const cart = {
  items: [],

  addItem(item) {
    this.items.push(item);
  },

  getTotal() {
    return this.items.reduce((total, item) => {
      return total + item.price;
    }, 0);
  }
};

cart.addItem({ name: "Book", price: 500 });
cart.addItem({ name: "Pen", price: 100 });

console.log("Total cost:", cart.getTotal());


//Student grading system
const learner = {
  scores: [80, 75, 90],

  getAverage() {
    if (this.scores.length === 0) return 0;

    const total = this.scores.reduce((sum, score) => sum + score, 0);

    return total / this.scores.length;
  },

  hasPassed() {
    return this.scores.length > 0 && this.getAverage() >= 50;
  }
};

console.log("Learner Average:", learner.getAverage());
console.log("Learner Passed:", learner.hasPassed());


//Bank Account
class BankAccount {
  constructor(balance = 0) {
    this.balance = balance;
  }

  deposit(amount) {
    if (amount <= 0) return false;

    this.balance += amount;
    return true;
  }

  withdraw(amount) {
    if (amount <= 0 || amount > this.balance) {
      return false;
    }

    this.balance -= amount;
    return true;
  }
}

const accountt = new BankAccount(1000);

accountt.deposit(500);
accountt.withdraw(200);

console.log("Account Balance:", accountt.balance);
