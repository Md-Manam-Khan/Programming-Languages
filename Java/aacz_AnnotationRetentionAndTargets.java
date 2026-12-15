import java.lang.annotation.*;
import java.lang.reflect.*;
public class aacz_AnnotationRetentionAndTargets
{
    public static void main(String[] args)
    {
        try
        {
            Method run;
            run = Sample.class.getDeclaredMethod("run");
            System.out.println("SOURCE visible at runtime: " + run.isAnnotationPresent(SourceNote.class));
            System.out.println("CLASS visible at runtime: " + run.isAnnotationPresent(ClassNote.class));
            System.out.println("RUNTIME visible at runtime: " + run.isAnnotationPresent(RuntimeNote.class));
            Field id;
            id = Sample.class.getDeclaredField("id");
            System.out.println("id label: " + id.getAnnotation(Label.class).value());
            System.out.println("run label: " + run.getAnnotation(Label.class).value());
        }
        catch (ReflectiveOperationException e)
        {
            System.out.println("A reflection exception occurred");
        }
        System.out.println("Parent has Tag: " + Parent.class.isAnnotationPresent(Tag.class));
        System.out.println("Child has Tag: " + Child.class.isAnnotationPresent(Tag.class));
        System.out.println("Child Tag value: " + Child.class.getAnnotation(Tag.class).value());
        System.out.println("Parent has Plain: " + Parent.class.isAnnotationPresent(Plain.class));
        System.out.println("Child has Plain: " + Child.class.isAnnotationPresent(Plain.class));
    }
}
@Retention(RetentionPolicy.SOURCE)
@interface SourceNote
{
}
@Retention(RetentionPolicy.CLASS)
@interface ClassNote
{
}
@Retention(RetentionPolicy.RUNTIME)
@interface RuntimeNote
{
}
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD, ElementType.METHOD})
@interface Label
{
    String value();
}
@Retention(RetentionPolicy.RUNTIME)
@Inherited
@interface Tag
{
    String value();
}
@Retention(RetentionPolicy.RUNTIME)
@interface Plain
{
}
class Sample
{
    @Label("student id")
    int id;
    @SourceNote
    @ClassNote
    @RuntimeNote
    @Label("run method")
    void run()
    {
        System.out.println("Running");
    }
}
@Tag("base")
@Plain
class Parent
{
}
class Child extends Parent
{
}
