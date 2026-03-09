package edu.wgu.d387_sample_code;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class TimeConversion {
    public static String getPresentationTimes() {


        LocalDateTime localDateTime = LocalDateTime.of(2026, 3, 9, 13, 30);
        ZonedDateTime easternTime = ZonedDateTime.of(localDateTime, ZoneId.of("America/New_York"));
        ZonedDateTime mountainTime = easternTime.withZoneSameInstant(ZoneId.of("America/Denver"));
        ZonedDateTime utcTime = easternTime.withZoneSameInstant(ZoneId.of("UTC"));
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("h:mm a");

        return "Join our live presentation at: " +
                easternTime.format(formatter) + " ET | " +
                mountainTime.format(formatter) + " MT | " +
                utcTime.format(formatter) + " UTC";
    }
}
