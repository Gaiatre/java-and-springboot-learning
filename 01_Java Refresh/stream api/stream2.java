import java.util.*;
import java.util.function.Consumer;
import java.util.stream.Stream;
public class stream2 {
    public static void main(String a[]){
        List<Integer> nums = new ArrayList<>(size);
        Random ran = new Random();
        int size = 10_000;

        for(int i=1;i<=size;i++){
        nums.add(ran.nextInt(100));//gen a randon int from 1-100 and do it 10k times
        }
        System.out.println(nums);
        int sum = nums.stream()
                    .map(i->i*2)
                    .reduce(0,(c,e)->c+e);
        int sum1 = nums.stream()
                    .map(i->i*2)
                    .mapToInt(i->i)//used to return int stream
                    .sum();//only works on int stream

        int sum1 = nums.parallelStream()
                    .map(i->i*2)
                    .mapToInt(i->i)//used to return int stream
                    .sum();//only works on int stream

        System.out.println(sum1 + " " + sum2);

        
    }
}