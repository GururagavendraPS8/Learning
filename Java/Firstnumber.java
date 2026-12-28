import java.util.*;
public class Firstnumber {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number: ");
        int num=sc.nextInt();
        while(num>=10){
           num/=10;
        }
        System.out.println(num);
        sc.close();
    }
}