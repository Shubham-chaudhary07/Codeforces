import java.util.Scanner;
 
public class A617 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int count=0;
        for(int i=5;i>0;i--){
            count=count+(n/i);
            n=n%i;
        }
        System.out.println(count);
    }
}