import java.util.Scanner;
 
public class B200 {
    public static void  main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        double sum=0;
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        for(int a:arr){
            sum+=a;
        }
        System.out.println((double)sum/n);
    }
}