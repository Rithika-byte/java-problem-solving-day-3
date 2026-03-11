
import java.util.Scanner;

public class Q3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int sq=n*n;
        String s=Integer.toString(sq);
        String str=Integer.toString(n);
        int sum=0;
        int len=str.length();
        int count=0;
        String res="";
        int num=0;
        for(int i=s.length()-len;i<s.length();i++){
                res+=s.charAt(i);    
        }
        num=Integer.parseInt(res);
        String res1="";
        int num2=0;
        int sum1=0;
        for(int i=0;i<s.length()-len;i++){
            res1+=s.charAt(i);
            
        }
        num2=Integer.parseInt(res1);
        int sum2=num+num2;
        if(sum2==n){
            System.out.println("K");
        }
        else{
            System.out.println("Not");
        }

    }
}
