
import java.util.Scanner;

public class Sum {
    int summ(int n){
    int rem=0;
    int total=0;
    while(n>0){
        rem=n%10;
        total+=rem;
        n=n/10;
    }return total;
}
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Sum ob=new Sum();
        System.out.print("Enter the number:");
        int n=sc.nextInt();
        int a=ob.summ(n);
        System.out.println("SUM of the given digits:"+a);
    }
}
