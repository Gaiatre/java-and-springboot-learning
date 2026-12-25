package basics;
class Human{
    private int age;//cant be accessed fro outside this class
    private String name;

    public Human(){
        age =12;
        name = "John";
       // System.out.println("in constructor");//constructor is called everytime u create an object, in this example obj
    }
    public Human(int a, String n){//parametrized constructor
        age =a;
        name = n;

    }
//since u cant access it u use getters & setters
    public int getAge(){
        return age;//returns whatevr value of age u set age to
    }
    //this is a setter.
    public void setAge(int age){
        this.age = age;//this.age is the the variable in the current object, age is the parameter passed in this method
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
}

public class demoConstructors {
    public static void main(String a[]){
        Human obj = new Human();
        Human obj1 = new Human(18,"Navin");
        //obj.setAge(30);
        //obj.setName("gayatri");
        System.out.println(obj.getName()+":"+ obj.getAge());
        System.out.println(obj1.getName()+":"+ obj1.getAge());
    }
    
}
