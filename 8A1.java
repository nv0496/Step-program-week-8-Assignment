// Abstract class Shape
abstract class Shape {
    // Abstract methods
    abstract double area();
    abstract double perimeter();

    // Concrete method
    void displayInfo() {
        System.out.println("This is a shape.");
    }
}

// Subclass Circle
class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    // Implement abstract methods
    @Override
    double area() {
        return Math.PI * radius * radius;
    }

    @Override
    double perimeter() {
        return 2 * Math.PI * radius;
    }
}

// Subclass Rectangle
class Rectangle extends Shape {
    double length, width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    // Implement abstract methods
    @Override
    double area() {
        return length * width;
    }

    @Override
    double perimeter() {
        return 2 * (length + width);
    }
}

// Test class
public class TestShapes {
    public static void main(String[] args) {
        // Create objects
        Circle c = new Circle(5);
        Rectangle r = new Rectangle(4, 6);

        // Call displayInfo() and show area/perimeter
        System.out.println("Circle:");
        c.displayInfo();
        System.out.println("Area: " + c.area());
        System.out.println("Perimeter: " + c.perimeter());

        System.out.println("\nRectangle:");
        r.displayInfo();
        System.out.println("Area: " + r.area());
        System.out.println("Perimeter: " + r.perimeter());
    }
}
