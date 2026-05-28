package nbpackage;
public class calc{
    public void add(int a,int b){
        System.out.println("Addition is:" + (a+b));
    }
    public void sub(int a,int b){
        System.out.println("Substraction is:" + (a-b));
    }
    public void mul(int a,int b){
        System.out.println("Multiplication is:" + a*b);
    }
    public void div(int a,int b){
        if(b==0){
            System.out.println("Error");
        }
        else{
            System.out.println("Division is:" + a/b);
        }
    }
}