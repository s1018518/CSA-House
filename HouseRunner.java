/*  Name: Bryce Bolin
    Assignment: House Project Midterm
    Date: Dec 14, 2026
 */

public class HouseRunner
{
    public static void main(String[] args)
    {
        
        //create 3 house objects (one with default values)
        House house1 = new House();
        House house2 = new House("5432 Elm Street", true, 5, 6000);
        House house3 = new House("5432 Elm Street", true, 5, 6000);

        //compare two houses to each other and print the result
        System.out.println(house2.equals(house3) + "\n");

        //print one of the houses' instance variables
        System.out.println(house3.getBedrooms() + "\n");

        //change an instance variable for one of the houses
        house2.setAddress("6543 Nelm Road");
        System.out.println(house2.getAddress() + "\n");

        //print one of the houses' descriptions
        System.out.println(house2.toString() + "\n");
        
        System.out.println(house3.printShowingSchedule(10, 6, 30));


    }
}

/* Question 1: Methods and Control Structures—
* You'll be asked to write program code to create objects
* of a class and call methods, and satisfy method specifications
* using expressions, conditional statements, and iterative statements.
*/

/* Question 2: Class Design— 
* You'll be asked to write program code to define
* a new type by creating a class and satisfy method
* specifications using expressions, conditional statements,
* and iterative statements. 
*/
