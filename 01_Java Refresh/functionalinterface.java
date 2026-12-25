@FunctionalInterface//basically to make sur eit has only one method, willl throw an error if u add more
interface A{
    void show(int i);
}
interface B{
    int add(int i, int j);
}

// class J implements A{
//     public void show(){
//         System.out.println("In Show");
//     }
// }


public class functionalinterface {
    public static void main(String a[]){
        A obj = (i)->// new A(){public void show()..this part we know we have to do, so instead of writing it use this lambda expression which does the same thing}
        {//if its just one variable like i, no need for the brackets around it either
                System.out.println("In Show" + i);
            };
        obj.show(5);
        B obj1 = (i, j) -> i+ j;//normally ud write the full method saying return i +j
        int result = obj1.add(5,6);
        System.out.println(result);

    }
    
}
