
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.ArrayList;
import java.util.Set;


public class list {
    public static void main(String a[]){
        //Collection<Integer> nums = new ArrayList<Integer>();//ur using an object so ur wrapping it using a wrapper class
        //List<Integer> nums = new ArrayList<Integer>();
        Set<Integer> nums = new HashSet<Integer>();
       //ur telling the collection what kind of object it can store
        nums.add(6);
        nums.add(5);//these r objects not integers
        nums.add(8);
        nums.add(2);
        Iterator<Integer> values = nums.iterator();//iterator-an object that lets metravel through a collection one element at a time
        while(values.hasNext())
            System.out.println(values.next());
//if u just wanna add values and fetch those use collection, if u wanna work with indexes use list
        for(int n : nums){
            System.out.println(n);//set doesnt give u values in any sorted format, nor does it support index value

        //System.out.println(nums.get(2));//gets value at index 
        //System.out.println(nums.indexOf(5));//gets index of specified object
        }
    }
    
}
//collections have methods to sort
//list can hv duplicate values
//set has unique values,HashSet no order, treeset will be sorted