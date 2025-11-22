package ID_27226.Q4;

import java.time.LocalDate;

public class Service extends Booking {

    private String serviceName;
    private double serviceCost;

    public Service(int id, LocalDate createDate, LocalDate updateDate, String hotelName, String hotelAddress, String phoneNumber, String hotelEmail, int roomNumber, String roomType, double pricePerNight, String customerName, String customerEmail, String customerNumber, LocalDate bookingDate, LocalDate checkInDate, LocalDate checkOutDate, String serviceName, double serviceCost) throws  hotelsManagementException {
        super(id, createDate, updateDate, hotelName, hotelAddress, phoneNumber, hotelEmail, roomNumber, roomType, pricePerNight, customerName, customerEmail, customerNumber, bookingDate, checkInDate, checkOutDate);
        if (serviceCost<0)
            throw new hotelsManagementException("invalid input");
        if (!serviceName.matches("^[a-zA-Z ]+$"))
        this.serviceName = serviceName;
        this.serviceCost = serviceCost;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public double getServiceCost() {
        return serviceCost;
    }

    public void setServiceCost(double serviceCost) {
        this.serviceCost = serviceCost;
    }
}
