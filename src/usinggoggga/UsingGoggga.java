/*Contributor 23/420 using gogga
when ever you wish to use code from java or from another source you can never use the og code
what you have to do is create a copy for your own ussee. This is called INSTANTIATION
1a. decide what it is that you want to make a copy of
1b. or decide what type of data the variable will be used for 
2. Give your copy a name follow the rules
3.Give it a starting value (initialse it)

NAMING OF VARIOBLES OR CLASS/OBJECTS
1.the first chracter must be a small character if it is a variable or method
2.if it is a class then use a capital letter .java is case sensitive
3. you may use letters and numbers in your name. you can not use special characters
4. use a name that is sencible and discribes what it is used for eg: if your variable 
is a discount name it disc
 */
package usinggoggga;
import it.*;
import java.awt.*;
/**
 *
 * @author Contributor
 */
public class UsingGoggga {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Gogga bug = new Gogga ();   //this is the instantiation for gogga which we call bug
        //anthing that is a method can be identified as they are followed by open and close bracts 
        //we can now use the new "copy" called bug to do everything that the og gogga class could do
        // you will notice that the insturtion to initalise a new gogga object called bug
        //has the same name as the class from which it comes
        //how do we now use our bug object . Well it is using the dot method notation.
        // take the bug object and dot it with the method we want to use from the gogga class
        // for the moment we will use int double string data type
        //int means interger
        //double that means all numbers (real)
        //string means alphanumeric ie numbers and letters
        bug.move();
        bug.setDirection(3);
        bug.move();
        bug.turnLeft();
        bug.move();
        bug.setColor(Color.GREEN);
        bug.move();
        
        
        
    }
    
}
