package patterns.Singletondesign;

class Animal {
    private static Animal instance;

    private Animal() {
        System.out.println("New object created. Singleton constructor called.");
    }

    public static Animal getInstance() {
        if (instance == null) {
            instance = new Animal();
        }
        return instance;
    }
}

public class SimpleSingleton {
    public static void main(String[] args) {
        Animal dog = Animal.getInstance();
        Animal cat = Animal.getInstance();

        System.out.println(dog == cat);
    }
}
