import java.util.Scanner;
public class IntegerToBinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an Integer Number");
        int number = sc.nextInt();

        String binaryNumber = Integer.toBinaryString(number);
        System.out.println("Binary Number Is: " + binaryNumber);
    }
}