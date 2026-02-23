package Loops;
import java.util.*;
public class aabbb {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int ascii = 65; // ASCII value of 'a'
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print((char)ascii);
            }
            ascii++; // Move to the next character
            System.out.println();
        }
    }
}
