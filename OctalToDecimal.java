import java.util.Scanner;
public class OctalToDecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Octal Number");
        String octal = sc.nextLine();

        int decimal = Integer.parseInt(octal, 8);

        System.out.println("The Equivalent Binary Number Is:" + decimal);
    }
}