package ID_27226.Q4;

import java.time.LocalDate;

public class Hotels extends Entity{

    private String hotelName;
    private String hotelAddress;
    private String phoneNumber;
    private String hotelEmail;

    public Hotels(int id, LocalDate createDate, LocalDate updateDate, String hotelName, String hotelAddress, String phoneNumber, String hotelEmail) throws hotelsManagementException {
        super(id, createDate, updateDate);
        if(!(phoneNumber.matches("^[0-9]{10}$")&& phoneNumber.startsWith("07")) || !hotelEmail.matches("^[a-zA-Z0-9._-]+@gmail\\.com+$")){
            throw new hotelsManagementException("invalid input");
        }
        this.hotelName = hotelName;
        this.hotelAddress = hotelAddress;
        this.phoneNumber = phoneNumber;
        this.hotelEmail = hotelEmail;
    }

    public String getHotelName() {
        return hotelName;
    }

    public void setHotelName(String hotelName) {
        this.hotelName = hotelName;
    }

    public String getHotelAddress() {
        return hotelAddress;
    }

    public void setHotelAddress(String hotelAddress) {
        this.hotelAddress = hotelAddress;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getHotelEmail() {
        return hotelEmail;
    }

    public void setHotelEmail(String hotelEmail) {
        this.hotelEmail = hotelEmail;
    }
}
