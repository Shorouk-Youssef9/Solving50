import java.util.Scanner;
public class BinaryToHexa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Binary Number");
        String number = sc.nextLine();

        int decimal = Integer.parseInt(number,2);

        String hexadecimal = Integer.toHexString(decimal);
        System.out.println("The Hexadecimal Equivalent Is: " + hexadecimal.toUpperCase());
    }
}
