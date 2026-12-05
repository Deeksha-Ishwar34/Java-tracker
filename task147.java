import java.util.Scanner; 
public class task147 {
    public static void main(String args[]){
        Scanner sc =new Scanner(System.in);
       System.out.println("Enter the size of the array:- ");
       int size=sc.nextInt();
       int arr[]=new int[size];
        for(int i=0;i<size;i++){
            System.out.printf("Enter element %d ",i);
            arr[i]=sc.nextInt();
        }
        posnegzeronum(arr);
     sc.close();
    }
    public static void posnegzeronum(int[] arr){
        int pos=0;
        int neg=0;
        int zero=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>0){
                pos++;
            }
            else if(arr[i]<0){
                neg++;
            }
            else{
                zero++;
            }
        }
        System.out.println("Positive numbers:- "+pos);
        System.out.println("Negative numbers:- "+neg);
          System.out.println("Zero numbers:- "+zero);
    }
}
