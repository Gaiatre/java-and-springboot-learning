
class A{
    public void showTheDataWhichBelongsToThisClass(){
        System.out.println("in A Show");
    }
}
class B extends A{
    @Override//telling the compiler thatu wanna override some method in the superclass
    public void showTheDataWhichBelongsToThisClass(){
        System.out.println("in B Show");
    }
}

public class annotations {
    public static void main(String a[]){
        B obj = new B();
        obj.showTheDataWhichBelongsToThisClass();

    }
    
}
