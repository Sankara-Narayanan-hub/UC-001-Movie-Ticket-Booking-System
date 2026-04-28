import java.time.LocalTime;

public class Showtime {
    int showtimeId;
    int movieId;
    int screenId;
    LocalTime startTime;
    LocalTime endTime;
    int pricing;

    Showtime(int showtimeId,int movieId, int screenId,LocalTime startTime,LocalTime endTime, int pricing){
        this.showtimeId=showtimeId;
        this.movieId=movieId;
        this.startTime=startTime;
        this.endTime=endTime;
        this.screenId=screenId;
        this.pricing=pricing;
    }

    void getAvailableSeats(Screen screen){
        for (Seat[] i:screen.seatLayout){
            for (Seat j:i){
                if (j.getStatus()=='a'){
                    System.out.println("Seat no.: "+j.number+",Seat category: "+j.category);
                }
            }
        }
    }
    boolean isFull(Screen screen){
        boolean f=false;
        for (Seat[] i:screen.seatLayout) {
            for (Seat j : i) {
                if (j.getStatus() == 'a') {
                    f = true;
                    break;
                }
            }
        }
        return f;
    }
    boolean hasStarted(){
        if (startTime.isBefore(LocalTime.now().plusMinutes(15))){
            return true;
        }
        return false;
    }
}
