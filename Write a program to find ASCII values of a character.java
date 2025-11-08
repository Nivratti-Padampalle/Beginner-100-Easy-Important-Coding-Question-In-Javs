Day 3 coding Statement: Write a program to find ASCII values of a character

Description:

Get an input character from the user and give the ASCII value of the given input as the output.

Input:

b

Output:

98

Input:

B

Output:

66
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
        System.out.println(val);
    }
}
B
66
