package ID_27226.Q8;

    import java.time.LocalDate;

    public class Payment extends Fine {
        protected LocalDate paymentDate;
        protected String paymentMode;

        public Payment(int id, LocalDate createdDate, LocalDate updatedDate,
                       String libraryName, String location, String phoneNumber,
                       String sectionName, String sectionCode,
                       String title, String author, String ISBN,
                       String memberName, int memberId, String contactNumber,
                       LocalDate borrowDate, LocalDate returnDate,
                       double fineAmount, long daysLate,
                       LocalDate paymentDate, String paymentMode) throws libraryException {
            super(id, createdDate, updatedDate, libraryName, location, phoneNumber, sectionName, sectionCode,
                    title, author, ISBN, memberName, memberId, contactNumber, borrowDate, returnDate, fineAmount, daysLate);
            if (paymentMode == null || paymentMode.isEmpty())
                throw new libraryException("Payment mode cannot be empty");
            this.paymentDate = paymentDate;
            this.paymentMode = paymentMode;
        }

        public LocalDate getPaymentDate() {
            return paymentDate;
        }

        public void setPaymentDate(LocalDate paymentDate) {
            this.paymentDate = paymentDate;
        }

        public String getPaymentMode() {
            return paymentMode;
        }

        public void setPaymentMode(String paymentMode) {
            this.paymentMode = paymentMode;
        }
    }


