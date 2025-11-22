package ID_27226.Q5;

    import java.time.LocalDate;

    public class Vehicle extends Branch {
        protected String vehicleType;
        protected String registrationNumber;
        protected double dailyRate;

        public Vehicle(int id, LocalDate createdDate, LocalDate updatedDate,
                       String companyName, String address, String phoneNumber,
                       String branchName, String locationCode,
                       String vehicleType, String registrationNumber, double dailyRate)
                throws vehicleRentalException {

            super(id, createdDate, updatedDate, companyName, address, phoneNumber,
                    branchName, locationCode);

            if (dailyRate <= 0)
                throw new vehicleRentalException("Daily rate must be greater than 0");
            if (vehicleType == null || !vehicleType.matches("^[a-zA-Z ]+$"))
                throw  new vehicleRentalException("invalid vehicle type");
            if (registrationNumber == null || !registrationNumber.matches("^[a-zA-Z0-9]+$"))

            this.vehicleType = vehicleType;
            this.registrationNumber = registrationNumber;
            this.dailyRate = dailyRate;
        }
    }


