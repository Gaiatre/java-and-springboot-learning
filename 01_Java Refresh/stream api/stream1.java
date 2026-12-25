import java.util.*;
import java.util.function.Consumer;
import java.util.stream.Stream;
public class stream1 {
    public static void main(String a[]){
        List<Integer> nums = Arrays.asList(4,5,7,2);
        Stream<Integer> s1 =nums.stream();//converting the list into a stream of integers
        Stream<Integer> s2 = s1.filter(n->n%2==0);
        Stream<Integer> s3 = s2.map(n->n*2);
        s3.forEach(n->System.out.println(n));//u can use stream only onced
        //easier way
        int result = nums.stream()//converting the list into a stream of integers
                        .filter(n->n%2==0)//also another way is defining what the test method does in Predicate but this is shorter(predicate is an interface which uses a method test which returns a boolean)
                        .map(n->n*2)
                        .reduce(0, (c, e) -> c + e);//similarly map needs an obj of Function which is a func interface that has the method apply
        System.out.println(result);



//performing some operations on one stream will give u a new stream
//stream makes ur work easy
    
}

}
