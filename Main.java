import java.time.LocalTime;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        // Creating seats
        Seat[][] seats1 = new Seat[4][4];
        int t=0;
        for (int i=0; i<4; i++){
            for (int j=0; j<4; j++){
                t++;
                if (i==0) {
                    seats1[i][j] = new Seat(i + j, i+1, t, 'r');
                }
                if (i==1) {
                    seats1[i][j] = new Seat(i + j, i+1, t, 'g');
                }
                if (i==2) {
                    seats1[i][j] = new Seat(i + j, i+1, t, 's');
                }
                if (i==3) {
                    seats1[i][j] = new Seat(i + j, i+1, t, 'c');
                }
            }
        }
        Seat[][] seats2 = new Seat[5][5];
        t=0;
        for (int i=0; i<=4; i++){
            for (int j=0; j<=4; j++){
                t++;
                if (i==0) {
                    seats2[i][j] = new Seat(i + j+3, i+1, t, 'r');
                }
                if (i==1) {
                    seats2[i][j] = new Seat(i + j+3, i+1, t, 'g');
                }
                if (i==2) {
                    seats2[i][j] = new Seat(i + j+3, i+1, t, 's');
                }
                if (i>=3) {
                    seats2[i][j] = new Seat(i + j+3, i+1, t, 'c');
                }
            }
        }

        Screen screen1 = new Screen(1,"IMAX",16,seats1);
        Screen screen2 = new Screen(2,"Big Screen",25,seats2);

        Movie movie1 = new Movie(1,"Conjuring","Horror","English",8,2.5);
        Movie movie2 = new Movie(2,"Singam","Action","Tamil",7,2.0);


        Showtime showMovie1 = new Showtime(1,1,1, LocalTime.of(3,30,0),LocalTime.of(5,30,0),100);
        Showtime showMovie2 = new Showtime(2,2,2, LocalTime.of(4,30,0),LocalTime.of(6,30,0),150);

        //showMovie1.getAvailableSeats(screen1);
        boolean f=true;
        while (f){
            System.out.println("1. Show Movies");
            System.out.println("2. Book Tickets");
            System.out.println("3. Exit");

            Scanner sc = new Scanner(System.in);
            int choice = sc.nextInt();

            if (choice==1){
                System.out.println("Movie: "+movie1.title+" showtime: "+movie1.getShowtimes(showMovie1));
                System.out.println("Movie: "+movie2.title+" showtime: "+movie2.getShowtimes(showMovie2));
            }
            else if (choice==2) {
                System.out.print("Enter movie id: ");
                int id = sc.nextInt();
                if (id==1) {
                    System.out.println("Available Seats: ");
                    showMovie1.getAvailableSeats(screen1);
                    System.out.println("Enter seat number");
                    int seatNum1 = sc.nextInt();
                    int seatNum2 = sc.nextInt();
                    Booking book = new Booking(1, 1,1,seats1[seatNum1-1][seatNum2-1],showMovie1.pricing,'b');
                    try {
                        seats1[seatNum1 - 1][seatNum2 - 1].book(seats1[seatNum1 - 1][seatNum2 - 1], showMovie1);
                        seats1[seatNum1-1][seatNum2-1].setStatus('b');
                        System.out.print("Success");1

                    }
                    catch (Exception e){
                        System.out.println(e);
                    }
                }
//                else{
//                    showMovie2.getAvailableSeats(screen2);
//                    Booking book = new Booking()
            } else{
                f=false;
            }
        }
    }
}