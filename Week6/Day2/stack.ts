class Stack<T> {
    private arr : T[] = [];
    
    push(item : T) {
        this.arr.push(item);
    }

    pop() : T | undefined {
        return this.arr.pop();
    }

    display() : T[] | undefined {
        return this.arr;
    }
}

let s1 : Stack<number> = new Stack();
s1.push(1);
s1.push(2);
s1.push(3);
console.log(s1.pop());
console.log(s1.display());

let s2 : Stack<string> = new Stack();
s2.push("hello");
s2.push("bello");
s2.push("yello");
console.log(s2.pop());
console.log(s2.display());

