class student {
    constructor(name, rollNo, marks = []) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    getAverage() {
        var sum = this.marks.reduce((x, y) => x + y);
        var len = this.marks.length;
        console.log(`Average marks: ${sum / len}`);
    }

    getDetails() {
        console.log(`Name: ${this.name}, RollNo: ${this.rollNo}, Marks: ${this.marks}`)
    }
}

let stu1 = new student("steph", 1, [10, 90, 85]);
stu1.getDetails();
stu1.getAverage();