class Car {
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

    public void accelerate() {
        if (!isEngineOn) {
            System.out.println(brand + " " + model + " : Cannot accelerate! Engine is off.");
            return;
        }
        currentSpeed += 20;
        System.out.println(brand + " " + model + " : Accelerating to " + currentSpeed + " km/h");
    }

    public void brake() {
        currentSpeed -= 20;
        if (currentSpeed < 0)
            currentSpeed = 0;
        System.out.println(brand + " " + model + " : Braking! Speed is now " + currentSpeed + " km/h");
    }
}

class ManualCar extends Car {
    private int currentGear;

    public ManualCar(String brand, String model) {
        super(brand, model);
        this.currentGear = 0;
    }

    public void shiftGear(int gear) {
        this.currentGear = gear;
        System.out.println(brand + " " + model + " : Shifted to gear " + currentGear);
    }
}

class ElectricCar extends Car {
    private int batteryPercentage;

    public ElectricCar(String brand, String model) {
        super(model, brand);
        this.batteryPercentage = 100;
    }

    public void chargeBattery() {
        batteryPercentage = 100;
        System.out.println(brand + " " + model + " : Battery fully charged!");
    }
}

public class Inheritance {
    public static void main(String args[]) {
        ManualCar myManualCar = new ManualCar("Suziki", "WagonR");
        myManualCar.startEngine();
        myManualCar.shiftGear(1);
        myManualCar.accelerate();
        myManualCar.brake();
        myManualCar.startEngine();

        ElectricCar myElectricCar = new ElectricCar("Tesla", "Model S");
        myElectricCar.startEngine();
        myElectricCar.chargeBattery();
        myElectricCar.accelerate();
        myElectricCar.brake();
        myElectricCar.stopEngine();
    }
}