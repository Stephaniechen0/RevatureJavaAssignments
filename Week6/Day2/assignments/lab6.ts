export {};

function log(originalMethod : any, context : ClassMethodDecoratorContext) {
    const methodName = String(context.name);

    return function (this: any, ...args: any[]) {
        console.log("Calling " + methodName + " with arguments: " + args);
        return originalMethod.call(this, ...args);
    }
}

class Calculator {
    @log
    add(x : number, y : number) : number {
        return x + y;
    }

    @log
    multiply(x : number, y : number) : number {
        return x * y;
    }

    @log
    subtract(x : number, y : number) : number {
        return x - y;
    }

    @log
    divide(x : number, y : number) : number {
        return x / y;
    }
}

const calc = new Calculator();
console.log("Result: " + calc.add(10, 20));
console.log();
console.log("Result: " + calc.multiply(4, 5));