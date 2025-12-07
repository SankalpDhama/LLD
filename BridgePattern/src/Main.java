public class Main {
    public static void main(String[] args) {
        IVehicle car=new Car(new ElectricEngine());
        car.vehicleDetails();
        IVehicle bike=new Bike(new PetrolEngine());
        bike.vehicleDetails();
        IVehicle truck=new Truck(new DieselEngine());
        truck.vehicleDetails();
        IVehicle car2=new Car(new DieselEngine());
        car2.vehicleDetails();
    }
}
abstract class IVehicle{
    IEngine engine;
    abstract void vehicleDetails();
}
interface IEngine{
    String getEngine();
}
class DieselEngine implements IEngine{
    DieselEngine(){

    }
    public String getEngine(){
        return "Diesel";
    }
}

class PetrolEngine implements IEngine{
    PetrolEngine(){

    }
    public String getEngine(){
        return "Petrol";
    }
}

class ElectricEngine implements IEngine{
    ElectricEngine(){

    }
    public String getEngine(){
        return "Electric";
    }
}

class Car extends IVehicle{
    Car(IEngine engine){
        this.engine=engine;
    }
    public void vehicleDetails(){
        System.out.println(this.engine.getEngine()+" car");
    }
}

class Bike extends IVehicle{
    Bike(IEngine engine){
        this.engine=engine;
    }
    public void vehicleDetails(){
        System.out.println(this.engine.getEngine()+" bike");
    }
}

class Truck extends IVehicle{
    Truck(IEngine engine){
        this.engine=engine;
    }
    public void vehicleDetails(){
        System.out.println(this.engine.getEngine()+" truck");
    }
}