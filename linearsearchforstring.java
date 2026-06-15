import java.util.*;
public class linearsearchforstring {
    public static int linear(String str,char element){
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)==element){
                return i;

            }
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the string");
        String str=sc.nextLine();
        System.out.println("Enter the char value to search");
        char element=sc.next().charAt(0);
        int result=linear(str, element);
        if(result>=0){
            System.out.println("element found at "+(result+1));

        }
        else{
            System.out.println("Element not found");
        }

        
    }
    
}
