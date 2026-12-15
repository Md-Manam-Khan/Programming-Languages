import java.lang.reflect.*;
public class aacx_ReflectionBasics
{
    public static void main(String[] args)
    {
        try
        {
            Class<?> c;
            c = Class.forName("Student");
            System.out.println("Class name: " + c.getName());
            Field[] fields;
            fields = c.getDeclaredFields();
            int i;
            for (i = 0; i < fields.length; i++)
            {
                System.out.println("Field: " + Modifier.toString(fields[i].getModifiers()) + " " + fields[i].getType().getSimpleName() + " " + fields[i].getName());
            }
            System.out.println("Method count: " + c.getDeclaredMethods().length);
            System.out.println("Constructor count: " + c.getDeclaredConstructors().length);
            Constructor<?> ctor;
            ctor = c.getDeclaredConstructor(String.class, int.class);
            Object obj;
            obj = ctor.newInstance("Rafi", 21);
            System.out.println("Same class: " + (obj.getClass() == c));
            Method greet;
            greet = c.getDeclaredMethod("greet");
            greet.invoke(obj);
            Method add;
            add = c.getDeclaredMethod("addMarks", int.class, int.class);
            Object result;
            result = add.invoke(obj, 40, 50);
            System.out.println("addMarks returned: " + result);
            Field ageField;
            ageField = c.getDeclaredField("age");
            ageField.setAccessible(true);
            System.out.println("Private age before: " + ageField.get(obj));
            ageField.set(obj, 22);
            System.out.println("Private age after: " + ageField.get(obj));
            Method secret;
            secret = c.getDeclaredMethod("secretCode");
            secret.setAccessible(true);
            System.out.println("Secret code: " + secret.invoke(obj));
            c.getDeclaredMethod("missing");
        }
        catch (NoSuchMethodException e)
        {
            System.out.println("No such method: " + e.getMessage());
        }
        catch (ReflectiveOperationException e)
        {
            System.out.println("A reflection exception occurred");
        }
    }
}
class Student
{
    private String name;
    private int age;
    Student(String name, int age)
    {
        this.name = name;
        this.age = age;
    }
    void greet()
    {
        System.out.println("Hi, I am " + name);
    }
    int addMarks(int a, int b)
    {
        return (a + b);
    }
    private String secretCode()
    {
        return "BAUST-" + age;
    }
}
