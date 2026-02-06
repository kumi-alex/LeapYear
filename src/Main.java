import java.util.Arrays;

public class Main{
    public static void main(String[] args) {
       String message = "Hey! Welcome to my Youtube Channel";
       System.out.println(message.toLowerCase());
       System.out.println(message.endsWith("!"));
       System.out.println(message.startsWith("hey!"));

       System.out.println(message);

       //Learning Arrays 
       int[]   numbers = new int[5];
       //initializing array traditionally
       numbers[0]=1;
       numbers[1]=4;
       numbers[3]=9;

       //predefining elements of an array
       int[] marks ={30,40,50,45,12};

       //printing the length of an array
       System.out.println(marks.length);
       Arrays.sort(marks);
       System.out.println(marks);

       // method other load 
        System.err.println(Arrays.toString(numbers));
        //multi-dimensional arrays 
        int [][] metrics = {{2,5,6},{9,7,3}};
        //printing a multi-dimensional array
        System.out.println(Arrays.deepToString(metrics));
        
        //constants 
         final float E=2.143F; 
         //Arithmetic expressions 
         //+-*/%
         // you can also cast a value from one type to another by just adding a data type in bracket next to the value 
         double results =(double)20 / (double)3;//explicit casting 
         System.out.println(results);

         //incrementing and decrement 
         int v =9;
         //augment or compound assignment operators 
         // post and prefix effect 
         int z=v++; // v is now 10 and z is now 9
         int t=++v; // v is 11 and and t is also 11 
         System.out.println(v+" "+z+" "+t);
         //order of operations(/*+-)
         // mathematically its the same as parenthesis ,division,multiplication,addition,substract. 

        //casting 
        //implicit casting is like automatic casting 
        //byte > short > int > long >float>double 
        // any other thing apart from the above other implicit casting wont be possible. 
        short gh =1;
        int yu = gh +2; //an implicit casting takes place
        System.out.println(yu);
        // another scenario of the implicit casting 
        int num3=1;
        double num4=num3+2.3 ;
        System.out.println(num4);
        // for explicit casting ... u do them manually but its works for similar data types (e.g. numeric sets, text sets etc)

        // scanario of casting of similar data type (numeric data types )
        double num5=2.8;
        int hey = (int)num5 +2;
        System.out.println(hey);
        // to cast from a string to a numeric 
        String jm="2015";
       // the syntax is the data that is being converted to dot parse datatype abbr(variable)
       // below is an example from string to integer
        int jkl=  Integer.parseInt(jm)+3; 
        // you can have the likes of float.parsefloat(Var)
        System.out.println(jkl);

        //math class for performing matheatical operations 
        //u can round a decimal with this class 
        int jam = Math.round(78.9F);
        System.out.println(jam);

        //you can ceil (the smallest integer that is greater than or equal to this a number) 
        System.out.println((int)Math.ceil(3.1)); // ceiled and explicitly casting to an integer. 

        // u can floor (the largest integer of a decimal)
        System.out.println((int)Math.floor(3.1));// floored and explicitly casting to an integer.

        // you can have the likes of max and min
       
         System.out.println(Math.max(3.1,7.8));  // found the max of two numbers 
         System.out.println(Math.min(3.1,7.8));  // found the min of two numbers 
         //setting a random number (by default produces a number btn 0 and 1 to expand the interval u would have to multiply by the ending term of the intervel of your choice  )
         System.out.println(Math.round(Math.random()*50));  // because the random would generate a decimal , here we used round also to produce an integer.



    }
}
 