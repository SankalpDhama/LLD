//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Bank bank=new HdfcAdapter();
        bank.getBalance();
    }
}

interface Bank{
    int getBalance();
    void transfer();
}

class SbiAdapter implements Bank{
    SbiBank sbi;
    SbiAdapter(){
        sbi=new SbiBank();
    }
    public int getBalance(){
        return sbi.getBalance();
    }
    public void transfer(){
        sbi.transferAmount();
    }
}

class AxisAdapter implements Bank{
    AxisBank axis;
    AxisAdapter(){
        axis=new AxisBank();
    }
    public int getBalance(){
        return axis.getAmount();
    }
    public void transfer(){
        axis.transferAmount();
    }
}

class HdfcAdapter implements Bank{
    HdfcBank hdfc;
    HdfcAdapter(){
        hdfc=new HdfcBank();
    }
    public int getBalance(){
        return hdfc.fetchBalance();
    }
    public void transfer(){
        hdfc.transferAmount();
    }
}

class SbiBank{
    SbiBank(){

    }
     int getBalance(){
         System.out.println(" getting money from sbi");
         return 50;
    }
    void transferAmount(){
         System.out.println(" transfer balance");
    }
}



class AxisBank{
    AxisBank(){

    }
    int getAmount(){
        System.out.println(" getting money from axis");
        return 30;
    }
    void transferAmount(){
        System.out.println(" transfer balance");
    }
}


class HdfcBank{
    HdfcBank(){

    }
    int fetchBalance(){
        System.out.println(" getting money from hdfc");
        return 40;
    }
    void transferAmount(){
        System.out.println(" transfer balance");
    }
}

