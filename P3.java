import java.util.Scanner;

public class P3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the table:");
        int n=sc.nextInt();
        System.out.print("Enter the num:");
        int m=sc.nextInt();
        for(int i=1;i<=m;i++){
            System.out.println(i+"*"+n+"="+(i*n));
        }
    }
    
}
