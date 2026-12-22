import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
public class aads_AssertionsAndTestStructure
{
    static int totalTests;
    BankAccount account;
    @BeforeAll
    static void startSuite()
    {
        totalTests = 0;
        System.out.println("Suite started");
    }
    @AfterAll
    static void endSuite()
    {
        System.out.println("Suite finished, tests run: " + totalTests);
    }
    @BeforeEach
    void setUp()
    {
        account = new BankAccount("Rafi", 1000);
        totalTests++;
    }
    @AfterEach
    void tearDown()
    {
        account = null;
    }
    @Test
    @DisplayName("Deposit increases the balance")
    void depositIncreasesBalance()
    {
        account.deposit(500);
        assertEquals(1500, account.getBalance());
    }
    @Test
    @DisplayName("Withdraw decreases the balance")
    void withdrawDecreasesBalance()
    {
        account.withdraw(400);
        assertEquals(600, account.getBalance());
    }
    @Test
    @DisplayName("Withdrawing too much throws an exception")
    void overdrawThrows()
    {
        IllegalStateException e;
        e = assertThrows(IllegalStateException.class, () -> account.withdraw(5000));
        assertEquals("Insufficient balance", e.getMessage());
        assertEquals(1000, account.getBalance());
    }
    @Test
    @DisplayName("Negative deposit is rejected")
    void negativeDepositRejected()
    {
        assertThrows(IllegalArgumentException.class, () -> account.deposit(-50));
    }
    @Test
    @DisplayName("Interest is calculated with a delta")
    void interestUsesDelta()
    {
        assertEquals(50.0, account.interest(5), 0.001);
    }
    @Test
    @DisplayName("New account has the right starting state")
    void startingStateIsCorrect()
    {
        assertAll("account",
            () -> assertEquals("Rafi", account.getOwner()),
            () -> assertEquals(1000, account.getBalance()),
            () -> assertNotNull(account.getOwner()),
            () -> assertTrue(account.getBalance() > 0)
        );
    }
    @Test
    @DisplayName("History records every transaction")
    void historyRecordsTransactions()
    {
        account.deposit(100);
        account.withdraw(50);
        assertArrayEquals(new String[] {"deposit 100", "withdraw 50"}, account.getHistory());
    }
    @Test
    @Disabled("Transfers are not implemented yet")
    void transferBetweenAccounts()
    {
        fail("Not implemented");
    }
}
class BankAccount
{
    private String owner;
    private int balance;
    private String history;
    BankAccount(String owner, int balance)
    {
        this.owner = owner;
        this.balance = balance;
        this.history = "";
    }
    void deposit(int amount)
    {
        if (amount <= 0)
        {
            throw new IllegalArgumentException("Amount must be positive");
        }
        balance = (balance + amount);
        record("deposit " + amount);
    }
    void withdraw(int amount)
    {
        if (amount > balance)
        {
            throw new IllegalStateException("Insufficient balance");
        }
        balance = (balance - amount);
        record("withdraw " + amount);
    }
    double interest(double ratePercent)
    {
        return (balance * ratePercent / 100);
    }
    String getOwner()
    {
        return owner;
    }
    int getBalance()
    {
        return balance;
    }
    String[] getHistory()
    {
        if (history.isEmpty())
        {
            return new String[0];
        }
        return history.split(";");
    }
    private void record(String entry)
    {
        if (history.isEmpty())
        {
            history = entry;
        }
        else
        {
            history = history + ";" + entry;
        }
    }
}
