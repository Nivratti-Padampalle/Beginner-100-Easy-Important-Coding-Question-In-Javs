Day 50 coding Statement : Given an integer array of size N. Write Program to find sum of positive square elements in the array.

Sample input 1 :

4 1 2 3 4

Sample output 1 :

30

Explanation :

(1 + 4 + 9 + 16) = 30

Sample input 2 :

4 -1 -2 -3 -4

Sample output 2 :

30

Explanation :

(1 + 4 + 9 + 16) = 30
ans:
/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/
import java.util.Scanner;
import java.util.HashSet;
import java.util.Set;
public class Main
{
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    int size = sc.nextInt();
	    int numsx[] = new int[size];
	    for(int i = 0; i < size; i++){
	        numsx[i] = sc.nextInt();
	    }
	    Set<Integer> set = new HashSet<>();
	    int sum = 0;
	   for(int i = 0; i < size; i++){
	       if(!set.contains(numsx[i])){
	           set.add(numsx[i]);
	       sum += (numsx[i] * numsx[i]);
	       }
	   }
	   System.out.println(sum);
	}
}