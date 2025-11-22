package ID_27226.Q5;

    import java.time.LocalDate;

    public class Branch extends Company {
        protected String branchName;
        protected String locationCode;

        public Branch(int id, LocalDate createdDate, LocalDate updatedDate,
                      String companyName, String address, String phoneNumber,
                      String branchName, String locationCode) throws vehicleRentalException {

            super(id, createdDate, updatedDate, companyName, address, phoneNumber);

            if (locationCode.length() < 3)
                throw new vehicleRentalException("Location code must have at least 3 characters");
            if (!branchName.matches("^[a-zA-Z ]+$"))

            this.branchName = branchName;
            this.locationCode = locationCode;
        }
    }


