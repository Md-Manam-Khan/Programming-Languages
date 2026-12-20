public class aadn_FactoryPattern
{
    public static void main(String[] args)
    {
        Notification n1;
        Notification n2;
        Notification n3;
        n1 = NotificationFactory.create("email");
        n2 = NotificationFactory.create("sms");
        n3 = NotificationFactory.create("push");
        n1.send("Your result is published");
        n2.send("Your result is published");
        n3.send("Your result is published");
        try
        {
            Notification n4;
            n4 = NotificationFactory.create("pigeon");
            n4.send("This will never run");
        }
        catch (IllegalArgumentException e)
        {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}
interface Notification
{
    void send(String message);
}
class EmailNotification implements Notification
{
    public void send(String message)
    {
        System.out.println("Sending EMAIL: " + message);
    }
}
class SmsNotification implements Notification
{
    public void send(String message)
    {
        System.out.println("Sending SMS: " + message);
    }
}
class PushNotification implements Notification
{
    public void send(String message)
    {
        System.out.println("Sending PUSH: " + message);
    }
}
class NotificationFactory
{
    static Notification create(String type)
    {
        if (type.equals("email"))
        {
            return new EmailNotification();
        }
        else if (type.equals("sms"))
        {
            return new SmsNotification();
        }
        else if (type.equals("push"))
        {
            return new PushNotification();
        }
        else
        {
            throw new IllegalArgumentException("Unknown notification type: " + type);
        }
    }
}
