import java.util.Scanner;

public class MissingNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
	int[] nums = new int[30];
        int n = nums.length;
        
        int expectedSum = n * (n + 1) / 2;
        int actualSum = 0;
        
        for(int i = 0; i < n; i++){
            actualSum += nums[i];
        }
        
        System.out.println(expectedSum - actualSum);
    }
}