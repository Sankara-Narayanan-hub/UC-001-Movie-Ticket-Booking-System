import java.time.LocalTime;
import java.util.ArrayList;

public class Movie {
    private int movieId;
    String title;
    String genre;
    String language;
    int rating;
    double duration;

    Movie(int movieId,String title,String genre,String language,int rating,double duration){
        this.movieId=movieId;
        this.duration=duration;
        this.title=title;
        this.genre=genre;
        this.rating=rating;
        this.language=language;
    }

    LocalTime getShowtimes(Showtime showtime){
        return showtime.startTime;
    }
}
