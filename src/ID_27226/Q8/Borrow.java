package ID_27226.Q8;

    import java.time.LocalDate;

    public class Borrow extends Member {
        private LocalDate borrowDate;
        private LocalDate returnDate;

        public Borrow(int id, LocalDate createdDate, LocalDate updatedDate,
                      String libraryName, String location, String phoneNumber,
                      String sectionName, String sectionCode,
                      String title, String author, String ISBN,
                      String memberName, int memberId, String contactNumber,
                      LocalDate borrowDate, LocalDate returnDate) throws libraryException {
            super(id, createdDate, updatedDate, libraryName, location, phoneNumber, sectionName, sectionCode, title, author, ISBN, memberName, memberId, contactNumber);
            if (borrowDate == null || returnDate == null)
                throw new libraryException("Borrow date and return date cannot be null");
            this.borrowDate = borrowDate;
            this.returnDate = returnDate;
        }

        public LocalDate getBorrowDate() {
            return borrowDate;
        }

        public void setBorrowDate(LocalDate borrowDate) {
            this.borrowDate = borrowDate;
        }

        public LocalDate getReturnDate() {
            return returnDate;
        }

        public void setReturnDate(LocalDate returnDate) {
            this.returnDate = returnDate;
        }
    }


