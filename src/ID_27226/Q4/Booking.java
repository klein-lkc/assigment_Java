package ID_27226.Q4;

import java.time.LocalDate;

public class Booking extends Customer{
    private LocalDate bookingDate;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;

    public Booking(int id, LocalDate createDate, LocalDate updateDate, String hotelName, String hotelAddress, String phoneNumber, String hotelEmail, int roomNumber, String roomType, double pricePerNight, String customerName, String customerEmail, String customerNumber, LocalDate bookingDate, LocalDate checkInDate, LocalDate checkOutDate) throws hotelsManagementException {
        super(id, createDate, updateDate, hotelName, hotelAddress, phoneNumber, hotelEmail, roomNumber, roomType, pricePerNight, customerName, customerEmail, customerNumber);
        if (bookingDate==null || checkInDate==null || checkOutDate==null)
            throw new hotelsManagementException("invalid input");
        this.bookingDate = bookingDate;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
    }

    public LocalDate getBookingDate() {
        return bookingDate;
    }


    public void setBookingDate(LocalDate bookingDate) {
        this.bookingDate = bookingDate;
    }

    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    public void setCheckInDate(LocalDate checkInDate) {
        this.checkInDate = checkInDate;
    }

    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }

    public void setCheckOutDate(LocalDate checkOutDate) {
        this.checkOutDate = checkOutDate;
    }
}
