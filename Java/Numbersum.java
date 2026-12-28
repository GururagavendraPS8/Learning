import java.util.*;
public class Numbersum{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number to sum: ");
        int num=sc.nextInt();
        System.out.print("Enter the number want to remove: ");
        int remove=sc.nextInt();
        int sum=0;
        while(num>0){
            int digit =num%10;
            if(digit!=remove){
                sum+=digit;
            }
            num/=10;
        }
        System.out.println("The number you wanted to sum is: "+sum);
        sc.close();
    }
}
