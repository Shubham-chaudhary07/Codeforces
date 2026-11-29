import java.util.Scanner;
 
public class B1611 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-- > 0){
            int p= sc.nextInt();
            int m= sc.nextInt();
            int min=Math.min(p,m);
            int max=Math.min(min,Math.abs((p+m)/4));
            System.out.println(max);
        }
    }
}