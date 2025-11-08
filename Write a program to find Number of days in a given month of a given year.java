Day 7 coding Statement:  Write a program to find Number of days in a given month of a given year

Description

Get the number of month and year as input from the user and check the number of days present in that month.

Input

Enter month : 2

Enter year : 2000

Output

29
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
        int month = sc.nextInt();
        int year = sc.nextInt();
        
       switch(month){
           case 1: case 3: case 5: case 7: case 8: case 10: case 12:
               System.out.println("31");
               break;
           case 4: case 6: case 9: case 11:
               System.out.println("30");
               break;
            case 2:
                if((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)){
                    System.out.println("29");
                }
                else {
                    System.out.println("28");
                }
                break;
            default:
            System.out.println("Invalid month ");
            
       }
    }
}
ans:
2
2000
29
