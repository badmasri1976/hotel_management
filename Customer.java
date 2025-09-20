package rest_inn_peace;
class Customer {
    String name;
    String phone;
    Room bookedRoom;
    Customer(String name, String phone, Room bookedRoom) {
        this.name = name;
        this.phone = phone;
        this.bookedRoom = bookedRoom;
    }
     public String toString() {
        return name + " (" + phone + ") - Booked Room: " + bookedRoom.roomNumber + " (" + bookedRoom.type + ")";
    }
}