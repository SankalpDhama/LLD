public class Main {
    public static void main(String[] args) {
        Game game=new NullGame();
    }
}
interface Game{
    void play();
}
class FootBall implements Game{
    FootBall(){}
    public void play(){
        System.out.println("we are playing football");
    }
}
class BasketBall implements Game{
    BasketBall(){}
    public void play(){
        System.out.println("we are playing basketball");
    }
}
class NullGame implements Game{
    NullGame(){}
    public void play(){}
}