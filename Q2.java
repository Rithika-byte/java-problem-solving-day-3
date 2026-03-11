import java.util.Scanner;

public class Q2{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        freq(arr);
    }
    public static void freq(int[] arr){
        int n=arr.length;
        int freq[]=new int[n+1];
        for(int i=0;i<n;i++){
            freq[arr[i]]++;
        }
        for(int i=0;i<n;i++){
            if(freq[arr[i]]!=-1){
            System.out.println(arr[i]+" -> "+freq[arr[i]]);
            freq[arr[i]]=-1;
            }
        }
    }
}