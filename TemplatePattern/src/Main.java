public class Main {
    public static void main(String[] args) {
        Template rabinKarp=new RabinKarp();
        rabinKarp.templateMethod();
    }
}

abstract class Template {
    abstract void save();

    abstract void preprocess();

    abstract void clean();

    abstract void dataProcess();

    abstract void build();

    abstract  void run();

    final void templateMethod() {
        save();
        preprocess();
        clean();
        dataProcess();
        build();
        run();
    }
}

class RabinKarp extends Template {

    @Override
    public void save() {
        System.out.println(" save in RabinKarp");
    }

    @Override
    public void preprocess() {
        System.out.println(" preprocess in RabinKarp");
    }

    @Override
    public void clean() {
        System.out.println(" clean in RabinKarp");
    }

    @Override
    public void dataProcess() {
        System.out.println(" dataProcess in RabinKarp");
    }

    @Override
    public void build() {
        System.out.println(" build in RabinKarp");
    }

    @Override
    public void run() {
        System.out.println(" run in RabinKarp");
    }
}

class KMP extends Template {

    @Override
    public void save() {
        System.out.println(" save in KMP");
    }

    @Override
    public void preprocess() {
        System.out.println(" preprocess in KMP");
    }

    @Override
    public void clean() {
        System.out.println(" clean in KMP");
    }

    @Override
    public void dataProcess() {
        System.out.println(" dataProcess in KMP");
    }

    @Override
    public void build() {
        System.out.println(" build in KMP");
    }

    @Override
    public void run() {
        System.out.println(" run in KMP");
    }
}