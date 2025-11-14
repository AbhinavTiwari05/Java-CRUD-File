public class AddAndCheck {
    public static void main(String[] args) {
        int num1 = 5;
        int num2 = 4;

        int sum = num1 + num2;

        System.out.println("First number: " + num1);
        System.out.println("Second number: " + num2);
        System.out.println("Sum: " + sum);


        if (sum % 2 == 0) {
            System.out.println("The sum is even.");
        } else {
            System.out.println("The sum is odd.");
        }
    }
}
