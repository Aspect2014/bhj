import java.util.Scanner;
public class okMain{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of elements in the array");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter the "+n+" Elements of the array:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        displayarr(arr,0);

    }
    public static void displayarr(int[] arr,int idx) {
    if(idx==arr.length){
        return;
    }    
    System.out.println(arr[idx]);
    displayarr(arr, idx+1);
    }

}