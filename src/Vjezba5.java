import java.time.LocalDateTime;

public class Vjezba5{

    public static void main(String[] args){

        LocalDateTime dt = LocalDateTime.now();
        System.out.println("Dan: " + dt.getDayOfMonth());
        System.out.println("Mjesec: " + dt.getMonth());
        System.out.println("Sat: " + dt.getHour());
        System.out.println("Minute: " + dt.getMinute());
        System.out.println("Dan: " + dt.getDayOfMonth());
    }
}
