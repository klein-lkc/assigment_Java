package ID_27226.Q4;

import java.time.LocalDate;

public class Room extends Hotels{
    private int roomNumber;
    private String roomType;
    private double pricePerNight;

    public Room(int id, LocalDate createDate, LocalDate updateDate, String hotelName, String hotelAddress, String phoneNumber, String hotelEmail, int roomNumber, String roomType, double pricePerNight) throws  hotelsManagementException {
        super(id, createDate, updateDate, hotelName, hotelAddress, phoneNumber, hotelEmail);
        if(pricePerNight <0 || !(roomType.equalsIgnoreCase("single") || roomType.equalsIgnoreCase("double") || roomType.equalsIgnoreCase("suite")) ) {
            throw new hotelsManagementException("invalid input");
        }
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.pricePerNight = pricePerNight;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(double pricePerNight) {
        this.pricePerNight = pricePerNight;
    }
}
