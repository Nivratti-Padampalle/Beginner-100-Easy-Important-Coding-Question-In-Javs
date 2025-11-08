Day 2 coding Statement : Write a program to identify if the character is an alphabet or not.

Description:

Take an input character from user and check whether it is an alphabet or not.

Input :

A

Output: 

Alphabet

Input:

7

Output:

Not an alphabet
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
        char ch = sc.next().charAt(0);
        int val = (int) ch;
        if((val >= 65 && val <= 90) || (val >= 97 && val <= 122)){
           System.out.println("Alphabet"); 
        }
        else{
            System.out.println("Not An Alphabet");
        }
    }
}
A
Alphabet
7
Not An Alphabet

