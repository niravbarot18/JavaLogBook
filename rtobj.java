class box {
    double width;
    double height;
    double depth;

    // Constructor
    box(double w, double h, double d) {
        width = w;
        height = h;
        depth = d;
    }

    // Method to calculate volume
    double volume() {
        return width * height * depth;
    }
}

class rtobj {
    static box Box = new box(10, 20, 30); 
    public static void main(String[] args) {
        System.out.println("Volume of the box is: " + Box.volume());
    }
}