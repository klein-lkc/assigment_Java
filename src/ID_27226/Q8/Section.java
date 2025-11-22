package ID_27226.Q8;

    import java.time.LocalDate;

    public class Section extends Library {
         String sectionName;
         String sectionCode;

        public Section(int id, LocalDate createdDate, LocalDate updatedDate,
                       String libraryName, String location, String phoneNumber,
                       String sectionName, String sectionCode) throws libraryException {
            super(id, createdDate, updatedDate, libraryName, location, phoneNumber);
            if (sectionCode == null || sectionCode.length() < 3)
                throw new libraryException("Section code must be at least 3 characters");
            if (sectionName == null || !sectionName.matches("^[a-zA-Z]*$"))
                    throw new libraryException("Section name must be at least 3 characters");
            this.sectionName = sectionName;
            this.sectionCode = sectionCode;
        }

        public String getSectionName() {
            return sectionName;
        }

        public void setSectionName(String sectionName) {
            this.sectionName = sectionName;
        }

        public String getSectionCode() {
            return sectionCode;
        }

        public void setSectionCode(String sectionCode) {
            this.sectionCode = sectionCode;
        }
    }


