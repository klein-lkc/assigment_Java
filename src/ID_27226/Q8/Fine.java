package ID_27226.Q8;

    import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

    public class Fine extends Borrow {
        protected double fineAmount;   // per day
        protected long daysLate;

        public Fine(int id, LocalDate createdDate, LocalDate updatedDate,
                    String libraryName, String location, String phoneNumber,
                    String sectionName, String sectionCode,
                    String title, String author, String ISBN,
                    String memberName, int memberId, String contactNumber,
                    LocalDate borrowDate, LocalDate returnDate,
                    double fineAmount, long daysLate) throws libraryException {
            super(id, createdDate, updatedDate, libraryName, location, phoneNumber, sectionName, sectionCode,
                    title, author, ISBN, memberName, memberId, contactNumber, borrowDate, returnDate);
            if (fineAmount < 0)
                throw new libraryException("Fine amount must be ≥ 0");
            if (daysLate < 0)
                throw new libraryException("Days late must be ≥ 0");
            this.fineAmount = fineAmount;
            this.daysLate = daysLate;
        }

        // calculate total fine = fineAmount * daysLate
        public double calculateFine() {
            return fineAmount * daysLate;
        }

        // convenience: calculate daysLate from expectedReturn and actualReturn
        public static long computeDaysLate(LocalDate expectedReturn, LocalDate actualReturn) {
            if (actualReturn == null || expectedReturn == null) return 0;
            long days = ChronoUnit.DAYS.between(expectedReturn, actualReturn);
            return Math.max(0, days);
        }

        public double getFineAmount() {
            return fineAmount;
        }

        public void setFineAmount(double fineAmount) {
            this.fineAmount = fineAmount;
        }

        public long getDaysLate() {
            return daysLate;
        }

        public void setDaysLate(long daysLate) {
            this.daysLate = daysLate;
        }
    }


