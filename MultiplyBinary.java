import java.util.Scanner;
    public class MultiplyBinary {
        public static String multiplyBinary(String binary1, String binary2) {
            int num1 = Integer.parseInt(binary1, 2);
            int num2 = Integer.parseInt(binary2, 2);

            int product = num1 * num2;

            return Integer.toBinaryString(product);
        }
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.println("Enter a Binary num 1 ");
            String b1 = sc.nextLine();

            System.out.println("Enter a Binary num 2 ");
            String b2 = sc.nextLine();

            String result = multiplyBinary(b1, b2);
            System.out.println("Product of " + b1 + " * " + b2 + " = " + result);
        }
    }

