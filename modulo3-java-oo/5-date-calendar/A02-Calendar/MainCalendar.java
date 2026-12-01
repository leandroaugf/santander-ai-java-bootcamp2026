import java.util.Calendar;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class MainCalendar {
    public static void main(String[] args) throws ParseException {
        var calendar = Calendar.getInstance();
        DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        System.out.println(calendar.get(Calendar.DAY_OF_MONTH));
        System.out.println(calendar.get(Calendar.HOUR));

        var stringDate = formatter.format(calendar.getTime());
        System.out.println(stringDate);

        stringDate = stringDate.replace("20:", "00:");
        var newDate = formatter.parse(stringDate);
        var newCalendar = Calendar.getInstance();

        newCalendar.setTime(newDate);
        System.out.println(newCalendar);

    }
}
