public class Main {
    public static void main(String[] args) {
        Robot talkWalkNotFly=new Robot(new Talk(),new Walk(),new NotFly());
        talkWalkNotFly.talk();
        talkWalkNotFly.walk();
        talkWalkNotFly.fly();
    }
}
class Robot{
    private final Talkable t;
    private final Walkable w;
    private final Flyable f;
    Robot(Talkable t,Walkable w,Flyable f){
        this.t=t;
        this.w=w;
        this.f=f;
    }
    void talk(){
        this.t.talk();
    }
    void walk(){
        this.w.walk();
    }
    void fly(){
        this.f.fly();
    }

}
interface Talkable{
    void talk();
}
interface Walkable{
    void walk();
}
interface Flyable{
    void fly();
}
class Talk implements Talkable{
    Talk(){

    }
    public void talk(){
        System.out.println(" i can talk");
    }
}
class NotTalk implements Talkable{
    NotTalk(){

    }
    public void talk(){
        System.out.println(" i cannot talk");
    }
}
class Walk implements Walkable{
    Walk(){

    }
    public void walk(){
        System.out.println(" i can walk");
    }
}
class NotWalk implements Walkable{
    NotWalk(){

    }
    public void walk(){
        System.out.println(" i can't walk");
    }
}
class Fly implements Flyable{
    Fly(){

    }
    public void fly(){
        System.out.println(" i can fly");
    }
}
class NotFly implements Flyable{
    NotFly(){

    }
    public void fly(){
        System.out.println(" i can't fly");
    }
}

