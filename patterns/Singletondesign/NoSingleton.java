package patterns.Singletondesign;

class Animal {
    public Animal() {
        System.out.println("New object created..");
    }
}

public class NoSingleton {
    public static void main(String[] args) {
        Animal dog = new Animal();
        Animal cat = new Animal();
    }
}
