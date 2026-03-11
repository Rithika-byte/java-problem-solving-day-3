
import java.util.Scanner;

public class Specialnum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int start=sc.nextInt();
        int end=sc.nextInt();
        int count=0;
        for(int i=start;i<=end;i++){
            int temp=start;
            int sum=0;
            int prod=1;
            while(temp>0){
                int digit=temp%10;
                sum+=digit;
                prod*=digit;
                temp/=10;
            }
            if(sum+prod==start){
                System.out.println(i);
            }
            start++;
        }
        
    }
}
