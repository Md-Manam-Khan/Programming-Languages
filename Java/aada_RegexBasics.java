public class aada_RegexBasics
{
    public static void main(String[] args)
    {
        String text;
        text = "12345";
        System.out.println("All digits: " + text.matches("\\d+"));
        System.out.println("All letters: " + text.matches("[a-zA-Z]+"));
        String phone;
        phone = "01712345678";
        System.out.println("Valid mobile (01712345678): " + phone.matches("01[3-9]\\d{8}"));
        phone = "02712345678";
        System.out.println("Valid mobile (02712345678): " + phone.matches("01[3-9]\\d{8}"));
        phone = "0171234";
        System.out.println("Valid mobile (0171234): " + phone.matches("01[3-9]\\d{8}"));
        String email;
        email = "rafi@example.com";
        System.out.println("Looks like an email: " + email.matches("[\\w.]+@[\\w.]+\\.[a-z]{2,}"));
        email = "rafi@@example";
        System.out.println("Looks like an email: " + email.matches("[\\w.]+@[\\w.]+\\.[a-z]{2,}"));
        System.out.println("colour matches colou?r: " + "colour".matches("colou?r"));
        System.out.println("color matches colou?r: " + "color".matches("colou?r"));
        System.out.println("banana matches ba(na)+: " + "banana".matches("ba(na)+"));
        System.out.println("bandit matches b.n.i.: " + "bandit".matches("b.n.i."));
        String messy;
        messy = "Java     is    fun";
        System.out.println("Cleaned: " + messy.replaceAll("\\s+", " "));
        String info;
        info = "Roll: 101, Marks: 95";
        System.out.println("Digits only: " + info.replaceAll("\\D", ""));
        System.out.println("Hidden digits: " + info.replaceAll("[0-9]", "#"));
        System.out.println("Replace first number: " + info.replaceFirst("\\d+", "000"));
        String csv;
        csv = "Rafi, Tanvir ,Nabila,  Manam";
        String[] parts;
        parts = csv.split("\\s*,\\s*");
        int i;
        for (i = 0; i < parts.length; i++)
        {
            System.out.println("Part " + i + ": " + parts[i]);
        }
        String sentence;
        sentence = "one1two22three333four";
        String[] words;
        words = sentence.split("\\d+");
        System.out.println("Words after splitting on digits: " + words.length);
    }
}
