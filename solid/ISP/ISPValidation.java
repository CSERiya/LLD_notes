interface TwodimensionalShapes {
    double area();
}

interface ThreedimensionalShapes extends TwodimensionalShapes {
    double volume();
}

class Square implements TwodimensionalShapes {
    private double side;

    public Square(double s) {
        this.side = s;
    }

    @Override
    public double area() {
        return side * side;
    }
}

class Rectangle implements TwodimensionalShapes {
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
}

class Cube implements ThreedimensionalShapes {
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

public class ISPValidation {
    public static void main(String[] args) {
        TwodimensionalShapes square = new Square(4);
        TwodimensionalShapes rectangle = new Rectangle(4, 5);
        ThreedimensionalShapes cube = new Cube(6);

        System.out.println("Area of Square is: " + square.area());
        System.out.println("Area of Rectangle is: " + rectangle.area());
        System.out.println("Area of Cubee is: " + cube.area());
        System.out.println("Volume of Cube is: " + cube.volume());

    }
}
