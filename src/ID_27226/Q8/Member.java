package ID_27226.Q8;

    import java.time.LocalDate;

    public class Member extends Book {
        protected String memberName;
        protected int memberId;
        protected String contactNumber;

        public Member(int id, LocalDate createdDate, LocalDate updatedDate,
                      String libraryName, String location, String phoneNumber,
                      String sectionName, String sectionCode,
                      String title, String author, String ISBN,
                      String memberName, int memberId, String contactNumber) throws libraryException {
            super(id, createdDate, updatedDate, libraryName, location, phoneNumber, sectionName, sectionCode, title, author, ISBN);
            if (memberId <= 0 || !memberName.matches("^[a-zA-Z ]*$"))
                throw new libraryException("invalid ");
            if (!contactNumber.matches("^[0-9]{10}$") || !contactNumber.startsWith("07"))
                throw new libraryException("invalid ");
            this.memberName = memberName;
            this.memberId = memberId;
            this.contactNumber = contactNumber;
        }

        public String getMemberName() {
            return memberName;
        }

        public void setMemberName(String memberName) {
            this.memberName = memberName;
        }

        public int getMemberId() {
            return memberId;
        }

        public void setMemberId(int memberId) {
            this.memberId = memberId;
        }

        public String getContactNumber() {
            return contactNumber;
        }

        public void setContactNumber(String contactNumber) {
            this.contactNumber = contactNumber;
        }
    }


