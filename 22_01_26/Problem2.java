import java.util.Scanner;

public class Problem2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value for N: ");
        int n = sc.nextInt();
        int sum = 0;
        System.out.println("Numbers from 1 to N:");
        for(int i = 1; i <= n; i++) {
            System.out.print(i + " ");
            sum += i;
        }
        System.out.println("Even numbers:");
        int i = 1;
        while(i <= n) {
            if(i % 2 == 0)
                System.out.print(i + " ");
            i++;
        }
        System.out.println("Sum = " + sum);
    }
}
