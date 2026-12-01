import java.util.Scanner;

public class task146 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of the array:- ");
        int size=sc.nextInt();

        int arr[]=new int[size];

        for(int i=0;i<size;i++){
            System.out.printf("Enter element %d ",i);
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter the starting point:- ");
        int s1=sc.nextInt();

         System.out.printf("Enter the ending point:- ");
        int s2=sc.nextInt();

        int sum=0;
        for(int i=s1;i<=s2;i++){
          sum+=arr[i];
        }
         System.out.printf("Sum of the numbers from %d to %d is ",s1,s2);
         System.out.println(sum);
    }
}
