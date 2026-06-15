import java.util.*;
public class linearsearch{
    public static int linear(int[] arr,int element){
        for(int i=0;i<arr.length;i++){
            if(arr[i]==element){
                return i;
            }
            
        }
        return -1;


    }
    public static void main(String[] args){
        int[] arr=new int[5];
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<5;i++){
            arr[i]=sc.nextInt();

        }
        System.out.println("Enter the element to search");
        int element=sc.nextInt();
        int result=linear(arr,element);
        if(result>=0){
            System.out.println("Element in array at position"+result+1);
        }
        else{
            System.out.println("Element not found");
        }


    }

}  