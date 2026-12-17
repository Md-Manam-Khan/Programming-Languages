import java.time.*;
import java.time.temporal.*;
public class aadd_DurationAndPeriod
{
    public static void main(String[] args)
    {
        Duration d1;
        d1 = Duration.ofMinutes(135);
        System.out.println("Duration: " + d1);
        System.out.println("Total hours: " + d1.toHours());
        System.out.println("Total minutes: " + d1.toMinutes());
        System.out.println("Hours part: " + d1.toHoursPart() + ", Minutes part: " + d1.toMinutesPart());
        System.out.println("Plus 45 minutes: " + d1.plusMinutes(45));
        Duration d2;
        d2 = Duration.ofSeconds(3725);
        System.out.println(d2.toHoursPart() + "h " + d2.toMinutesPart() + "m " + d2.toSecondsPart() + "s");
        Duration shift;
        shift = Duration.between(LocalTime.of(9, 0), LocalTime.of(17, 30));
        System.out.println("Shift length: " + shift);
        System.out.println("Shift in minutes: " + shift.toMinutes());
        Duration exam;
        exam = Duration.between(LocalDateTime.of(2026, 12, 20, 10, 0), LocalDateTime.of(2026, 12, 20, 13, 0));
        System.out.println("Exam length in hours: " + exam.toHours());
        try
        {
            Duration bad;
            bad = Duration.between(LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 25));
            System.out.println(bad);
        }
        catch (DateTimeException e)
        {
            System.out.println("Duration cannot measure dates: " + e.getMessage());
        }
        Period p1;
        p1 = Period.of(1, 2, 3);
        System.out.println("Period: " + p1);
        System.out.println("Years: " + p1.getYears() + ", Months: " + p1.getMonths() + ", Days: " + p1.getDays());
        LocalDate start;
        start = LocalDate.of(2026, 12, 11);
        System.out.println("Start plus period: " + start.plus(p1));
        Period age;
        age = Period.between(LocalDate.of(2000, 1, 15), start);
        System.out.println("Between 2000-01-15 and 2026-12-11: " + age);
        System.out.println(age.getYears() + " years, " + age.getMonths() + " months, " + age.getDays() + " days");
        System.out.println("Days between: " + ChronoUnit.DAYS.between(LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 25)));
        System.out.println("Months between: " + ChronoUnit.MONTHS.between(LocalDate.of(2026, 1, 31), LocalDate.of(2026, 12, 11)));
        System.out.println("Weeks between: " + ChronoUnit.WEEKS.between(LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 25)));
    }
}
