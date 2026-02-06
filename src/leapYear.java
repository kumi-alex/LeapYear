import java.util.Scanner;
public class leapYear {
    public static void main(String[] args) {
        //Every 4 years, except centuries, unless divisible by 400.
        // Scanner object for taking input
        Scanner enter = new Scanner(System.in);
        // variable to store year
        int year;
        //Welcome page 
        System.out.println("####################################################");
        System.out.println("####                                            ####");
        System.out.println("####          Welcome to Leap Year Finder       ####");
        System.out.println("####                                            ####");
        System.out.println("####################################################");
        System.out.println("Please enter a year to check if it's a leap year: ");
        year = enter.nextInt();
        //checking for leap year
          if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)) {
            System.out.println(year + " is a leap year.");
        } 
            else {
            System.out.println(year + " is not a leap year.");
        }
        enter.close();
    }
    
}
