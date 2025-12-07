
public class Main {
    public static void main(String[] args) {
        ComputerFacade comp=new ComputerFacade() ;
        comp.startComputer();
    }
}
class ComputerFacade{
    Bios bios;
    Memory mem;
    OS os;
    ComputerFacade(){
        bios=new Bios();
        mem=new Memory();
        os=new OS();
    }
    void startComputer(){
        bios.boot();
        mem.dataLoad();
        os.load();
        System.out.println("Computer started Successfully");
    }

}
class Memory{
    HDD hdd;
    Ram ram;
    Memory(){
        hdd=new HDD();
        ram=new Ram();
    }
    void dataLoad(){
        hdd.spin();
        ram.loadData(hdd);
    }

}
class Bios{
    Bios(){

    }
    void boot(){
        System.out.println("booting up the bios");
    }
}
class HDD{
    HDD(){

    }
    void spin(){
        System.out.println("spinning up the HDD");
    }
}
class Ram{
    Ram(){

    }
    void loadData(HDD hdd){
        System.out.println("loading the data from hdd");
    }
}
class OS{
    OS(){

    }
    void load(){
        System.out.println("Loading the OS");
    }
}