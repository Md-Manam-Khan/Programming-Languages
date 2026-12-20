import java.time.*;
import java.time.format.*;
import java.util.*;
public class aade_DateTimeFormatterUsage
{
    public static void main(String[] args)
    {
        LocalDateTime dt;
        dt = LocalDateTime.of(2026, 12, 11, 15, 45);
        DateTimeFormatter f1;
        DateTimeFormatter f2;
        DateTimeFormatter f3;
        DateTimeFormatter f4;
        f1 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        f2 = DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.ENGLISH);
        f3 = DateTimeFormatter.ofPattern("EEEE, dd MMMM yyyy", Locale.ENGLISH);
        f4 = DateTimeFormatter.ofPattern("hh:mm a", Locale.ENGLISH);
        System.out.println("f1: " + dt.format(f1));
        System.out.println("f2: " + dt.format(f2));
        System.out.println("f3: " + dt.format(f3));
        System.out.println("f4: " + dt.format(f4));
        System.out.println("24-hour: " + dt.format(DateTimeFormatter.ofPattern("HH:mm")));
        System.out.println("ISO date: " + dt.format(DateTimeFormatter.ISO_LOCAL_DATE));
        System.out.println("ISO date-time: " + dt.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
        System.out.println("Default toString: " + dt);
        LocalDate parsed;
        parsed = LocalDate.parse("25/12/2026", f1);
        System.out.println("Parsed date: " + parsed);
        System.out.println("Parsed day of week: " + parsed.getDayOfWeek());
        LocalTime parsedTime;
        parsedTime = LocalTime.parse("09:05 PM", f4);
        System.out.println("Parsed time (24-hour): " + parsedTime);
        LocalDateTime both;
        both = LocalDateTime.parse("2026-12-20 10:00", DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        System.out.println("Parsed date-time: " + both);
        try
        {
            LocalDate bad;
            bad = LocalDate.parse("99/99/2026", f1);
            System.out.println(bad);
        }
        catch (DateTimeParseException e)
        {
            System.out.println("Could not parse the text: " + e.getParsedString());
        }
    }
}
