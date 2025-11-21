import java.util.Scanner;
public class BinaryToDecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Binary Number");
        String number = sc.nextLine();

        int decimal = Integer.parseInt(number,2);
        System.out.println("The Equivalent Decimal Number Is: " + decimal);
    }
}
