
public class Main {
    public static void main(String[] args) {

    }
}

//early initialization
class DatabaseEarly{
    final static DatabaseEarly dbe=new DatabaseEarly();
    private DatabaseEarly(){

    }
    DatabaseEarly getDbe(){
        return dbe;
    }
}

//lazy initialization
class DatabaseLazy{
    static DatabaseLazy dbl;
    private DatabaseLazy(){

    }
    public static DatabaseLazy getDbl(){
        if(dbl==null){
            dbl=new DatabaseLazy();
        }
        return dbl;
    }
}

//synchronized initilization

class DatabaseSync{
    static DatabaseSync dbs;
    private DatabaseSync(){

    }
    public static synchronized DatabaseSync getDbs(){
       if(dbs==null){
           dbs=new DatabaseSync();
       }
       return dbs;
    }
}
//synchronized initilization

class DatabaseSyncDoubleCheck{
    static DatabaseSyncDoubleCheck dbs;
    private DatabaseSyncDoubleCheck(){

    }
    public static synchronized DatabaseSyncDoubleCheck getDbs(){
        if (dbs == null) {
            synchronized (DatabaseSyncDoubleCheck.class) {
                if (dbs == null) {
                    dbs = new DatabaseSyncDoubleCheck();
                }
            }
        }
        return dbs;
    }
}