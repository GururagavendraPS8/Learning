import java.util.*;
class function1{
     public void Occur(int num){
         for(int i=0;i<=9;i++){
             int temp=num;
             int count=0;
             while(temp>0){
                int digit=temp%10;
                if(digit==i){
                    count++;
                }
                temp/=10;
             }
             if(count>=1){
             System.out.println("Digit "+i+" appears: "+count+" times.");
         }}
     }
}
public class countoccurance {
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num=s.nextInt();
        function1 fuc=new function1();
        fuc.Occur(num);
        s.close();
    }
}