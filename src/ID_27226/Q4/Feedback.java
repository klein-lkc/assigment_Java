package ID_27226.Q4;

import java.time.LocalDate;

public class Feedback extends Bill{

    private int rating;
    private String comments;

    public Feedback(int id, LocalDate createDate, LocalDate updateDate, String hotelName, String hotelAddress, String phoneNumber, String hotelEmail, int roomNumber, String roomType, double pricePerNight, String customerName, String customerEmail, String customerNumber, LocalDate bookingDate, LocalDate checkInDate, LocalDate checkOutDate, String serviceName, double serviceCost, String paymentMethod, LocalDate paymentDate, double roomCharge, double serviceCharge, double totalBill, int rating, String comments) throws hotelsManagementException {
        super(id, createDate, updateDate, hotelName, hotelAddress, phoneNumber, hotelEmail, roomNumber, roomType, pricePerNight, customerName, customerEmail, customerNumber, bookingDate, checkInDate, checkOutDate, serviceName, serviceCost, paymentMethod, paymentDate, roomCharge, serviceCharge, totalBill);
        if (rating < 1 || rating > 5 || comments == null || comments.isEmpty()) {
            throw new hotelsManagementException("invalid input");
        }
        this.rating = rating;
        this.comments = comments;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }
}
