import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Main {
    public static void printInfo(CarrotSeller seller) {
        Locale locale = Locale.getDefault();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d.M.yyyy", locale);
        String info = String.format(
                "Jméno: %s%n"
                        + "Datum narození: %s%n"
                        + "Počet sjednaných kontraktů: %d%n"
                        + "Váha prodaného zboží: %.3f tun%n"
                        + "Seniorní prodejce: %s%n",
                seller.getName(),
                seller.getDateOfBirth().format(formatter),
                seller.getNumberOfContracts(),
                seller.getTotalSoldWeight(),
                seller.isSeniorSeller() ? "ano" : "ne"
        );
        System.out.println(info);
    }
}
