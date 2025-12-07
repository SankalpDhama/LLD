public class Main {
    public static void main(String[] args) {
        MealFactory factory=new FlourFactory();
        Burger burger=factory.createBurger("standard");
        GarlicBread garlicBread=factory.createGarlicBread("premium");
        burger.prepare();
        garlicBread.prepare();
    }
}

interface GarlicBread {
    void prepare();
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
        System.out.println("Preparing the premium burger");
    }
}

class StandardGarlicBread implements GarlicBread {
    StandardGarlicBread() {
    }

    public void prepare() {
        System.out.println("Preparing the standard garlic bread");
    }
}

class PremiumGarlicBread implements GarlicBread {
    PremiumGarlicBread() {
    }

    public void prepare() {
        System.out.println("Preparing the premium garlic bread");
    }
}

class StandardWheatGarlicBread implements GarlicBread {
    StandardWheatGarlicBread() {
    }

    public void prepare() {
        System.out.println("Preparing the standard wheat garlic bread");
    }
}
class PremiumWheatGarlicBread implements GarlicBread {
    PremiumWheatGarlicBread() {
    }

    public void prepare() {
        System.out.println("Preparing the premium wheat garlic bread");
    }
}
class PremiumWheatBurger implements Burger {
    PremiumWheatBurger() {
    }

    public void prepare() {
        System.out.println("Preparing the premium wheat burger");
    }
}
class StandardWheatBurger implements Burger {
    StandardWheatBurger() {
    }

    public void prepare() {
        System.out.println("Preparing the standard wheat burger");
    }
}

interface MealFactory {
    Burger createBurger(String type);
    GarlicBread createGarlicBread(String type);
}


class FlourFactory implements MealFactory{
    public Burger createBurger(String type) {
        if (type.equals("standard")) {
            return new StandardBurger();
        } else if (type.equals("premium")) {
            return new PremiumBurger();
        } else {
            System.out.println("Invalid Type");
            return null;
        }
    }

    public GarlicBread createGarlicBread(String type) {
        if (type.equals("standard")) {
            return new StandardGarlicBread();
        } else if (type.equals("premium")) {
            return new PremiumGarlicBread();
        } else {
            System.out.println("Invalid Type");
            return null;
        }
    }
}

class WheatFactory implements MealFactory{
    public Burger createBurger(String type) {
        if (type.equals("standard")) {
            return new StandardWheatBurger();
        } else if (type.equals("premium")) {
            return new PremiumWheatBurger();
        } else {
            System.out.println("Invalid Type");
            return null;
        }
    }
    public GarlicBread createGarlicBread(String type) {
        if (type.equals("standard")) {
            return new StandardWheatGarlicBread();
        } else if (type.equals("premium")) {
            return new PremiumWheatGarlicBread();
        } else {
            System.out.println("Invalid Type");
            return null;
        }
    }
}