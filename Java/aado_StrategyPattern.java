public class aado_StrategyPattern
{
    public static void main(String[] args)
    {
        Cart cart;
        cart = new Cart(2000);
        cart.setStrategy(new NoDiscount());
        System.out.println("No discount: " + cart.checkout());
        cart.setStrategy(new PercentageDiscount(10));
        System.out.println("10 percent off: " + cart.checkout());
        cart.setStrategy(new FlatDiscount(300));
        System.out.println("300 flat off: " + cart.checkout());
        cart.setStrategy(price -> (price / 2));
        System.out.println("Half price (lambda strategy): " + cart.checkout());
    }
}
interface DiscountStrategy
{
    double apply(double price);
}
class NoDiscount implements DiscountStrategy
{
    public double apply(double price)
    {
        return price;
    }
}
class PercentageDiscount implements DiscountStrategy
{
    double percent;
    PercentageDiscount(double percent)
    {
        this.percent = percent;
    }
    public double apply(double price)
    {
        return (price - (price * percent / 100));
    }
}
class FlatDiscount implements DiscountStrategy
{
    double amount;
    FlatDiscount(double amount)
    {
        this.amount = amount;
    }
    public double apply(double price)
    {
        return (price - amount);
    }
}
class Cart
{
    double total;
    DiscountStrategy strategy;
    Cart(double total)
    {
        this.total = total;
    }
    void setStrategy(DiscountStrategy strategy)
    {
        this.strategy = strategy;
    }
    double checkout()
    {
        return strategy.apply(total);
    }
}
