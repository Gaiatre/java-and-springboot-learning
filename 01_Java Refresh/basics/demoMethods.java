package basics;
class Computer{
    public void playMusic(){
        System.out.println("Music is playing...");
    }

    public String getMeaPen(int cost){
        if (cost >= 10)

            return "Pen";
        else
            return "nothing";
    }
}

public class demoMethods {
    public static void main(String a[]){
        Computer obj = new Computer();//obj variable is stored in the stack, it links to the object which is stored in the heap
        obj.playMusic();
        String str = obj.getMeaPen(10);
        System.out.println(str);
        Calculator calc = new Calculator();
        int x =calc.add(2,3,4);
        System.out.println(x);

    }
    
}
//methods can also have the same name, diff parameters

/*class Calculator{
    public int add(int n1, int n2, int n3){
        return n1+n2+n3;
    }

    public int add(int n1, int n2){
        return n1+n2;
    }

    public int sub(int n1, int n2){
        return n1 - n2;
    }
}*/