package patterns.Factorydesign;

interface Burger {
    void prepare();
}

class BasicBurger implements Burger {
    @Override
    public void prepare() {
        System.out.println("Basic burger prepared..");
    }
}

class StandardBurger implements Burger {
    @Override
    public void prepare() {
        System.out.println("Standard burger prepared..");
    }
}

class PremiumBurger implements Burger {
    @Override
    public void prepare() {
        System.out.println("Premium burger prepared..");
    }
}

class BurgerFactory {
    public Burger createBurger(String type) {
        if (type.equalsIgnoreCase("basic")) {
            return new BasicBurger();
        } else if (type.equalsIgnoreCase("standard")) {
            return new StandardBurger();
        } else if (type.equalsIgnoreCase("Premium")) {
            return new PremiumBurger();
        } else {
            System.out.println("No such burger type.");
            return null;
        }
    }
}

public class SimpleFactory {
    public static void main(String[] args) {

        BurgerFactory factory = new BurgerFactory();
        Burger burger = factory.createBurger("basic");

        if (burger != null)
            burger.prepare();
    }

}
