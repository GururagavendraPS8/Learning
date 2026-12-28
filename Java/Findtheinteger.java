import java.util.*;
public class Findtheinteger {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number:");
        int num=sc.nextInt();
        System.out.print("Enter the number's position: ");
        int position=sc.nextInt();
        for(int i=0;i<position;i++){
            num/=10;
        }
        int digit=num%10;
        System.out.print(digit);
        sc.close();
    }
}