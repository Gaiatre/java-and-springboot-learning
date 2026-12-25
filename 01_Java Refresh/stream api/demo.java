import java.util.*;
import java.util.function.Consumer;
public class demo {
    public static void main(String a[]){
        List<Integer> nums = Arrays.asList(4,5,7,2);
        nums.forEach(n->System.out.println(n));//list method u can use to print every element
        Consumer<Integer> con = new Consumer<Integer>()
        {
            public void accept(Integer n){
                System.out.println(n);
            }
        };

        nums.forEach(con);
        //orr we can do this

        Consumer<Integer> con1 = (Integer n)->System.out.println(n);
        nums.forEach(con1);
        //to make it even shorter replace con in line 18
        nums.forEach(n->System.out.println(n));//no need for line 17 at all
            
        


        // int sum=0;

        // for(int n:nums){
        //     if(n%2==0){
        //         n=n*2;
        //         sum=sum +n;
        //     }
        // }


        // System.out.println(nums);
    }
    //stream is an interface that provides multiple methods
}
