import java.util.Scanner;
public class BinaryTOctal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Decimal Number");
        String binary = sc.nextLine();

        int decimal = Integer.parseInt(binary,2);

        String octal = Integer.toOctalString(decimal);
        System.out.println("The Equivalent Octal Number Is:" + octal);
    }
}