import java.util.*;
public class Removelastnumber {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num=sc.nextInt();
        num/=10;
        System.out.print(num);
        sc.close();
    }
}
