
import java.util.Scanner;

public class Hailstone {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        while(n>1){
            if(n%2==0){
                System.out.print(n/2+" ");
                n=n/2;
            }
            else{
                System.out.print((n*3)+1+" ");
                n=(n*3)+1;
            }
        }
    }
}

