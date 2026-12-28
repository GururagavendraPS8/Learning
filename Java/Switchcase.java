import java.util.*;
public class Switchcase {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int days=sc.nextInt();

        String data =switch(days){
            case 1,2,3,4 -> "Monday";
            case 5,6,7 -> {
                System.out.println("Tuesday");
                yield "Two";
            }
            case 8,9,10 ->"Wednesday";
            default -> "Invalid";
        };
        System.out.println(data);
        sc.close();
    }
}