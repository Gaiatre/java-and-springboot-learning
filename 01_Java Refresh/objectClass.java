class Laptop{
    String model;
    int price;

    public String toString(){//u can override the toString superclass
        return model + " : " + price;
    }

    public boolean equals(Laptop that){//using equals of this not object class
        if(this.model.equals(that.model) && this.price==that.price)
            return true;
        else
            return false;

    }

   
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((model == null) ? 0 : model.hashCode());
        result = prime * result + price;
        return result;
    }

    //ide generated
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Laptop other = (Laptop) obj;
        if (model == null) {
            if (other.model != null)
                return false;
        } else if (!model.equals(other.model))
            return false;
        if (price != other.price)
            return false;
        return true;
    }
} 


public class objectClass {
    public static void main(String a[]){
        Laptop obj = new Laptop();
        obj.model = "Lenovo Ideapad";
        obj.price= 1000;
        System.out.println(obj);//automaticaly calls toString

        Laptop obj1 = new Laptop();
        obj1.model="Lenovo";
        obj1.price = 1000;

        Laptop obj2 = new Laptop();
        obj2.model="Lenovo";
        obj2.price = 1000;

        boolean result = obj1.equals(obj2);
        System.out.println(result);
    }
    
}
