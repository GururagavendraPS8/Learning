import java.util.*;
public class Evennumberadd {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num=sc.nextInt();
        int sum=0;
        while(num>0){
            int digit=num%10;
            if(digit%2==0){
                sum+=digit;
            }
            num/=10;
        }
        System.out.print("Even number total: "+sum);
        sc.close();
    }
}
