package ID_27226.Q4;

import java.time.LocalDate;

public class Customer extends Room{
    private String customerName;
    private String customerEmail;
    private String customerNumber;

    public Customer(int id, LocalDate createDate, LocalDate updateDate, String hotelName, String hotelAddress, String phoneNumber, String hotelEmail, int roomNumber, String roomType, double pricePerNight, String customerName, String customerEmail, String customerNumber) throws hotelsManagementException{
        super(id, createDate, updateDate, hotelName, hotelAddress, phoneNumber, hotelEmail, roomNumber, roomType, pricePerNight);
        if(!customerNumber.matches("^[0-9]{10}$")|| !customerNumber.startsWith("07") || !customerEmail.matches("^[a-zA-Z0-9._-]+@gmail\\.com+$"))
            throw new hotelsManagementException("invalid input");
        if (customerName.matches("^[a-zA-Z ]+$"))
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.customerNumber = customerNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public String getCustomerNumber() {
        return customerNumber;
    }

    public void setCustomerNumber(String customerNumber) {
        this.customerNumber = customerNumber;
    }
}
