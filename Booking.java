public class Booking {
    int bookingid;
    int customerid;
    int showtimeid;
    Seat seats;
    int amount;
    char status;

    Booking(int bookingid, int customerid, int showtimeid, Seat seats, int amount, char status){
        this.bookingid=bookingid;
        this.customerid=customerid;
        this.seats=seats;
        this.amount=amount;
        this.status=status;

    }


}
