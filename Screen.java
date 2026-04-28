public class Screen {
    int screenId;
    String name;
    int totalSeats;
    Seat[][] seatLayout;

    Screen(int screenId, String name, int totalSeats, Seat[][] seatLayout){
        this.screenId = screenId;
        this.name=name;
        this.totalSeats=totalSeats;
        this.seatLayout=seatLayout;
    }


}
