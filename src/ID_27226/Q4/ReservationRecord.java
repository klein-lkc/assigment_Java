package ID_27226.Q4;

import java.time.LocalDate;

public class ReservationRecord extends Feedback {

    public ReservationRecord(int id, LocalDate createDate, LocalDate updateDate, String hotelName, String hotelAddress, String phoneNumber, String hotelEmail, int roomNumber, String roomType, double pricePerNight, String customerName, String customerEmail, String customerNumber, LocalDate bookingDate, LocalDate checkInDate, LocalDate checkOutDate, String serviceName, double serviceCost, String paymentMethod, LocalDate paymentDate, double roomCharge, double serviceCharge, double totalBill, int rating, String comments) throws  hotelsManagementException {
        super(id, createDate, updateDate, hotelName, hotelAddress, phoneNumber, hotelEmail, roomNumber, roomType, pricePerNight, customerName, customerEmail, customerNumber, bookingDate, checkInDate, checkOutDate, serviceName, serviceCost, paymentMethod, paymentDate, roomCharge, serviceCharge, totalBill, rating, comments);
    }

    public double generateBill() {
        return  getRoomCharge() + getServiceCharge();

    }
}
