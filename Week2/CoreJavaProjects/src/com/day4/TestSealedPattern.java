package com.day4;

// A sealed interface allows only the listed classes to implement it.
sealed interface Shape permits Circle, Rectangle, Triangle {
	double area();
}

// Records provide compact immutable data classes.
record Circle(double radius) implements Shape {
	@Override
	public double area() {
		return Math.PI * radius * radius;
	}
}

record Rectangle(double length, double width) implements Shape {
	@Override
	public double area() {
		return length * width;
	}
}

record Triangle(double base, double height) implements Shape {
	@Override
	public double area() {
		return 0.5 * base * height;
	}
}

public class TestSealedPattern {

	public static String describe(Shape shape) {
		// Pattern matching decomposes record objects and extracts their fields.
		return switch (shape) {
			case Circle(double radius) ->
					"Circle with radius " + radius;
			case Rectangle(double length, double width) ->
					"Rectangle with length " + length + " and width " + width;
			case Triangle(double base, double height) ->
					"Triangle with base " + base + " and height " + height;
		};
	}

	public static void main(String[] args) {
		Shape circle = new Circle(5);
		Shape rectangle = new Rectangle(10, 4);
		Shape triangle = new Triangle(8, 6);

		System.out.println(describe(circle));
		System.out.println("Area: " + circle.area());

		System.out.println(describe(rectangle));
		System.out.println("Area: " + rectangle.area());

		System.out.println(describe(triangle));
		System.out.println("Area: " + triangle.area());

		// Pattern matching can also test the runtime type.
		if (circle instanceof Circle(double radius)) {
			System.out.println("Extracted circle radius: " + radius);
		}
	}
}
