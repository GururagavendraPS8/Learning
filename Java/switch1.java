import java.util.*;
class switch1{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the A number: ");
        int a=sc.nextInt();
        System.out.print("Enter the B number: ");
        int b=sc.nextInt();
        System.out.println("1 is Addition.");
        System.out.println("2 is Subraction.");
        System.out.println("3 is Multiplication.");
        System.out.println("4 is Division.");
        System.out.println("5 is Modulus.");
        System.out.print("Enter the choice: ");
        int choice=sc.nextInt();
        switch(choice){
            case 1:
                System.out.println("Addition of this two values are: "+(a+b));
                break;
            case 2:
                System.out.println("Subraction of this two values are: "+ (a-b));
                break;
            case 3:
                System.out.println("Multiplication of this two values are: "+(a*b));
                break;
            case 4:
                System.out.println("Division of this two values are: "+(a/b));
                break;
            case 5:
                System.out.println("Modulus of this two values are: "+(a%b));
                break;
            default:
                System.out.println("OOPS,Enter the number within the range of 1 to 5.");
        }
        System.out.println("Using Switchcase.");

        if(choice==1){
            System.out.println("Addition of this two values are: "+(a+b));
        }
        else if(choice==2){
            System.out.println("Subraction of this two values are: "+(a-b));
        }
        else if(choice==3){
            System.out.println("Multiplication of this two values are: "+(a*b));
        }
        else if(choice==4){
            System.out.println("Division of this two values are: "+(a/b));
        }
        else if(choice==5){
            System.out.println("Modulus of this two values are: "+(a%b));
        }
        else{
            System.out.println("OOPS,Enter the number within the range of 1 to 5.");
        }
        System.out.println("Using IF ELSE");
        sc.close();
    }
}