public class Main {
    public static void main(String[] args) {
        VendingMachine machine=new VendingMachine(2);
        machine.insertCoins(5);
        machine.selectItem("MilkyBar");
        machine.dispense();
        machine.insertCoins(5);
        machine.selectItem("MilkyBar");
        machine.dispense();
        machine.refill(2);
    }
}
class VendingMachine{
    IVendingMachineState noCoinState;
    IVendingMachineState hasCoinState;
    IVendingMachineState dispenseState;
    IVendingMachineState soldOutState;
    IVendingMachineState currentState;
    VendingMachine(int items){
        this.items=items;
        this.noCoinState=new NoCoinState();
        this.hasCoinState=new HasCoinState();
        this.dispenseState=new DispenseState();
        this.soldOutState=new SoldOutState();
        if(items>0){
            this.currentState=this.noCoinState;
        }else{
            this.currentState=this.soldOutState;
        }
    }
    int items;
    int getItems(){
        return this.items;
    }
    void decreItem(){
        this.items--;
    }
    void addItems(int items){
        this.items=items;
    }
    public void insertCoins(int coins){
        currentState=currentState.insertCoin(this,coins);
    }
    public void selectItem(String item){
        currentState=currentState.selectItem(this,item);
    }
    public void dispense(){
        currentState=currentState.dispense(this);
    }
    public void refill(int items){
        currentState=currentState.refill(this,items);
    }
}
interface IVendingMachineState{

    IVendingMachineState insertCoin(VendingMachine machine,int coins);
    IVendingMachineState selectItem(VendingMachine machine,String item);
    IVendingMachineState dispense(VendingMachine machine);
    IVendingMachineState refill(VendingMachine machine,int items);
}


//NoCoins State
class NoCoinState implements IVendingMachineState{
    @Override
    public IVendingMachineState insertCoin(VendingMachine machine,int coins){
        System.out.println(coins+" Coins added");
        return machine.hasCoinState;
    }
    @Override
    public IVendingMachineState selectItem(VendingMachine machine,String item){
        System.out.println("please add coins first");
        return machine.noCoinState;
    }
    @Override
    public IVendingMachineState dispense(VendingMachine machine){
        System.out.println("please add coins first");
        return machine.noCoinState;
    }
    @Override
    public IVendingMachineState refill(VendingMachine machine,int items){
        System.out.println("please add coins first");
        return machine.noCoinState;
    }
}


// HasCoin State
class HasCoinState implements IVendingMachineState{
    @Override
    public IVendingMachineState insertCoin(VendingMachine machine,int coins){
        System.out.println("please select Item");
        return machine.hasCoinState;
    }
    @Override
    public IVendingMachineState selectItem(VendingMachine machine,String item){
        System.out.println(item+"  selected");
        return machine.dispenseState;
    }
    @Override
    public IVendingMachineState dispense(VendingMachine machine){
        System.out.println("please select Item");
        return machine.hasCoinState;
    }
    @Override
    public IVendingMachineState refill(VendingMachine machine,int items){
        System.out.println("please select Item");
        return machine.hasCoinState;
    }
}


//Dispense State
class DispenseState implements IVendingMachineState{
    @Override
    public IVendingMachineState insertCoin(VendingMachine machine,int coins){
        System.out.println("please Dispense");
        return machine.dispenseState;
    }
    @Override
    public IVendingMachineState selectItem(VendingMachine machine,String item){
        System.out.println("please Dispense");
        return machine.dispenseState;
    }
    @Override
    public IVendingMachineState dispense(VendingMachine machine){
        System.out.println("dispensing Item");
        machine.decreItem();
        if(machine.getItems()>0){
            return machine.noCoinState;
        }
        return machine.soldOutState;
    }
    @Override
    public IVendingMachineState refill(VendingMachine machine,int items){
        System.out.println("please Dispense");
        return machine.dispenseState;
    }
}

// SoldOut State
class SoldOutState implements IVendingMachineState{
    @Override
    public IVendingMachineState insertCoin(VendingMachine machine,int coins){
        System.out.println("please refill");
        return machine.soldOutState;
    }
    @Override
    public IVendingMachineState selectItem(VendingMachine machine,String item){
        System.out.println("please refill");
        return machine.soldOutState;
    }
    @Override
    public IVendingMachineState dispense(VendingMachine machine){
        System.out.println("please refill");
        return machine.soldOutState;
    }
    @Override
    public IVendingMachineState refill(VendingMachine machine,int items){
        System.out.println("refilling");
        machine.addItems(items);
        return machine.noCoinState;
    }
}