import java.util.Scanner;

public class Nestedif {

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int age=sc.nextInt();
        long aadhar=sc.nextLong();
        long temp=aadhar;
        int count=0;
        while(temp>0){
            long digit=temp%10;
            count++;
            temp/=101;
        }
        if(age>=18){
            if(count==8){
                System.out.print("The person is eligible to vote");
            }
            else{
                System.out.print("Need correct aadhar number");
                
            }
        }
        else{
            System.out.print("Not eligible");
        }
    }
}