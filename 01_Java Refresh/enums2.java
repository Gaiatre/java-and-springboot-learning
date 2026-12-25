enum Laptop{
    Mackbook(2000), XPS(8000), Surface, Thinkpad(7000);//these are basically constructors
    private int price;
    private Laptop(){
        price = 5000;
        
    }

    private Laptop(int price){
        this.price = price;
        System.out.println("in laptop"+ this.name());
    }

    public int getPrice(){
        return price;
    }

    public void setPrice(int price){
        this.price=price;
        
    }

}

public class enums2 {
    public static void main(String a[]){
        for(Laptop lap : Laptop.values()){
            System.out.println(lap + ":"+ lap.getPrice());//everytime u call the object a constructor is called so first it prints that which is in the parameterised constructor, the default constructor prits nothing, just sets the price as 5k. after all the constructors r called for each object then it prints the object + the getprice value
        }
    }
    
}
