interface Computer{
    void code();
}


class laptop implements Computer{
    public void code(){
        System.out.println("Code, compile, run");
    }

}

class Desktop implements Computer{
    public void code(){
        System.out.println("code, compile,run:Faster");
        
    }
}
//if the developer can only use the method devApps when there is a laptop, it becomes inefficient, because they should be able to use a desktop as well. for flexibility use interface
class Developer{
    public void devApp(Computer lap){
        lap.code();
    }
}


public class interface2 {
    public static void main(String a[]){
        Computer lap = new laptop();
        Computer desk = new Desktop();
        Developer gayatri = new Developer();
        gayatri.devApp(desk);

    }
    
}
