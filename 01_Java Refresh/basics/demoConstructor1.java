package basics;
class A{
    public A(){
        super();
        System.out.println("in A");
    }

    public A(int n){
        super();
        System.out.println("in A int");
    }

    public void show(){
        System.out.println("in A show");
    }

    public void config(){
        System.out.println("in A config");
    }
}

class B extends A{
    public B(){
        System.out.println("in B");
    }

    public B(int n){
        this();//this will first call the default constructor of this class

       // super(n);//super just calls the constructor of the super class,(n) specifies calling the parameterised constructor
       
        System.out.println("in B int");
    }
    public void show(){
        System.out.println("in B show");//this method overrides the one in A
    }
}

public class demoConstructor1 {
    public static void main(String a[]){
        B obj = new B(5);//calls the parameterised constructor of B, which also calls the default constructor of A
        obj.show();
        obj.config();
    }

    
}
