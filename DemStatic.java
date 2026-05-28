class DemStatic{

    static int a;
    static int b=6;

    static void opr(int c){
        System.out.println("c="+c);
        System.out.println("a="+a);
        System.out.println("b="+b);
    }
    static{
        System.out.println("The Static Block:");
        a=b*2;
    }
    public static void main(String[] args){
        opr(30);
    }
} 