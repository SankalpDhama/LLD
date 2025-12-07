public class Main {
    public static void main(String[] args) {
        Handler tenHandler = new TenHandler(10);
        Handler hundredHandler = new HundredHandler(5);
        Handler thousandHandler = new ThousandHandler(2);
        thousandHandler.setNext(hundredHandler);
        hundredHandler.setNext(tenHandler);
        thousandHandler.dispense(5000);
    }
}

abstract class Handler {
    int notes;
    Handler next;
    abstract void dispense(int amount);
    abstract void setNext(Handler next);
}

class ThousandHandler extends Handler {
    ThousandHandler(int notes) {
        this.notes = notes;
    }

    void dispense(int amount) {
        if (amount >= 1000) {
            int num = amount / 1000;
            int canDispense = Math.min(num, notes);
            System.out.println(canDispense + " x 1000 notes");
            amount -= canDispense * 1000;
        }
        if (next != null) next.dispense(amount);
    }
    void setNext(Handler next){
        this.next=next;
    }
}

class HundredHandler extends Handler {
    HundredHandler(int notes) {
        this.notes = notes;
    }

    void dispense(int amount) {
        if (amount >= 100) {
            int num = amount / 100;
            int canDispense = Math.min(num, notes);
            System.out.println(canDispense + " x 100 notes");
            amount -= canDispense * 100;
        }
        if (next != null) next.dispense(amount);
    }
    void setNext(Handler next){
        this.next=next;
    }
}

class TenHandler extends Handler {
    TenHandler(int notes) {
        this.notes = notes;
        this.next = null;
    }
    void setNext(Handler next){
        this.next=next;
    }

    void dispense(int amount) {
        if (amount >= 10) {
            int num = amount / 10;
            int canDispense = Math.min(num, notes);
            System.out.println(canDispense + " x 10 notes");
            amount -= canDispense * 10;
        }
        if (amount > 0)
            System.out.println("Cannot dispense remaining amount: " + amount);
    }
}
