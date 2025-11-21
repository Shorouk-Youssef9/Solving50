import java.util.Scanner;
public class HexadecimalTo3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Convert to Decimal
        System.out.println("Enter a Hexadecimal Number");
        String hex1 = sc.nextLine();

        int decimal = Integer.parseInt(hex1, 16);
        System.out.println("The Equivalent Decimal Number Is: " + decimal);

        //Convert to Binary
        System.out.println("Enter a Hexadecimal Number2");
        String hex2 = sc.nextLine();

        int decimal2 = Integer.parseInt(hex2, 16);

        String binary = Integer.toBinaryString(decimal2);
        System.out.println("The Equivalent Binary Number Is: " + binary);

        //Convert to Octal
        System.out.println("Enter a Hexadecimal Number3");
        String hex3 = sc.nextLine();

        int decimal3 = Integer.parseInt(hex3, 16);

        String octal = Integer.toOctalString(decimal3);
        System.out.println("The Equivalent Octal Number Is: " + octal);

    }
}