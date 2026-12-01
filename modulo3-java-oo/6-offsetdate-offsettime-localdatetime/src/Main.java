import java.time.*;

public class Main {
    public static void main(String[] args) {
        LocalDateTime localDateTime = LocalDateTime.now();

        OffsetDateTime offsetDateTime = OffsetDateTime.now();

        Instant instant1 = localDateTime.atZone(ZoneId.systemDefault()).toInstant();
        Instant instant2 = offsetDateTime.toInstant();

        Duration durationOffset = Duration.between(instant1, instant2);
        System.out.println("Diferença em milissegundos: " + durationOffset.toMillis());

        System.out.println("LocalDateTime: " + localDateTime);
        System.out.println("OffsetDateTime: " + offsetDateTime);

        Duration durationLocal = Duration.between(localDateTime, offsetDateTime);

        System.out.println("Diferença em milissegundos: " + durationLocal.toMillis());


    }
}