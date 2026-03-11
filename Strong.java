
import java.util.Scanner;

public class Strong {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int n=num;
        while(n>0){
            int digit=n%10;
            fact(digit);
            n=n/10;
        }
        // System.out.println(sum);
        // if(sum==num){
        //     System.out.println("Yes");
        // }
        // else{
        //     System.out.println("No");
        // }
    }
    public static void  fact(int n){
        int fact=1;
        for(int i=1;i<=n;i++){
            fact=fact*i;
        }
        int sum+=fact;
        System.out.println(sum);
    }
}
