public class Main {
    public static void main(String[] args) {
        BurgerFactory factory = new KingBurger();
        Burger burger = factory.create("standard");
        burger.prepare();

    }
}

interface Burger {
    void prepare();
}

class StandardBurger implements Burger {
    StandardBurger() {
    }

    public void prepare() {
        System.out.println("Preparing the standard burger");
    }
}

class PremiumBurger implements Burger {
    PremiumBurger() {
    }

    public void prepare() {
        System.out.println("Preparing the standard burger");
    }
}

class StandardWheatBurger implements Burger {
    StandardWheatBurger() {
    }

    public void prepare() {
        System.out.println("Preparing the standard wheat burger");
    }
}

class PremiumWheatBurger implements Burger {
    PremiumWheatBurger() {
    }

    public void prepare() {
        System.out.println("Preparing the standard wheat burger");
    }
}

interface BurgerFactory {
    Burger create(String type);
}

class SinghBurger implements BurgerFactory {
    public Burger create(String type) {
        if (type.equals("standard")) {
            return new StandardBurger();
        } else if (type.equals("premium")) {
            return new PremiumBurger();
        } else {
            System.out.println("Invalid Type");
            return null;
        }
    }
}

class KingBurger implements BurgerFactory {
    public Burger create(String type) {
        if (type.equals("standard")) {
            return new StandardWheatBurger();
        } else if (type.equals("premium")) {
            return new PremiumWheatBurger();
        } else {
            System.out.println("Invalid Type");
            return null;
        }
    }
}