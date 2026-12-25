import java.util.HashMap;
import java.util.Map;

public class map {
    public static void main(String a[]){
        Map<String, Integer> students = new HashMap<>();//hash table is synchronnised, preferable if u have multiple threads
        students.put("Gayatri", 56);//
        students.put("Niharika", 86);
        students.put("sahasra", 73);
        students.put("MAnasa", 50);
//key cant be repeated
        System.out.println(students);
        System.out.println(students.keySet());
        for(String name : students.keySet())
            System.out.println(name + "  : " + students.get(name));


    }
    
}
