interface Shapes {
    double area();

    double volume();
}

class Square implements Shapes {
    private double side;

    public Square(double s) {
        this.side = s;
    }

    @Override
    public double area() {
        return side * side;
    }

    @Override
    public double volume() {
        throw new UnsupportedOperationException("Volume not applicable for Square.");
    }
}

class Rectangle implements Shapes {
    private double length;
    private double width;

    public Rectangle(double len, double wid) {
        this.length = len;
        this.width = wid;
    }

    @Override
    public double area() {
        return length * width;
    }

    @Override
    public double volume() {
        throw new UnsupportedOperationException("Volume not applicable for Rectangle");
    }
}

class Cube implements Shapes {
    private double side;

    public Cube(double s) {
        this.side = s;
    }

    @Override
    public double area() {
        return 6 * side * side;
    }

    @Override
    public double volume() {
        return side * side * side;
    }
}

public class ISPViolation {
    public static void main(String[] args) {
        Shapes square = new Square(4);
        Shapes rectangle = new Rectangle(4, 5);
        Shapes cube = new Cube(6);

        System.out.println("Area of Square is: " + square.area());
        System.out.println("Area of Rectangle is: " + rectangle.area());
        System.out.println("Area of Cubee is: " + cube.area());
        System.out.println("Volume of Cube is: " + cube.volume());

        try {
            System.out.println("Square Volume: " + square.volume()); // Will throw an exception
        } catch (UnsupportedOperationException e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}
