
import java.util.Scanner;

public class Guessnum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int secret=18;
        int num;
        do { 
            num=sc.nextInt();
            if(num==secret){
                System.out.println("Congratulations");
            }
            else{
                System.out.println("Wrong guess.Try guessing again");
            }
        } while (num!=secret);
    }
}
