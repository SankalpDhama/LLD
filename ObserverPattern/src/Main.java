import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        IOberservable channel=new Channel();
        IObserver observer1=new Observer("Bheesh1");
        IObserver observer2=new Observer("Bheesh2");
        channel.add(observer1);
        channel.add(observer2);
        channel.notifyEveryone("Gym Vlog");
        channel.remove(observer1);
        channel.notifyEveryone("Shopping Vlog");
    }
}
interface IOberservable{
    void add(IObserver observe);
    void remove(IObserver observe);
    void notifyEveryone(String name);
}
interface IObserver{
    String getName();
}
class Channel implements IOberservable{

    Set<IObserver> observerList;
    Channel(){
        this.observerList=new HashSet<>();
    }
    public void add(IObserver observer){
        observerList.add(observer);
    }
    public void remove(IObserver observer){
        observerList.remove(observer);
    }
    public void notifyEveryone(String vidName){
        for(IObserver observer:observerList){
            System.out.println("hey "+observer.getName()+" checkout our new video "+vidName);
        }
    }
}
class Observer implements IObserver{
    String name;
    Observer(String name){
        this.name=name;
    }
    public String getName(){
        return this.name;
    }
}