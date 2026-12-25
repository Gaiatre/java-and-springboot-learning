class GayatriException extends Exception{
    public GayatriException(String string){
        //cuz u need to create a constructor cuz ur throwing a new object with the i dont wanna print zero
        super(string);//Exception already has a constructor that takes care of string

}
}

public class exceptionhandling {
    public static void main(String[] args) {

        int i = 20;
        int j = 0;

        int nums[] = new int[5];
        String str = null;

        try {
            j = 18 / i;
            if(j==0)
                throw new GayatriException("i dont wanna print 0");//creates an object of my custom exception class.

           // System.out.println(nums[1]);
           // System.out.println(nums[5]);
        }
        catch (GayatriException e) {
            j = 18/1;//handle the exception
            System.out.println("thats the default output" + e);
            //System.out.println("Cannot divide by zero");
        }
        catch (ArrayIndexOutOfBoundsException e) {
           
            System.out.println("Stay in your limit.");
        }
        catch (Exception e) {
            System.out.println("Something went wrong" + e);
        }

        System.out.println(j);
        System.out.println("Bye");
    }
}
