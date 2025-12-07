
public class Main {
    public static void main(String[] args) {
        Text text=new Text();
        text.accept(new compress());
        text.accept(new getSize());
        text.accept(new open());
    }
}



interface Document {
    void accept(IVisitor visitor);
}

class Text implements Document {
    public void accept(IVisitor visitor){
        visitor.visit(this);
    }
}

class Image implements Document {
    public void accept(IVisitor visitor){
        visitor.visit(this);
    }
}

class Video implements Document {
    public void accept(IVisitor visitor){
        visitor.visit(this);
    }
}

interface IVisitor {
    void visit(Text t);

    void visit(Image img);

    void visit(Video vid);
}

class compress implements IVisitor {
    public void visit(Text t) {
        System.out.println("compressing the text");
    }

    public void visit(Image img) {
        System.out.println("compressing the image");
    }

    public void visit(Video vid) {
        System.out.println("compressing the video");
    }
}

class getSize implements IVisitor {
    public void visit(Text t) {
        System.out.println("getting the size for text");
    }

    public void visit(Image img) {
        System.out.println("getting the size for image");
    }

    public void visit(Video vid) {
        System.out.println("getting the size for video");
    }
}

class open implements IVisitor {
    public void visit(Text t) {
        System.out.println("opening the text");
    }

    public void visit(Image img) {
        System.out.println("opening the image");
    }

    public void visit(Video vid) {
        System.out.println("opening the video");
    }
}



//Suppose the methods keeps getting add in the document interface and the number of concrete classes is fixed it will break OCP and single responsibility principle
//example:-


//interface Document{
//    void compress();
//    void getSize();
//    void open();
//}
//
//class Image implements Document{
//    public void compress(){
//
//    }
//    public void getSize(){
//
//    }
//    public void open(){
//
//    }
//}
//class Video implements Document{
//    public void compress(){
//
//    }
//    public void getSize(){
//
//    }
//    public void open(){
//
//    }
//}
//class Text implements Document{
//    public void compress(){
//
//    }
//    public void getSize(){
//
//    }
//    public void open(){
//
//    }
//}