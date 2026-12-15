import java.time.*;
public class aadc_LocalDateAndLocalTime
{
    public static void main(String[] args)
    {
        LocalDate d1;
        d1 = LocalDate.of(2026, 12, 11);
        System.out.println("Date: " + d1);
        System.out.println("Year: " + d1.getYear());
        System.out.println("Month: " + d1.getMonth() + " (" + d1.getMonthValue() + ")");
        System.out.println("Day of month: " + d1.getDayOfMonth());
        System.out.println("Day of week: " + d1.getDayOfWeek());
        System.out.println("Day of year: " + d1.getDayOfYear());
        System.out.println("After 30 days: " + d1.plusDays(30));
        System.out.println("Two months earlier: " + d1.minusMonths(2));
        System.out.println("First of this month: " + d1.withDayOfMonth(1));
        System.out.println("2028 is a leap year: " + LocalDate.of(2028, 1, 1).isLeapYear());
        System.out.println("2027 is a leap year: " + LocalDate.of(2027, 1, 1).isLeapYear());
        LocalDate d2;
        d2 = LocalDate.parse("2027-03-15");
        System.out.println("d1 is before d2: " + d1.isBefore(d2));
        System.out.println("d1 is after d2: " + d1.isAfter(d2));
        System.out.println("d1 equals d2: " + d1.equals(d2));
        LocalDate today;
        today = LocalDate.now();
        System.out.println("Today is after 2020-01-01: " + today.isAfter(LocalDate.of(2020, 1, 1)));
        try
        {
            LocalDate bad;
            bad = LocalDate.of(2026, 2, 30);
            System.out.println(bad);
        }
        catch (DateTimeException e)
        {
            System.out.println("Invalid date: " + e.getMessage());
        }
        LocalTime t1;
        t1 = LocalTime.of(9, 30);
        System.out.println("Time: " + t1);
        System.out.println("Hour: " + t1.getHour() + ", Minute: " + t1.getMinute());
        System.out.println("Plus 45 minutes: " + t1.plusMinutes(45));
        System.out.println("Minus 10 hours: " + t1.minusHours(10));
        LocalTime t2;
        t2 = LocalTime.parse("14:15:30");
        System.out.println("t2: " + t2);
        System.out.println("t1 is before t2: " + t1.isBefore(t2));
        LocalDateTime dt;
        dt = LocalDateTime.of(d1, t1);
        System.out.println("Date and time: " + dt);
        System.out.println("Date part: " + dt.toLocalDate());
        System.out.println("Time part: " + dt.toLocalTime());
        System.out.println("Plus 5 hours: " + dt.plusHours(5));
    }
}
