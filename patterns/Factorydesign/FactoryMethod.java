package patterns.Factorydesign;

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

interface BurgerFactory {
    Burger createBurger(String type);
}

class KingBurger implements BurgerFactory {
    public Burger createBurger(String type) {
        if (type.equalsIgnoreCase("basic")) {
            return new Basicburger();
        } else if (type.equalsIgnoreCase("standard")) {
            return new Standardburger();
        } else if (type.equalsIgnoreCase("premium")) {
            return new Premiumburger();
        } else {
            System.out.println("NO such burger found!");
            return null;
        }
    }
}

class SinghBurger implements BurgerFactory {
    public Burger createBurger(String type) {
        if (type.equalsIgnoreCase("basicwheat")) {
            return new wheatBasicburger();
        } else if (type.equalsIgnoreCase("standardwheat")) {
            return new wheatStandardburger();
        } else if (type.equalsIgnoreCase("premiumwheat")) {
            return new wheatPremiumburger();
        } else {
            System.out.println("No such burger found!");
            return null;
        }
    }
}

public class FactoryMethod {
    public static void main(String[] args) {
        BurgerFactory king = new KingBurger();
        Burger burger = king.createBurger("basic");

        if (burger != null) {
            burger.prepare();
        }

        BurgerFactory singh = new SinghBurger();
        Burger burger2 = singh.createBurger("premiumwheat");

        if (burger2 != null) {
            burger2.prepare();
        }
    }
}
