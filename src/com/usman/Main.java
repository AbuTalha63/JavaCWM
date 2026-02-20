package com.usman;

import java.awt.*;
import java.util.Arrays;
import java.util.Date;

public class Main {
     static void main(){
        //Primitive types
        byte age = 20;//byte takes 1 byte can hold values b/w range [-128, 127]
        short accountAgeYrs = 3; //short takes up 2 bytes and holds ranges [-32K, 32K]
        int dailyWebsiteViews = 4_123_320;//mav value 4 int: [-2B, 2B], if long type declare + cast with "L"
        long totalWebsiteVisits = 99_091_234_432_239L;//long type for huge numbers, must use "L" at end
        //All these types^^^ do not hold decimal, decimal below...

        float avgTime = 23.44F;//takes 4 bytes, must cast with "F" at end
        double dailyRevenue = 221_021.78; //double takes 8 bytes, can hold larger nums
        char hostServer = 'A';//single always use single quotes for chars
        boolean websiteRunning = true;//either true or false default initialization (such as in a boolean array)
        // would be false i think


        //Reference Types
        //aka objects
        Date now = new Date();//objects are an instance of a class
        System.out.println(now);//shortcut by typing in sout
        //Reference types are copied by their References (to the address location of the object stored in memory)
        //Primitive types are copied by their values, and these values are completely separate from each other
        //Example case
        Point point1 = new Point(1, 1);
        Point point2 = point1;
        point1.x = 2;//here we are using the dot operator (.) to access a member of the object, i.e. x, and then
        // setting its value
        System.out.println(point2);//will print out x as 2

        //Strings
        //The String type is actually a reference type, and technically should be initialized as such. However,
        // since common Java gives simple way to do it below...
        String message = "Hello World" + "!!";
        System.out.println(message);
        System.out.println(message.replace(" ", " to the "));
        System.out.println(message.trim());//only trims spaces before & after String literal
        String message2 = "UPPERCASE";
        System.out.println(message2.toLowerCase() + " not anymore lol");
        System.out.println(message2);//this shows the original message remains unaffected, String Objects in
        // Java are immutable
        System.out.println(message.toUpperCase() + " " + message2.toLowerCase());

        //escape sequences
        System.out.println("\"This word has quotes\"" + " " +
                "\\I have slashes around me\\" + " "+
                "\t I have a tab" + " " +
                "From this line \n to the next line");

        //Arrays
        //Lists to store multiple variables or items. Can be String's, int's, boolean's etc.
        //old method to initialize arrays
        int[] numbers = new int[5];//we use the new keyword as it is a reference type. [number of items in array]
        numbers[0] = 1;
        numbers[1] = 5;
        numbers[2] = 3;
//        numbers[10] = 9;//invalid, would return an exception
        System.out.println(numbers + " <- not the array, cause will just print the memory location \n" +
                "in the system. to get array values use Java Array class");//
        System.out.println(Arrays.toString(numbers) + "now we get the array values");//

        //new way to initialize arrays, if you know all the items ahead of time
        int[] numbers2 = { 4, 3, 6, 1, 8 };
        System.out.println(Arrays.toString(numbers2));//prints array, not sorted
        Arrays.sort(numbers2);                        //we now mutate the array object
        System.out.println(Arrays.toString(numbers2));//printed sorted, did not have to have the sort inside the print command
        //Notice: first print was regular not sorted, then next line we sorted the array, and when we printed
        //it, it printed sorted, as we mutated the object, so from that point onwards, all uses of the object
        //will use that mutated current version


        //multi-dimensional arrays
        //can be 2 dimensional or even 3 dimensional up to 255 dimensions lol
        //og array style
        int[][] multiNumbers = new int[2][3];//2 rows 3 columns array
        multiNumbers[0][0] = 1;
        multiNumbers[1][0] = 2;
        System.out.println(Arrays.deepToString(multiNumbers));//gotta use deepToString method cause its a multiDimensiional array

        //modern method array declaration, again only if you know all the value ahead of time
        int[][] multiNumbers2 = { { 90, 82, 0 }, {111, 76, 67 } };
        System.out.println(Arrays.deepToString(multiNumbers2));

        //constants simple, add word final beforehand, and standard is uppercase
        final float PI = 3.14F;

        //arithmetic operators
        int x = 10;
        int y = 3;
        int sum = x+y;
        System.out.println(sum);
        int difference = x-y;
        System.out.println(difference);
        int product = x*y;
        System.out.println(product);
        int remainder = x%y;
        System.out.println(remainder);//will give remainder only
        int quotient = x/y;
        System.out.println(quotient);//will give integer number, to get full see below
        double quotient2 = (double)x / (double)y;
        System.out.println(quotient2);//will give quotient with remainder
        //increment operators
        x++;
        System.out.println(x);//will increment x by 1
        x--;
        System.out.println(x);//will decrement x by 1
        //postfix vs. prefix
        //you can also write ++x instead of x++
        //diff is here
        x=1;
        y=x++;
        System.out.println(y + "This printed 1 since the valuse of x was copied to y, then x was incremented.");
        y=++x;//this increments value by one then copies value to y

        //compound operators
        x+=3;//takes value of x and increases by 3
        int z = 9;
        z /= 3;//result: 3








    }//end of main() method
}//end of Main class
