import java.util.Scanner;
public class DecimalToOctal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Decimal Number");
        int number = sc.nextInt();

        String octal = Integer.toOctalString(number);
        System.out.println("The Equivalent Octal Number Is:" + octal);
    }
}
