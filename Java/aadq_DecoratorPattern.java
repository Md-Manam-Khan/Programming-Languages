import java.io.*;
public class aadq_DecoratorPattern
{
    public static void main(String[] args)
    {
        Coffee c1;
        c1 = new SimpleCoffee();
        System.out.println(c1.description() + " = " + c1.cost());
        Coffee c2;
        c2 = new MilkDecorator(new SimpleCoffee());
        System.out.println(c2.description() + " = " + c2.cost());
        Coffee c3;
        c3 = new SugarDecorator(new MilkDecorator(new SimpleCoffee()));
        System.out.println(c3.description() + " = " + c3.cost());
        Coffee c4;
        c4 = new SugarDecorator(new SugarDecorator(new MilkDecorator(new SimpleCoffee())));
        System.out.println(c4.description() + " = " + c4.cost());
        try
        {
            BufferedReader br;
            br = new BufferedReader(new StringReader("Line one\nLine two"));
            System.out.println("Decorated reader: " + br.readLine());
            br.close();
        }
        catch (IOException e)
        {
            System.out.println("An IO exception occurred");
        }
    }
}
interface Coffee
{
    String description();
    double cost();
}
class SimpleCoffee implements Coffee
{
    public String description()
    {
        return "Coffee";
    }
    public double cost()
    {
        return 80;
    }
}
abstract class CoffeeDecorator implements Coffee
{
    Coffee inner;
    CoffeeDecorator(Coffee inner)
    {
        this.inner = inner;
    }
}
class MilkDecorator extends CoffeeDecorator
{
    MilkDecorator(Coffee inner)
    {
        super(inner);
    }
    public String description()
    {
        return inner.description() + " + Milk";
    }
    public double cost()
    {
        return (inner.cost() + 20);
    }
}
class SugarDecorator extends CoffeeDecorator
{
    SugarDecorator(Coffee inner)
    {
        super(inner);
    }
    public String description()
    {
        return inner.description() + " + Sugar";
    }
    public double cost()
    {
        return (inner.cost() + 5);
    }
}
