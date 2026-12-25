enum Status{//status is a class, all the four are objects of status
    Running, Failed, Pending, Success;
}
public class enums {
    public static void main(String a[]){
        int i =5;
       // Status s = Status.Running;
        Status[] ss = Status.values();
        for(Status s:ss){//assign each value in the array as s
            System.out.println(s);
        }
        //System.out.println(s);
        //System.out.println(s.ordinal());
    }
}
