package ID_27226.Q8;


    import java.time.LocalDate;

    public class Book extends Section {
        protected String title;
        protected String author;
        protected String ISBN;

        public Book(int id, LocalDate createdDate, LocalDate updatedDate,
                    String libraryName, String location, String phoneNumber,
                    String sectionName, String sectionCode,
                    String title, String author, String ISBN) throws libraryException {
            super(id, createdDate, updatedDate, libraryName, location, phoneNumber, sectionName, sectionCode);
            if (ISBN == null || ISBN.length() < 10)
                throw new libraryException("ISBN must be at least 10 characters");
            if (title == null || author == null || !author.matches("^[a-zA-Z]*$"))
            this.title = title;
            this.author = author;
            this.ISBN = ISBN;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getAuthor() {
            return author;
        }

        public void setAuthor(String author) {
            this.author = author;
        }

        public String getISBN() {
            return ISBN;
        }

        public void setISBN(String ISBN) {
            this.ISBN = ISBN;
        }
    }


