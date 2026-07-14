abstract class Car {
    protected String model;
    protected String brand;
    protected boolean isEngineOn;
    protected int currentSpeed;

    public Car(String model, String brand) {
        this.model = model;
        this.brand = brand;
        this.isEngineOn = false;
        this.currentSpeed = 0;
    }

    public void startEngine() {
        isEngineOn = true;
        System.out.println(brand + " " + model + " : Engine started.");
    }

    public void stopEngine() {
        isEngineOn = false;
        currentSpeed = 0;
        System.out.println(brand + " " + model + " : Engine turned off.");
    }

    public abstract void accelerate();

    public abstract void brake();
}

class ManualCar extends Car {
    private int currentGear;

    public ManualCar(String brand, String Model) {
        super(Model, brand);
        this.currentGear = 0;
    }

    public void shiftGear(int gear) {
        currentGear = gear;
        System.out.println(brand + " " + model + " : Shifted to gear " + currentGear);
    }

    @Override
    public void accelerate() {
        if (!isEngineOn) {
            System.out.println(brand + " " + model + " : Cannot accelerate! Engine is off.");
            return;
        }
        currentSpeed += 20;
        System.out.println(brand + " " + model + " : Accelerating to " + currentSpeed + " km/h");
    }

    @Override
    public void brake() {
        currentSpeed -= 20;
        if (currentSpeed < 0)
            currentSpeed = 0;
        System.out.println(brand + " " + model + " : Braking! Speed is now " + currentSpeed + " km/h");
    }
}

class ElectricCar extends Car {
    private int chargeBattery;

    public ElectricCar(String brand, String model) {
        super(brand, model);
        this.chargeBattery = 100;
    }

    public void chargeBattery() {
        chargeBattery = 100;
        System.out.println(brand + " " + model + " : Battery fully charged!");
    }

    @Override
    public void accelerate() {
        if (!isEngineOn) {
            System.out.println(brand + " " + model + " : Cannot accelerate! Engine is off.");
            return;
        }
        if (chargeBattery <= 0) {
            System.out.println(brand + " " + model + " : Battery dead! Cannot accelerate.");
            return;
        }
        chargeBattery -= 10;
        currentSpeed += 15;
        System.out.println(brand + " " + model + " : Accelerating to " + currentSpeed
                + " km/h. Battery at " + chargeBattery + "%.");
    }

    @Override
    public void brake() {
        currentSpeed -= 15;
        if (currentSpeed < 0)
            currentSpeed = 0;
        System.out.println(brand + " " + model + " : Regenerative braking! Speed is now "
                + currentSpeed + " km/h. Battery at " + chargeBattery + "%.");
    }
}

public class DynamicPolymorphism {
    public static void main(String args[]) {
        Car myManualCar = new ManualCar("Suziki", "WagonR");
        myManualCar.startEngine();
        myManualCar.accelerate();
        myManualCar.accelerate();
        myManualCar.brake();
        myManualCar.stopEngine();

        Car myElectricCar = new ElectricCar("Tesla", "Model S");
        myElectricCar.startEngine();
        myElectricCar.accelerate();
        myElectricCar.accelerate();
        myElectricCar.brake();
        myElectricCar.stopEngine();
    }
}
