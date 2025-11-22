package ID_27226.Q4;

import java.security.Provider;
import java.time.LocalDate;

public class Payment extends Service {
    private String paymentMethod;
    private LocalDate paymentDate;

    public Payment(int id, LocalDate createDate, LocalDate updateDate, String hotelName, String hotelAddress, String phoneNumber, String hotelEmail, int roomNumber, String roomType, double pricePerNight, String customerName, String customerEmail, String customerNumber, LocalDate bookingDate, LocalDate checkInDate, LocalDate checkOutDate, String serviceName, double serviceCost, String paymentMethod, LocalDate paymentDate) throws  hotelsManagementException {
        super(id, createDate, updateDate, hotelName, hotelAddress, phoneNumber, hotelEmail, roomNumber, roomType, pricePerNight, customerName, customerEmail, customerNumber, bookingDate, checkInDate, checkOutDate, serviceName, serviceCost);
        if (paymentMethod== null || paymentMethod.isEmpty() || !paymentMethod.matches("^[a-zA-Z]*$")|| paymentDate==null)
            throw new hotelsManagementException("invalid input");
        this.paymentMethod = paymentMethod;
        this.paymentDate = paymentDate;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }
}

