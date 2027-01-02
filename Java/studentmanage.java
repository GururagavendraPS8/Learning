import java.util.*;
class studentmanage{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the total student: ");
        int n=sc.nextInt();
        int[] a=new int[n];
        int total=0;
        int highest=0;
        for(int i=0;i<a.length;i++){
            System.out.print("Enter the mark of student: "+(i+1)+":");
            a[i]=sc.nextInt();
        }
        System.out.println("\n======Students Marks=======");
        for(int i=0;i<a.length;i++){
            System.out.println((i+1)+" mark is: "+a[i]);
        }
        for(int i=0;i<a.length;i++){
            total+=a[i];
            if(a[i]>highest){
                highest=a[i];
            }
        }
        System.out.println("Total number of students: "+a.length);
        System.out.println("The highest student mark is: "+highest);
        System.out.println("The average students marks is: "+total/a.length);
        sc.close();
    }
}