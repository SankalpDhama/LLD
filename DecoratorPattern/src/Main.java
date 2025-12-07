
public class Main {
    public static void main(String[] args) {
        IDecorator text = new Bold(new Text());
        text=new Italics(text);
        System.out.println(text.addFormat());
        text=new Underline(text);
        System.out.println(text.addFormat());
    }
}

interface IDecorator {
    String addFormat();
}

class Text implements IDecorator {
    Text() {

    }

    public String addFormat() {
        return "hello this is sample text";
    }
}

class Bold implements IDecorator {
    Bold(IDecorator text) {
        this.text = text;
    }

    IDecorator text;
    @Override
    public String addFormat() {
        return text.addFormat() + " with bold";
    }
}

class Italics implements IDecorator {
    Italics(IDecorator text) {
        this.text = text;
    }

    IDecorator text;
    @Override
    public String addFormat() {
        return text.addFormat() + " with italics";
    }

}

class Underline implements IDecorator {
    Underline(IDecorator text) {
        this.text = text;
    }

    IDecorator text;
    @Override
    public String addFormat() {
        return text.addFormat() + " with underline";
    }
}