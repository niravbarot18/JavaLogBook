class CallByReference {
    int data = 20;

    // Method to change the value of the object's data
    void changeValue(CallByReference obj) {
        obj.data = obj.data + 100;
    }

    public static void main(String[] args) {
        CallByReference obj = new CallByReference();

        System.out.println("Before change: " + obj.data);

        // Call by reference (passing object reference)
        obj.changeValue(obj);

        System.out.println("After change: " + obj.data);
    }
}
