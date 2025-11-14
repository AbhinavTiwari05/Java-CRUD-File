class Rectangle {

    private double length;
    private double breadth;

    public Rectangle() {
        this.length = 5.0;
        this.breadth = 3.0;
    }

    public Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    public double calculateArea() {
        return length * breadth;
    }

    public static void main(String[] args) {
        Rectangle defaultRectangle = new Rectangle();
        System.out.println("Default Rectangle:");
        System.out.println("Length: " + defaultRectangle.length + " cm");
        System.out.println("Breadth: " + defaultRectangle.breadth + " cm");
        System.out.println("Area: " + defaultRectangle.calculateArea() + " sq. cm");
        System.out.println();

        double customLength = 8.0;
        double customBreadth = 6.0;
        Rectangle customRectangle = new Rectangle(customLength, customBreadth);

        System.out.println("Custom Rectangle:");
        System.out.println("Length: " + customRectangle.length + " cm");
        System.out.println("Breadth: " + customRectangle.breadth + " cm");
        System.out.println("Area: " + customRectangle.calculateArea() + " sq. cm");
    }
}
//using polymorphism print student details uid name cgpa etc in java