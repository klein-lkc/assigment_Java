package ID_27226.Q5;

    public class Charge extends Rental {
        protected double rentalCharge;
        protected double penaltyCharge;

        public Charge(int id, java.time.LocalDate createdDate, java.time.LocalDate updatedDate,
                      String companyName, String address, String phoneNumber,
                      String branchName, String locationCode,
                      String vehicleType, String registrationNumber, double dailyRate,
                      String customerName, String licenseNumber, String contactNumber,
                      java.time.LocalDate rentalDate, java.time.LocalDate returnDate, int rentalDays,
                      double rentalCharge, double penaltyCharge)
                throws vehicleRentalException {

            super(id, createdDate, updatedDate, companyName, address, phoneNumber,
                    branchName, locationCode,
                    vehicleType, registrationNumber, dailyRate,
                    customerName, licenseNumber, contactNumber,
                    rentalDate, returnDate, rentalDays);

            if (rentalCharge < 0 || penaltyCharge < 0)
                throw new vehicleRentalException("Charges must be ≥ 0");

            this.rentalCharge = rentalCharge;
            this.penaltyCharge = penaltyCharge;
        }
    }

