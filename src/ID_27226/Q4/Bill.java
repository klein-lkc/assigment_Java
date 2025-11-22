package ID_27226.Q4;

import java.time.LocalDate;

public class Bill extends Payment{

    private double roomCharge;
    private double serviceCharge;
    private double totalBill;

    public Bill(int id, LocalDate createDate, LocalDate updateDate, String hotelName, String hotelAddress, String phoneNumber, String hotelEmail, int roomNumber, String roomType, double pricePerNight, String customerName, String customerEmail, String customerNumber, LocalDate bookingDate, LocalDate checkInDate, LocalDate checkOutDate, String serviceName, double serviceCost, String paymentMethod, LocalDate paymentDate, double roomCharge, double serviceCharge, double totalBill) throws hotelsManagementException {
        super(id, createDate, updateDate, hotelName, hotelAddress, phoneNumber, hotelEmail, roomNumber, roomType, pricePerNight, customerName, customerEmail, customerNumber, bookingDate, checkInDate, checkOutDate, serviceName, serviceCost, paymentMethod, paymentDate);
        if (roomCharge < 0 || serviceCharge < 0 || totalBill < 0)
            throw new hotelsManagementException("invalid input");
        this.roomCharge = roomCharge;
        this.serviceCharge = serviceCharge;
        this.totalBill = totalBill;
    }

    public double getRoomCharge() {
        return roomCharge;
    }

    public void setRoomCharge(double roomCharge) {
        this.roomCharge = roomCharge;
    }

    public double getServiceCharge() {
        return serviceCharge;
    }

    public void setServiceCharge(double serviceCharge) {
        this.serviceCharge = serviceCharge;
    }

    public double getTotalBill() {
        return totalBill;
    }

    public void setTotalBill(double totalBill) {
        this.totalBill = totalBill;
    }
}
