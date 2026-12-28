/*
import java.util.*;
class practice{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num=sc.nextInt();
        int even_sum=0;
        while(num>0){
            int digit=num%10;
            if(digit%2==0){
                even_sum+=digit;
            }
            num/=10;
        }
        System.out.println(even_sum);
        sc.close();
    }
}
*/
/* 
import java.util.*;
class practice{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num=sc.nextInt();
        int largest=0;
        while(num>0){
            int digit=num%10;
            if(largest<digit){
                largest=digit;
            }
            num/=10;
        }
        System.out.print(largest);
        sc.close();
    }
}*/
/*
import java.util.*;
class practice{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num=sc.nextInt();
        int smallest=9;
        while(num>0){
            int digit=num%10;
            if(smallest>digit){
                smallest=digit;
            }
            num/=10;
        }
        System.out.println(smallest);
        sc.close();
    }
}*/
import java.util.*;
class practice{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num=sc.nextInt();
        int original=num;
        while(num>0){
            int digit=num%10;
            int count=0;
            int temp=original;
            while(temp>0){
                int rem=temp%10;
                if(rem==digit){
                    count++;
                }
                temp/=10;
            }
            if(count>1){
                System.out.println(digit+" : "+count);
                }
                num/=10;
        }
        sc.close();
    }
}