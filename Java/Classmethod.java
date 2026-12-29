import java.util.*;
class SumofInteger{
    public void sum(int num){
    int Odd_number=0;
    int Even_number=0;
    while(num>0){
        int digit=num%10;
        if(digit%2!=0){
            Odd_number+=digit;
        }
        if(digit%2==0){
            Even_number+=digit;
        }
        num/=10;
    }
        System.out.println("The given number's odd sum is: "+Odd_number);
        System.out.println("The given number's even sum is: "+Even_number);
    }
}
class Printnumber{
    void Number1(int num){
        String evendigit="";
        String odddigit="";
        while(num>0){
            int digit1=num%10;
            if(digit1%2==0){
                evendigit+=digit1 +" ";
                
            }else{
                odddigit+=digit1 +" ";
            }
                        
            num/=10;

            }
        System.out.println("Even digits: " + evendigit);
                   System.out.println("Odd digits: " + odddigit);
        }
    }

class Main{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num=sc.nextInt();
        SumofInteger summ=new SumofInteger();
        summ.sum(num);
        Printnumber pri=new Printnumber();
        pri.Number1(num);
        sc.close();
    }
}