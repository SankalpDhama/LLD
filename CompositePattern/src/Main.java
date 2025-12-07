import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Folder folder1=new Folder("root");
        folder1.add(new File("bin.txt"));
        folder1.add(new File("bin3.txt"));
        Folder folder2=new Folder("root2");
        folder2.add(new File("bin2.txt"));
        folder1.add(folder2);
        Folder folder3=new Folder("root3");
        folder1.add(folder3);
    }
}
interface IItem{
    void ls();
    void openAll();
    int getSize();
    String getName();
}

class File implements IItem{
    String name;
    int size;
    File(String name){
        this.name=name;
    }
    public void ls(){

    }
    public void openAll(){
        System.out.println(" opening the file "+this.getName());
    }
    public int getSize(){
        return this.size;
    }
    public String getName(){
        return this.name;
    }
}

class Folder implements IItem{
    List<IItem> items;
    String name;Folder(String name){
        this.name=name;
        items=new ArrayList<>();
    }
    public void ls(){
        System.out.println("Printing directory data");
        for(IItem item:items){
            System.out.println(item.getName());
        }
    }
    public void openAll(){
        System.out.println(" opening the folder "+this.getName());
        for(IItem item:items){
            item.openAll();
        }
    }
    public int getSize(){
        int size=0;
        for(IItem item:items){
            size+=item.getSize();
        }
        return size;
    }
    void add(IItem item){
        items.add(item);
    }
    public String getName(){
        return this.name;
    }
}
