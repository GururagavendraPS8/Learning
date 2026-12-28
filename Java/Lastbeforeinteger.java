import java.util.*;
public class Lastbeforeinteger {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num=sc.nextInt();
        num/=10;
        int digit=num%10;
        System.out.print(digit);
        sc.close();
    }
}
