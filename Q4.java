
import java.util.*;

public class Q4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n1=sc.nextInt();
        int n2=sc.nextInt();
        String s1=Integer.toString(n1);
        String s2=Integer.toString(n2);
        char ch[]=s1.toCharArray();
        char ch2[]=s2.toCharArray();
        Arrays.sort(ch);
        Arrays.sort(ch2);
        String str1=new String(ch);
        String str2=new String(ch2);
        if(str1.length()!=str2.length()){
            System.out.println("Differet Digits");
            return;
        }
        if(str1.equals(str2)){
            System.out.println("Same Digits");
        }
        else{
            System.out.println("Different Digits");
        }
    }
}
