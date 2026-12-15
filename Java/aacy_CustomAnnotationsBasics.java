import java.lang.annotation.*;
import java.lang.reflect.*;
import java.util.*;
public class aacy_CustomAnnotationsBasics
{
    public static void main(String[] args)
    {
        Class<?> c;
        c = Task.class;
        if (c.isAnnotationPresent(Info.class))
        {
            Info info;
            info = c.getAnnotation(Info.class);
            System.out.println("Class author: " + info.author());
            System.out.println("Class version: " + info.version());
        }
        try
        {
            Method start;
            Method stop;
            start = c.getDeclaredMethod("start");
            stop = c.getDeclaredMethod("stop");
            System.out.println("start has Info: " + start.isAnnotationPresent(Info.class));
            System.out.println("start author: " + start.getAnnotation(Info.class).author());
            System.out.println("start version: " + start.getAnnotation(Info.class).version());
            System.out.println("start is Important: " + start.isAnnotationPresent(Important.class));
            System.out.println("stop has Info: " + stop.isAnnotationPresent(Info.class));
            Object obj;
            obj = c.getDeclaredConstructor().newInstance();
            Method[] methods;
            methods = c.getDeclaredMethods();
            Arrays.sort(methods, (a, b) -> a.getName().compareTo(b.getName()));
            int i;
            for (i = 0; i < methods.length; i++)
            {
                if (methods[i].isAnnotationPresent(RunMe.class))
                {
                    System.out.println("Running: " + methods[i].getName());
                    methods[i].invoke(obj);
                }
            }
        }
        catch (ReflectiveOperationException e)
        {
            System.out.println("A reflection exception occurred");
        }
    }
}
@Retention(RetentionPolicy.RUNTIME)
@interface Info
{
    String author();
    int version() default 1;
}
@Retention(RetentionPolicy.RUNTIME)
@interface Important
{
}
@Retention(RetentionPolicy.RUNTIME)
@interface RunMe
{
}
@Info(author = "Manam")
class Task
{
    @Info(author = "Rafi", version = 2)
    @Important
    void start()
    {
        System.out.println("Task started");
    }
    void stop()
    {
        System.out.println("Task stopped");
    }
    @RunMe
    void checkOne()
    {
        System.out.println("Check one passed");
    }
    @RunMe
    void checkTwo()
    {
        System.out.println("Check two passed");
    }
}
