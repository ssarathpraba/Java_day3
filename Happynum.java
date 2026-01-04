import java.util.Scanner;
public class Happynum {
    String display(int n){
        boolean a=isHappy(n);
        return a==true?"HAPPY NUMBER":"NOT A HAPPY NUMBER";
    }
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
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Happynum ob=new Happynum();
        System.out.print("Enter the number:");
        int a=sc.nextInt();
        String result=ob.display(a);
        System.out.println(result);
    }
}
