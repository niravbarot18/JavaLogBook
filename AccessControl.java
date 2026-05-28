class AccessControl {
    private int a = 10;
    String defaultVar = "This is default";
    protected int b = 20;
    public double c= 35.40;
    
    private void displayPrivate() {
        System.out.println(a);
    }

    void display() {
        System.out.println(defaultVar);
    }

    protected void displayProtected() {
        System.out.println(b);
    }

    public void displayPublic() {
        System.out.println(c);
    }

    public static void main(String[] args) {
        AccessControl obj = new AccessControl();

        // Accessing variables
        System.out.println("Private Var: " + obj.a);  // Error: privateVar has private access
        System.out.println("Default Var: " + obj.defaultVar);
        System.out.println("Protected Var: " + obj.b);
        System.out.println("Public Var: " + obj.c);

        // Accessing methods
        obj.displayPrivate();  // Error: displayPrivate() has private access
        obj.display();
        obj.displayProtected();
        obj.displayPublic();
    }
}
