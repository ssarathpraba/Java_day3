import java.util.Scanner;

public class Number {
    boolean isHappy(int n){
        for(int i=0;i<100;i++){
            if(n==1){
                return true;
            }n=happy(n);
        }return false;
    }
    
    int happy(int n){
        int total=0;
        int rem=0;
        while(n>0){
            rem=n%10;
            total+=(rem*rem);
            n=n/10;
        }return total;
    }
    void isPerfect(int n){
    int sum=0;
    for(int i=1;i<=n/2;i++){
        if(n%i==0){
        sum+=i;}
    }if(sum==n){
        System.out.println("Perfect Number");
    }else{
        System.out.println("Not a Perfect Number");
    }
}

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Number ob=new Number();
        System.out.print("Enter the number:");
        int n=sc.nextInt();
        ob.isPerfect(n);
        boolean a=ob.isHappy(n);
        if(a==true){
            System.out.println("");
        }else{
            System.out.println("False");
        }
    }
}
