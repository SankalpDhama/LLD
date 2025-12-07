import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        Caretaker caretaker=new Caretaker();
        Originator originator=new Originator();
        originator.map.put("sankalp","Dhama");
        caretaker.add(originator);
        originator.map.put("sankalp","dhama");
        System.out.println(originator.map);
        caretaker.undo(originator);
        System.out.println(originator.map);
    }
}

class Originator{
    Map<String,String> map;
    Originator(){
        map=new HashMap<>();
    }
    Memento createMemento(){
        return new Memento(map);
    }
    void restoreFromMemento(Memento memento){
        this.map=memento.getState();
    }
}
class Memento{
    Map<String,String> db;
    Memento(Map<String,String> db){
        this.db=new HashMap<>(db);
    }
    Map<String,String> getState(){
        return db;
    }
}
class Caretaker{
    Stack<Memento> st;
    Caretaker(){
        st=new Stack<>();
    }
    void add(Originator originator){
        st.add(originator.createMemento());
    }
    void undo(Originator originator){
         originator.restoreFromMemento(st.pop());
    }
}
