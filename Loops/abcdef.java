package Loops;
import java.util.*;
public class abcdef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int ascii = 97;
        for(int i=1;i<=n;i++){
            for(int j=1;j<i;j++){
                System.out.print((char)ascii+" ");
                ascii++;
            }
            System.out.println();
        }
    }
}
