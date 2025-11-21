import java.util.Scanner;
public class OctalToHexa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Octal Number");
        String octal = sc.nextLine();

        int decimal = Integer.parseInt(octal, 8);

        String hexadecimal = Integer.toHexString(decimal);
        System.out.println("The Hexadecimal Equivalent Is: " + hexadecimal.toUpperCase());
    }
}