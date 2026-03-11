
import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("1.Add 2.Sub 3.Mul 4.Div");
        int n=sc.nextInt();
        int n1=sc.nextInt();
        int n2=sc.nextInt();
        switch (n) {
            case 1:
                System.out.println(n1+n2);
                break;
            case 2:
                System.out.println(n1-n2);
                break;
            case 3:
                System.out.println(n1*n2);
                break;
            case 4:
                if(n2==0){
                    System.out.println("cannot be divided");
                }
                else{
                    System.out.println(n1/n2);
                }
                 break;
            default:
                System.out.println("Enetr the correct number");
        }
    }
}
