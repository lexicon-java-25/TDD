import org.example.BankAccount;
import org.example.IRSAfterYou;
import org.example.WithdrawNegativeException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BankAccountTest {

    private BankAccount bankAccount;

    @BeforeEach
    public void init() {
        bankAccount = new BankAccount();
    }


    @Test
    void newAccountHasFiveHunderedInBalance() {
        assertEquals(500, bankAccount.getBalance());
    }


    @Test
    void depositMoney() {
        bankAccount.deposit(100);
        assertEquals(600, bankAccount.getBalance());
    }


    @Test
    void withdrawMoney() {
        bankAccount.deposit(100);
        bankAccount.withdraw(50);
        assertEquals(550, bankAccount.getBalance());
    }


    @Test
    void depositAlotMoney() {

        Assertions.assertThrows(IRSAfterYou.class, () ->
                {
                    bankAccount.deposit(1000000);
                }
        );

    }


    @Test
    void withdrawNegative()
    {
        Assertions.assertThrows(WithdrawNegativeException.class, () ->
        {
            bankAccount.withdraw(200);
        });
    }


    @Test
    void testEqualObjects()
    {
        BankAccount bankAccount1 =  new BankAccount();
        assertEquals(bankAccount1, bankAccount);
    }
}
