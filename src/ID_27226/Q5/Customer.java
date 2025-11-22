package ID_27226.Q5;

    import java.time.LocalDate;

    public class Customer extends Vehicle {
        protected String customerName;
        protected String licenseNumber;
        protected String contactNumber;

        public Customer(int id, LocalDate createdDate, LocalDate updatedDate,
                        String companyName, String address, String phoneNumber,
                        String branchName, String locationCode,
                        String vehicleType, String registrationNumber, double dailyRate,
                        String customerName, String licenseNumber, String contactNumber)
                throws vehicleRentalException {

            super(id, createdDate, updatedDate, companyName, address, phoneNumber,
                    branchName, locationCode,
                    vehicleType, registrationNumber, dailyRate);

            if (licenseNumber.isEmpty() || !licenseNumber.matches("^[a-zA-Z0-9]+$"))
                throw new vehicleRentalException("License number cannot be empty");
            if (!contactNumber.matches("^[0-9]{10}$") || !contactNumber.startsWith("07"))
                throw new vehicleRentalException("Contact number must be a valid number");

            this.customerName = customerName;
            this.licenseNumber = licenseNumber;
            this.contactNumber = contactNumber;
        }
    }


