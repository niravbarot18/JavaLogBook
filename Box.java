class P2 {
    public static void main(String[] args) {
        Box bi=new Box();
        int r=bi.findsquare(21);
        System.out.println("Square is:" + r);
        System.out.println("Square is:" + bi.findsquare(20));
    }
}

class Box{
    int findsquare(int n){
        return n*n;
    }
}
