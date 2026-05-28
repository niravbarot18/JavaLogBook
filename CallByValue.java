class CallByValue {
    // Method to modify the value
    void modifyValue(int data) {
        data = data + 100;
    }

    public static void main(String[] args) {
        int value = 50;
        
        CallByValue obj = new CallByValue();

        System.out.println("Before modifyValue method: " + value);

        // Call by value
        obj.modifyValue(value);

        System.out.println("After modifyValue method: " + value);
    }
}
