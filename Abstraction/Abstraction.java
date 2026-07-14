interface Car {
    void startEngine();

    void shiftGear(int gear);

    void accelerate(int speed);

    void brake(int speed);

    void stopEngine();
}

class SportsCar implements Car {
    String brand;
    String model;
    boolean isEngineOn = false;
    int currentSpeed = 0;
    int currentGear = 0;

    public SportsCar(String b, String m) {
        this.brand = b;
        this.model = m;
    }

    @Override
    public void startEngine() {
        isEngineOn = true;
        System.out.println(brand + " " + model + " : Engine starts with a roar!");
    }

    @Override
    public void shiftGear(int gear) {
        if (!isEngineOn) {
            System.out.println(brand + " " + model + ": Engine off! Cannot shift Gear.");
            return;
        }
        currentGear = gear;
        System.out.println(brand + " " + model + ": Gear shifted to " + currentGear);
    }

    @Override
    public void accelerate(int speed) {
        if (!isEngineOn) {
            System.out.println(brand + " " + model + ": Engine off! Cannot accelerate.");
            return;
        }
        currentSpeed += speed;
        System.out.println(brand + " " + model + ": Accelerating to " + currentSpeed);
    }

    @Override
    public void brake(int speed) {
        currentSpeed -= speed;
        if (currentSpeed < 0)
            currentSpeed = 0;
        System.out.println(brand + " " + model + ": Braking! speed is now " + currentSpeed + "km/h");
    }

    @Override
    public void stopEngine() {
        isEngineOn = false;
        currentGear = 0;
        currentSpeed = 0;
        System.out.println(brand + " " + model + ": Engine turned off.");
    }
}

public class Abstraction {
    public static void main(String[] args) {
        Car myCar = new SportsCar("Ford", "Mustang");

        myCar.startEngine();
        myCar.shiftGear(1);
        myCar.accelerate(60);
        myCar.shiftGear(2);
        myCar.brake(50);
        myCar.stopEngine();
    }
}
