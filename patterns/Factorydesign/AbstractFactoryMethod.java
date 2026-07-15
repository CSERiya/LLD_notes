package patterns.Factorydesign;

// Product-1: Burger
interface Burger {
    void prepare();
}

class wheatBasicburger implements Burger {
    public void prepare() {
        System.out.println("Basic wheat burger is prepared..");
    }
}

class wheatStandardburger implements Burger {
    public void prepare() {
        System.out.println("Standard wheat burger is prepared..");
    }
}

class wheatPremiumburger implements Burger {
    public void prepare() {
        System.out.println("Premium wheat burger is prepared..");
    }
}

class Basicburger implements Burger {
    public void prepare() {
        System.out.println("Basic burger is prepared..");
    }
}

class Standardburger implements Burger {
    public void prepare() {
        System.out.println("Standard burger is prepared..");
    }
}

class Premiumburger implements Burger {
    public void prepare() {
        System.out.println("Premium burger is prepared..");
    }
}

// Product-2: Fries
interface Fries {
    void prepare();
}

class Smallfries implements Fries {
    public void prepare() {
        System.out.println("Small fries is prepared..");
    }
}

class Mediumfries implements Fries {
    public void prepare() {
        System.out.println("Medium fries is prepared..");
    }
}

class Largefries implements Fries {
    public void prepare() {
        System.out.println("Large fries is prepared..");
    }
}

class PeriSmallfries implements Fries {
    public void prepare() {
        System.out.println("Peri-peri small fries is prepared..");
    }
}

class PeriMediumfries implements Fries {
    public void prepare() {
        System.out.println("Peri-peri medium fries is prepared..");
    }
}

class PeriLargefries implements Fries {
    public void prepare() {
        System.out.println("Peri-peri Large fries is prepared..");
    }
}

interface createFactory {
    Burger createBurger(String type);

    Fries createFries(String type);
}

class KingBurger implements createFactory {
    public Burger createBurger(String type) {
        if (type.equalsIgnoreCase("basic")) {
            return new Basicburger();
        } else if (type.equalsIgnoreCase("standard")) {
            return new Standardburger();
        } else if (type.equalsIgnoreCase("premium")) {
            return new Premiumburger();
        } else {
            System.out.println("No such burger found!");
            return null;
        }
    }

    public Fries createFries(String type) {
        if (type.equalsIgnoreCase("small")) {
            return new Smallfries();
        } else if (type.equalsIgnoreCase("medium")) {
            return new Mediumfries();
        } else if (type.equalsIgnoreCase("large")) {
            return new Largefries();
        } else {
            System.out.println("No such fries found!");
            return null;
        }
    }
}

class SinghBurger implements createFactory {
    public Burger createBurger(String type) {
        if (type.equalsIgnoreCase("wheatbasic")) {
            return new wheatBasicburger();
        } else if (type.equalsIgnoreCase("wheatstandard")) {
            return new wheatStandardburger();
        } else if (type.equalsIgnoreCase("wheatpremium")) {
            return new wheatPremiumburger();
        } else {
            System.out.println("No such burger found!");
            return null;
        }
    }

    public Fries createFries(String type) {
        if (type.equalsIgnoreCase("perismall")) {
            return new PeriSmallfries();
        } else if (type.equalsIgnoreCase("perimedium")) {
            return new PeriMediumfries();
        } else if (type.equalsIgnoreCase("perilarge")) {
            return new PeriLargefries();
        } else {
            System.out.println("No such fries found!");
            return null;
        }
    }
}

public class AbstractFactoryMethod {
    public static void main(String[] args) {
        createFactory factory = new KingBurger();
        Burger burger = factory.createBurger("standard");
        Fries fries = factory.createFries("large");

        if (burger != null) {
            burger.prepare();
        }

        if (fries != null) {
            fries.prepare();
        }

        createFactory factory2 = new SinghBurger();
        Burger burger2 = factory2.createBurger("wheatpremium");
        Fries fries2 = factory2.createFries("perismall");

        if (burger2 != null) {
            burger2.prepare();
        }

        if (fries2 != null) {
            fries2.prepare();
        }
    }

}
