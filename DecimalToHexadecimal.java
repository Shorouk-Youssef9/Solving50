import java.util.Scanner;
public class DecimalToHexadecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Decimal Number");
        int decimalNumber = sc.nextInt();

        String hexadecimal = Integer.toHexString(decimalNumber);
        System.out.println("The Hexadecimal Equivalent Is: " + hexadecimal.toUpperCase());
    }
}