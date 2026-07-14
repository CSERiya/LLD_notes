// Return Type Rule : 
// Subtype overridden method return type should be either identical 
// or narrower than the parent method's return type.
// This is also called return type covariance.
// Java supports this out of the box.

class Animal {
    public void makeSound() {
        System.out.println("Animal makes sound.");
    }
}

class Dog extends Animal {
    public void makeSound() {
        System.out.println("Dog barks");
    }
}

class Parent {
    public Animal getAnimal() {
        System.out.println("Parent: returning Animal Instance");
        return new Animal();
    }
}

class Child extends Parent {
    @Override
    // public Dog getAnimal(){}
    public Animal getAnimal() {
        System.out.println("Child: returning Dog Instance");
        return new Dog();
    }
}

class Client {
    private Parent p;

    public Client(Parent p) {
        this.p = p;
    }

    public void takeAnimal() {
        p.getAnimal();
    }
}

class ReturnTypeRule {
    public static void main(String[] args) {
        Parent p = new Parent();
        Parent c = new Child();

        // Client client = new Client(p);
        Client client = new Client(c);
        client.takeAnimal();
    }
}