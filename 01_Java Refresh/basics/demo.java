//object+ class refresher
//Calculator is a blueprint, add is the method  inside that
/*class Calculator{
    public int add(int n1,int n2)//add is a methodddd
    {
        int r = n1 + n2;
        return r;
    }
}*/
package basics;
public class demo {
    public static void main(String a[]){
        int num1 = 4;
        int num2 = 5;
        //calc is the reference variable, its the newly created Calculator object
        Calculator calc = new Calculator();
        int result = calc.add(num1,num2);//invokng the method
        
        System.out.println(result);
         
    }
    
}

//object- properties and behaviours
//
