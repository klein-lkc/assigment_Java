package ID_27226.Q5;

    import java.time.LocalDate;

    public class Rental extends Customer {
        protected LocalDate rentalDate;
        protected LocalDate returnDate;
        protected int rentalDays;

        public Rental(int id, LocalDate createdDate, LocalDate updatedDate,
                      String companyName, String address, String phoneNumber,
                      String branchName, String locationCode,
                      String vehicleType, String registrationNumber, double dailyRate,
                      String customerName, String licenseNumber, String contactNumber,
                      LocalDate rentalDate, LocalDate returnDate, int rentalDays)
                throws vehicleRentalException {

            super(id, createdDate, updatedDate, companyName, address, phoneNumber,
                    branchName, locationCode,
                    vehicleType, registrationNumber, dailyRate,
                    customerName, licenseNumber, contactNumber);

            if (rentalDays <= 0)
                throw new vehicleRentalException("Rental days must be greater than 0");

            this.rentalDate = rentalDate;
            this.returnDate = returnDate;
            this.rentalDays = rentalDays;
        }
    }


