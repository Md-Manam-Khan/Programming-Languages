import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
public class aadr_JUnitBasics
{
    MathUtil util;
    @BeforeEach
    void setUp()
    {
        util = new MathUtil();
    }
    @Test
    void additionWorks()
    {
        assertEquals(5, util.add(2, 3));
    }
    @Test
    void additionWithNegativeNumbers()
    {
        assertEquals(-1, util.add(2, -3));
    }
    @Test
    void evenNumberIsDetected()
    {
        assertTrue(util.isEven(10));
    }
    @Test
    void oddNumberIsNotEven()
    {
        assertFalse(util.isEven(7));
    }
    @Test
    void factorialOfFive()
    {
        assertEquals(120, util.factorial(5));
    }
    @Test
    void factorialOfZeroIsOne()
    {
        assertEquals(1, util.factorial(0));
    }
    @Test
    void divisionByZeroThrows()
    {
        assertThrows(ArithmeticException.class, () -> util.divide(10, 0));
    }
}
class MathUtil
{
    int add(int a, int b)
    {
        return (a + b);
    }
    boolean isEven(int n)
    {
        return ((n % 2) == 0);
    }
    int factorial(int n)
    {
        int result;
        int i;
        result = 1;
        for (i = 2; i <= n; i++)
        {
            result = (result * i);
        }
        return result;
    }
    int divide(int a, int b)
    {
        return (a / b);
    }
}
