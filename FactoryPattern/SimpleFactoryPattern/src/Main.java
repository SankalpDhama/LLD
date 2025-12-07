public class Main {
    public static void main(String[] args) {
        String type="standard";
        BurgerFactory burgerFactory=new BurgerFactory();
        Burger burger=burgerFactory.create(type);
        burger.prepare();
    }
}
interface Burger{
    void prepare();
}
class StandardBurger implements Burger{
    StandardBurger(){

    }
    public void prepare(){
        System.out.println("Preparing the standard Burger");
    }
}
class PremiumBurger implements Burger{
    PremiumBurger(){

    }
    public void prepare(){
        System.out.println("Preparing the premium Burger");
    }
}
class BurgerFactory{
    BurgerFactory(){

    }
    Burger create(String type){
        if(type.equals("standard")){
            return new StandardBurger();
        }else if(type.equals("premium")){
            return new PremiumBurger();
        }else{
            System.out.println("Invalid type");
            return null;
        }
    }
}

