import java.util.*;
public class Largestinteger {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num=sc.nextInt();
        int large=0;
        while(num>0){
            int digit=num%10;
            if(large<digit){
                large=digit;
            }
            num/=10;
        }
        System.out.print(large);
        sc.close();
    }
}
