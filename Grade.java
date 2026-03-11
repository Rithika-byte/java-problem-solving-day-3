
import java.util.Scanner;

public class Grade {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.next().toUpperCase();
        switch(s){
            case "A":
                System.out.print("Excellent");
                break;
            case "B":
                System.err.println("Good");
                break;
            case "C":
                System.err.println("Can do better");
                break;
            case "D":
                System.err.println("Worst case");
                break;
            default:
                System.err.println("Fail");
                break;
        }
    }
}
