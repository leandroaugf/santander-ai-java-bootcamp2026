import java.text.DateFormat;
import java.util.Date;
import java.text.SimpleDateFormat;

public class MainDate {
    public static void main() {
        var date = new Date();
        var milliseconds = System.currentTimeMillis();
        var newDate = new Date(milliseconds);

        DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy - hh:mm:ss");

        System.out.println(date.equals(newDate));
        System.out.println(date);
        System.out.println(formatter.format(date));
    }
}
