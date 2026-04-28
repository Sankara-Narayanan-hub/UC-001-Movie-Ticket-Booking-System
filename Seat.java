import java.time.LocalTime;

//interface created for Abstraction
interface race{
    void lock(Seat s);
    void release(Seat s);
    boolean isLocked(Seat s);
    void book(Seat s, Showtime t) throws Exception;

    void setStatus(char status);
    char getStatus(Seat s);
}

public class Seat implements race{
    int seatId;
    int row;
    int number;
    char category;      // can be recliner ('r'), gold ('g'), silver ('s') or couple seat ('c')
    private char status;        //can be available ('a'), locked ('l'), unlocked ('u') or booked ('b')

    Seat(int seatId,int row,int number,char category){
        this.seatId=seatId;
        this.row = row;
        this.number=number;
        this.category=category;
        this.status='a';
    }

    @Override
    public void setStatus(char status){
        this.status=status;
    }

    @Override
    public char getStatus(Seat s){
        return s.status;
    }
    char getStatus(){
        return status;
    }

    @Override
    public void lock(Seat s){
        s.status = 'l';
    }

    @Override
    public void release(Seat s){
        status = 'u';
    }

    @Override
    public boolean isLocked(Seat s){
        return getStatus(s)=='l';
    }

    @Override
    public void book(Seat s, Showtime t) throws Exception{
        if (s.isLocked(s)){
            throw new Exception("Seat no longer available");
        }
        else{
            if (t.hasStarted()){
                s.status='b';
            }
            else{
                System.out.println("Movie has started, no further bookings allowed");
                System.exit(0);
            }
        }
    }
}
