package Loops;
import java.util.*;


public class Pallindrome_Number{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        
        // Handle negative numbers - negative numbers are not palindromes
        if(n < 0){
            System.out.println("Not Pallindrome (negative numbers are not palindromes)");
            return;
        }
        
        int temp = n;
        int sum = 0, r;

        while(n != 0){
            r = n % 10;
            sum = sum * 10 + r;
            n = n / 10;
        }
        System.out.println("Reverse = " + sum);
        if(sum == temp) System.out.println("Pallindrome");
        else System.out.println("Not Pallindrome");
    }
}