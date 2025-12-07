public class Main {
    public static void main(String[] args) {
        LinkedList list=new LinkedList(2);
        list.next=new LinkedList(45);
        Iterator<LinkedList> iterator=new LinkedListIterator(list);
        list=iterator.getNext();
        System.out.println(list.val);
    }
}
interface Iterator<T>{
    boolean hasNext();
    T getNext();
}
interface Iterable<T>{
    Iterator<T> getIterator();
}
class LinkedList implements Iterable<LinkedList>{
    LinkedList(int val){
        this.val=val;
    }
    public Iterator<LinkedList> getIterator() {
        return new LinkedListIterator(this);
    }
    LinkedList next;
    int val;
}
class LinkedListIterator implements Iterator<LinkedList>{
    LinkedList head;
    public boolean hasNext(){
        return head.next!=null;
    }
    public LinkedList getNext(){
        head=head.next;
        return head;
    }
    LinkedListIterator(LinkedList linkedList){
        this.head=linkedList;
    }
}
class BinaryTree implements Iterable<BinaryTree>{
    BinaryTree(){

    }
    BinaryTree left;
    BinaryTree right;
    public Iterator<BinaryTree> getIterator() {
        return new BinaryTreeIterator(this);
    }
}
class BinaryTreeIterator implements Iterator<BinaryTree>{
    BinaryTree root;
    BinaryTreeIterator(BinaryTree root){
        this.root=root;
    }
    public boolean hasNext(){
        return root.left!=null;
    }
    public BinaryTree getNext(){
        root=root.left;
        return root;
    }
}