import java.util.*;
public class findlastnumber {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int digit=num%10;
        System.out.print(digit);
        sc.close();
    }
}