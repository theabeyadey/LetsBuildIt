//JavaScript Classes

class NumberExample {
    constructor(number) {
        this.number = number;
    }

    absoluteValue() {
        return Math.abs(this.number) * 5;
    }
}

const first = new NumberExample(100);
const second = new NumberExample(-5);

console.log(first.absoluteValue());
console.log(second.absoluteValue());


//

class Point {
    constructor(x, y) {
        this.x = x;
        this.y = y;
    }

    distance() {
        return Math.sqrt(this.x * this.x + this.y * this.y);
    }
}

const point = new Point(3, 2);

console.log(point.distance());
