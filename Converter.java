import java.util.Scanner;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.Locale;

class Converter {

     public static void main(String[] args) {
        // create a scanner to read user input from the console
        Scanner sc = new Scanner(System.in);

        sc.useLocale(Locale.US); // use dot (.) as decimal separator

        System.out.print("Type amount in USD: ");
        BigDecimal usd = sc.nextBigDecimal();

        // convert from usd to mad
        BigDecimal usdToMad = new BigDecimal("9.24");
        BigDecimal mad = usd.multiply(usdToMad).setScale(2, RoundingMode.HALF_UP);

        // create a custom locale for Morocco
        Locale morocco = new Locale("en", "MA");

        // format the number with two decimal places
        NumberFormat fmt = NumberFormat.getNumberInstance(morocco);
        fmt.setMinimumFractionDigits(2);
        fmt.setMaximumFractionDigits(2);

        // final formatted string with currency 
        String formatted = fmt.format(mad) + " MAD ";
        System.out.println("Converted: " + formatted);
    }

}