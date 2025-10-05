import java.time.LocalDate;

public class CarrotSeller {
    private String name;
    private LocalDate dateOfBirth;
    private int numberOfContracts;
    private double totalSoldWeight; // in tons
    private boolean isSeniorSeller;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public int getNumberOfContracts() {
        return numberOfContracts;
    }

    public void setNumberOfContracts(int numberOfContracts) {
        this.numberOfContracts = numberOfContracts;
    }

    public double getTotalSoldWeight() {
        return totalSoldWeight;
    }

    public void setTotalSoldWeight(double totalSoldWeight) {
        this.totalSoldWeight = totalSoldWeight;
    }

    public boolean isSeniorSeller() {
        return isSeniorSeller;
    }

    public void setSeniorSeller(boolean isSeniorSeller) {
        this.isSeniorSeller = isSeniorSeller;
    }
}
