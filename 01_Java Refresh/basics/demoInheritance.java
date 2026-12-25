package basics;
/*class AdvCalc extends Calculator{//advcalc is a subclass, calculator is a superclass
    public int multi(int n1, int n2){
        return n1*n2;
    }

    public int div(int n1, int n2){
        return n1/n2;
    }
}*/

class VeryAdvCalc extends AdvCalc{
    public double square(int n1, int n2){
        return Math.pow(n1, n2);
    }
}

public class demoInheritance {

    public static void main(String a[]){
        //AdvCalc obj = new AdvCalc();
        VeryAdvCalc obj = new VeryAdvCalc();
        int r1 = obj.add(4,5);
        int r2 = obj.sub(7,3);
        int r3 = obj.multi(2,3);
        int r4 = obj.div(8,4);
        double r5 = obj.square(2, 3);
        System.out.println(r1 + " " + r2 + " " + r3 + " " + r4 + " " + r5);
    }
    
}
