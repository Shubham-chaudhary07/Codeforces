import java.util.Scanner;
 
public class A750 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int k=sc.nextInt();
        int sum=0;
        int i=0;
        int diff=240-k;
 
        while(i<a&&sum+(i+1)*5<=diff ){
 
                i++;
                sum+=i*5;
 
 
 
        }
        System.out.println(i);
    }
}