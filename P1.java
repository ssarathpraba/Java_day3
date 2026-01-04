class Emp
{
 public void display()
 {
 System.out.println("From Emp method");
}
public int sum(int a,int b)
 {
  return a+b;
}
}
class P1
{
    public static void main(String args[])
    {   
         Emp e=new Emp();
         e.display();
        System.out.println("Ans : " + e.sum(100,200));
    }
}


