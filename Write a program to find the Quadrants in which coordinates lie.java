Day 6 coding Statement:  Write a program to find the Quadrants in which coordinates lie

Get the value of x and y coordinates as input from the user and check in which quadrant the point lies and print it.

Input

10 20

Output

This point lies in first quadrant.

Input

-10 20

Output

This point lies in second quadrant
ans:
/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/

// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y = sc.nextInt();
        if(x > 0 && y > 0){
            System.out.println("coordinate lies in first quadrent");
        }
        else if(x < 0 && y > 0){
           System.out.println("coordinate lies in second quadrent"); 
        }
        else if(x > 0 && y < 0){
            System.out.println("coordinate lies in third quadrent");
        }
        else{
            System.out.println("coordinate lies in fourth quadrent");
        }
    }
}
10 20
coordinate lies in first quadrent
-10 20
coordinate lies in second quadrent
