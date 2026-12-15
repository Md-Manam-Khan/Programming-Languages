import java.util.regex.*;
public class aadb_PatternAndMatcherClass
{
    public static void main(String[] args)
    {
        Pattern numberPattern;
        Matcher m;
        numberPattern = Pattern.compile("\\d+");
        m = numberPattern.matcher("Rafi has 3 apples, 12 mangoes and 150 lychees");
        while (m.find())
        {
            System.out.println("Found " + m.group() + " at " + m.start() + " to " + m.end());
        }
        Pattern datePattern;
        datePattern = Pattern.compile("(\\d{4})-(\\d{2})-(\\d{2})");
        m = datePattern.matcher("Exam on 2026-12-20, bring your ID");
        if (m.find())
        {
            System.out.println("Whole match: " + m.group(0));
            System.out.println("Year: " + m.group(1));
            System.out.println("Month: " + m.group(2));
            System.out.println("Day: " + m.group(3));
            System.out.println("Group count: " + m.groupCount());
        }
        Pattern emailPattern;
        emailPattern = Pattern.compile("(?<user>\\w+)@(?<domain>[\\w.]+)");
        m = emailPattern.matcher("rafi@baust.edu.bd");
        if (m.matches())
        {
            System.out.println("User: " + m.group("user"));
            System.out.println("Domain: " + m.group("domain"));
        }
        Pattern javaPattern;
        javaPattern = Pattern.compile("java", Pattern.CASE_INSENSITIVE);
        m = javaPattern.matcher("Java JAVA java jAvA");
        int count;
        count = 0;
        while (m.find())
        {
            count++;
        }
        System.out.println("Case-insensitive matches: " + count);
        Pattern wordPattern;
        wordPattern = Pattern.compile("Java");
        m = wordPattern.matcher("Java is fun");
        System.out.println("matches(): " + m.matches());
        m = wordPattern.matcher("Java is fun");
        System.out.println("lookingAt(): " + m.lookingAt());
        m = wordPattern.matcher("I love Java");
        System.out.println("lookingAt() on a later match: " + m.lookingAt());
        m = wordPattern.matcher("I love Java");
        System.out.println("find(): " + m.find());
        Pattern swapPattern;
        swapPattern = Pattern.compile("(\\w+) (\\w+)");
        m = swapPattern.matcher("Rafi Ahmed");
        System.out.println("Swapped: " + m.replaceAll("$2 $1"));
        System.out.println("Static check: " + Pattern.matches("[a-z]+", "hello"));
        try
        {
            Pattern.compile("[abc");
        }
        catch (PatternSyntaxException e)
        {
            System.out.println("Bad pattern: " + e.getDescription());
        }
    }
}
