import java.util.*;
public class binarysearch {
    public static int binary(int[] arr,int element){
        int a=arr.length;
        int start=0;
        int end=a-1;
        
        while(start<=end){
            int mid = start + (end - start) / 2;
            if(arr[mid]==element){
                return mid;
            }
            else if(element>arr[mid]){
                start=mid+1;

            }else{
                end=mid-1;
            }
        }
        return -1;
        


    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size");
        int size=sc.nextInt();
        int[] arr=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter the element to search after the array sorted");
        int element=sc.nextInt();
        Arrays.sort(arr);
        int result=binary(arr,element);
        if(result ==-1){
            System.out.println("Element not found");
        }
        else{
            System.out.println("Element found at position "+(result+1));
        }
        
    }
    
}
