interface study{
    void Theory();
    void Practical();
}
abstract class room implements study{
    public void Theory(){
        System.out.println("Theory in classroom");
    }
}
class lab extends room{
    public void Practical(){
        System.out.println("Practical in lab");
    }
}
class Partial{
    public static void main(String[] args) {
        study s = new lab();
        s.Theory();
        s.Practical();
    }
}