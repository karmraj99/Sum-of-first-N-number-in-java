import java.util.*;

public class SumOfFirst_N_Number {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter the N number ");
        int num = sc.nextInt();

        int sum = 0;

        for(int n=1; n<=num; n++){
            sum= sum + n;
        }

        System.out.print("The sum of N number is "+sum);

        sc.close();
    }
}
