package entities;

import exception.DomainException;

public class Account {
    private Integer number;
    private String holder;
    private Double balance;
    private Double withdrawLimite;

    public Account(Integer number, String holder, Double balance, Double withdrawLimite) {
        this.number = number;
        this.holder = holder;
        this.balance = balance;
        this.withdrawLimite = withdrawLimite;
    }

    public Integer getNumber() {
        return number;
    }

    public void setNumber(Integer number) {
        this.number = number;
    }

    public String getHolder() {
        return holder;
    }

    public void setHolder(String holder) {
        this.holder = holder;
    }

    public Double getBalance() {
        return balance;
    }

    public Double getWithdrawLimite() {
        return withdrawLimite;
    }

    public void setWithdrawLimite(Double withdrawLimite) {
        this.withdrawLimite = withdrawLimite;
    }

    public void deposit(Double amount){
        balance += amount;
    }

    public void withdraw(Double amount) {
        validatewithdraw(amount);
        balance -= amount;
    }

    public void validatewithdraw(Double amount) throws DomainException{
        if (amount > withdrawLimite) {
            throw new DomainException("Withdraw error: The amount exceeds withdraw limits.");
        }
        if (amount > balance) {
            throw new DomainException("Withdraw error: Not enough balance.");
        }
    }
}
