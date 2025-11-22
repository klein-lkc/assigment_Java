package ID_27226.Q5;
import java.time.LocalDate;

public class Company extends Entity {
    protected String companyName;
    protected String address;
    protected String phoneNumber;

    public Company(int id, LocalDate createdDate, LocalDate updatedDate,
                   String companyName, String address, String phoneNumber) throws vehicleRentalException {

        super(id, createdDate, updatedDate);

        if (!(phoneNumber.matches("^[0-9]{10}$")&&phoneNumber.startsWith("07")))
            throw new vehicleRentalException("Phone number must be exactly 10 digits");
        if (!address.matches("^[a-zA-Z ]+$"))
            throw  new vehicleRentalException("invalid input");

        this.companyName = companyName;
        this.address = address;
        this.phoneNumber = phoneNumber;
    }
}
