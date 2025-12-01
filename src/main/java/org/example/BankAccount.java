package org.example;

import java.util.Objects;

public class BankAccount
{

    private int balance = 0;

    public BankAccount()
    {
        balance = 500;
    }


    public int getBalance()
    {
        return balance;
    }

    public void deposit(int amount)
    {
        if (amount >= 100000)
        {
            throw new IRSAfterYou("Where did you get this money from?!");
        }
        this.balance += amount;

    }

    public void withdraw(int amount){
        if (amount > balance)
        {
            throw new WithdrawNegativeException("You are not allowed to withdraw more than you have");
        }
        this.balance -= amount;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        BankAccount account = (BankAccount) o;
        return balance == account.balance;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(balance);
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("BankAccount{");
        sb.append("balance=").append(balance);
        sb.append('}');
        return sb.toString();
    }
}
