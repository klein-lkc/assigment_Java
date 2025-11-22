package ID_27226.Q7;

import java.time.LocalDate;

    public class Agent extends Agency {
        private String agentName;
        private String email;
        private String licenseNumber;

        public Agent(int id, LocalDate createdDate, LocalDate updatedDate,
                     String agencyName, String location, String phoneNumber,
                     String agentName, String email, String licenseNumber) throws realEstateException {

            super(id, createdDate, updatedDate, agencyName, location, phoneNumber);

            if (!email.matches("^[A-Za-z0-9_.-]+@gmail\\.com$")|| !licenseNumber.matches("^[A-Za-z0-9 ]*$"))
                throw new realEstateException("Invalid email format");
            if (!agentName.matches("^[A-Za-z]*$"))
                throw new realEstateException("Invalid agent name");
            this.agentName = agentName;
            this.email = email;
            this.licenseNumber = licenseNumber;
        }
    }


