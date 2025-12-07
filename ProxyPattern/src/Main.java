public class Main {
    public static void main(String[] args) {
        IDataService dataService=new ProxyDataService(new DataServiceServer());
        dataService.getData();
    }
}

//remote Proxy


interface IDataService{
    void getData();
}
class ProxyDataService implements IDataService{
    IDataService dataService;
    ProxyDataService(IDataService dataService){
        this.dataService=dataService;
    }
    public void getData(){
        System.out.println("calling the server");
        dataService.getData();
    }
}
class DataServiceServer implements IDataService{
    DataServiceServer(){

    }
    public void getData(){
        System.out.println("Sending the data");
    }
}


//Protected Proxy

//interface IImage{
//    void display();
//}
//class ProxyImage implements IImage{
//    private final User user;
//    IImage image;
//    ProxyImage(User user,IImage image){
//        this.user=user;
//        this.image=image;
//    }
//    public void display(){
//        if(user.isPremium){
//            image.display();
//        }else{
//            System.out.println("Buy Premium membership to unlock");
//        }
//    }
//}
//class Image implements IImage{
//    Image(){
//
//    }
//    public void display(){
//        System.out.println("Displaying the image");
//    }
//}
//class User{
//    boolean isPremium;
//    User(){
//        isPremium=false;
//    }
//    void buy(){
//        isPremium=true;
//    }
//    void sell(){
//        isPremium=false;
//    }
//}

//virual Proxy

//interface IImage{
//    void display();
//}
//class ProxyImage implements IImage{
//    IImage image;
//    ProxyImage(){
//    }
//    public void display(){
//        if(this.image==null){
//            this.image=new Image();
//        }
//        this.image.display();
//    }
//}
//class Image implements IImage{
//    Image(){
//        System.out.println("expensive operation");
//    }
//    public void display(){
//        System.out.println("displaying the image");
//    }
//}

