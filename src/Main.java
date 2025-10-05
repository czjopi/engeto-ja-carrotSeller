import java.time.LocalDate;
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

    public static void main(String[] args) {
        CarrotSeller seller1 = new CarrotSeller();
        seller1.setName("Josef Votruba");
        seller1.setDateOfBirth(LocalDate.of(1974, 11, 20));
        seller1.setNumberOfContracts(3400);
        seller1.setTotalSoldWeight(21735.476);
        seller1.setSeniorSeller(true);

        printInfo(seller1);

        CarrotSeller seller2 = new CarrotSeller();
        seller2.setName("František Dobrota");
        seller2.setDateOfBirth(LocalDate.of(2000, 1, 12));
        seller2.setNumberOfContracts(20);
        seller2.setTotalSoldWeight(5.8);

        printInfo(seller2);
    }
}
