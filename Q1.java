import java.util.Scanner;

public class Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt(); 
        for(int i = 0; i < t; i++) {
            int n = sc.nextInt(); 
            int c = sc.nextInt(); 
            int m = sc.nextInt(); 

            int chocolates = n / c; 
            int wrappers = chocolates;
            int total = chocolates;
            while(wrappers >= m) {
                int free = wrappers / m; 
                total = total + free;
                wrappers = (wrappers % m) + free;
            }
            System.out.println(total);
        }
    }
}