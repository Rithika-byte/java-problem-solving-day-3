import  java.util.*;
public class Color {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        colors(arr);
    }

    
    public static void colors(int[] arr){
        int mid=0;
        int low=0;
        int high=arr.length-1;
        while(low<=high){
            if(arr[mid]==0){
                int temp=arr[low];
                arr[low]=arr[mid];
                arr[mid]=temp;
                mid++;
                low++;

            }
            else if(arr[mid]==1){
                mid++;
            }
            else{
                int temp=arr[mid];
                arr[mid]=arr[high];
                arr[high]=temp;
                high--;
            }
        }
    }

    for(int i=0;i<n;i++){
        System.out.println(arr[i]+" ");
    }
}
