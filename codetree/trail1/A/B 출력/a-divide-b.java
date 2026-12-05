import java.util.Scanner;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        BigDecimal num1 = new BigDecimal(a);
        BigDecimal num2 = new BigDecimal(b);

        BigDecimal div = num1.divide(num2, 21, RoundingMode.DOWN);

        int integer = div.intValue();
        System.out.print(integer + ".");

        div = div.subtract(new BigDecimal(integer));

        for (int i = 0; i < 20; i++) {
            div = div.multiply(BigDecimal.TEN);

            int digit = div.intValue();
            System.out.print(digit);

            div = div.subtract(new BigDecimal(digit));
        }
    }
}