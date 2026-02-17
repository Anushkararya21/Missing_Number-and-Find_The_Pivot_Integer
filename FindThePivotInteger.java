import java.util.Scanner;

public class FindThePivotInteger {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

      
         int totalSum = n * (n + 1) / 2;
        
        int leftSum = 0;
        
        for (int x = 1; x <= n; x++) {
            
            leftSum += x;
            
            int rightSum = totalSum - leftSum + x;
            
            if (leftSum == rightSum) {
                System.out.println(x);
            }
        }
        
       // System.out.println("Done"); 
    }
}