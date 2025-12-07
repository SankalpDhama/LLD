public class Main {
    public static void main(String[] args) {
        Player p1=new Player(10,20);
        Player p2=p1.cloneFun();
        System.out.println(p2.attack+" "+p2.defense);
    }
}

interface Prototype<T>{
    T cloneFun();
}
class Player implements Prototype<Player>{
    int attack;
    int defense;
    Player(int attack,int defense){
        this.attack=attack;
        this.defense=defense;
    }
    Player(Player player){
        this.attack=player.attack;
        this.defense=player.defense;
    }
    public Player cloneFun(){
        return new Player(this);
    }
}