//class->class,interface->interface==> extends
//class-> interface==>implements

interface J{//by default every method is public abstract, variables r final and static
     int age=44;
     String area= "Mumbai";
     void show();
     void config();
//basically telling u themethods, u have to implement it later
}

class K implements J{//one class can implement multiple interfaces like J,X
    public void show(){
        System.out.println("in show");
    }

    public void config(){
        System.out.println("in config");
    }
}
public class interfaces {
    public static void main(String a[]){
        J obj = new K();
        obj.show();
        obj.config();
        System.out.println(J.area);

    }
    
}
