import java.util.*;

public class Main {
    public static void main(String[] args) {
        IMediator mediator=new ChatMediator();
        Colleague u1=new User(mediator,"Ross");
        Colleague u2=new User(mediator,"Joey");
        Colleague u3=new User(mediator,"Monica");
        mediator.addColleague(u1);
        mediator.addColleague(u2);
        mediator.addColleague(u3);
        u1.send(u2,"Hello");
        u3.send(u2,"Hello");
        u2.sendAll("Hello friends");
        u2.read();
        System.out.println("");
        u1.read();
    }
}

interface IMediator{
    void sendAll(Colleague from,String message);
    void send(Colleague from,Colleague to,String message);
    void addColleague(Colleague user);
}
class ChatMediator implements IMediator{
    List<Colleague> userList;
    ChatMediator(){
        this.userList=new ArrayList<>();
    }
    public void sendAll(Colleague from,String message){
        for(Colleague user:userList){
            if(from==user){
                continue;
            }
            user.recieve(from,message);
        }
    }
    public void send(Colleague from,Colleague to,String message){
        to.recieve(from,message);
    }
    public void addColleague(Colleague user){
        userList.add(user);
    }

}
interface Colleague{
    void sendAll(String message);
    void send(Colleague to,String message);
    void recieve(Colleague from,String message);
    void read();
    String getName();
}
class User implements Colleague{
    List<Pair> messages;
    String name;
    IMediator mediator;
    User(IMediator mediator,String name){
        this.mediator=mediator;
        this.messages=new ArrayList<>();
        this.name=name;
    }
    public void sendAll(String message){
        mediator.sendAll(this,message);
    }
    public void send(Colleague to,String message){
        mediator.send(this,to,message);
    }
    public void recieve(Colleague from,String message){
        messages.add(new Pair(from.getName(),message));
    }
    public String getName(){
        return name;
    }
    public void read(){
        for(Pair message:messages){
            System.out.println(message.sender+" says "+message.message);
        }
    }
}
class Pair{
    String sender;
    String message;
    Pair(String sender,String message){
        this.sender=sender;
        this.message=message;
    }
}