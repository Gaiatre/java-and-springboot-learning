

class A{
    public void show(){
        System.out.println("in A show");

    }
}

class B extends A{
    public void show(){
        System.out.println("in B show");
    }

}

class C extends A{

}


public class polymorphism {
    public static void main(String a[]){
        A obj = new A();
        obj.show();

        obj = new B();//reference type is still A but object is B, polymorphism. obj.show behaves differently with different objects. its runtime polymorphism. this methiod is dynamic method dispatch
        obj.show();
    }
    
}
