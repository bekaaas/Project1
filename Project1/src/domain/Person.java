package domain;

import exception.ValidationException;

public abstract class Person {
    private final int id;
    private String fullName;
    private String phone;
    private double balance;

    protected Person(int id, String fullName, String phone) {
        this.id = id;
        this.fullName = fullName;
        this.phone = phone;
        this.balance = 0.0;
    }

    public int getId() { return id; }
    public String getFullName() { return fullName; }
    public String getPhone() { return phone; }
    public double getBalance() { return balance; }

    public void setFullName(String fullName) { this.fullName = fullName; }
    public void setPhone(String phone) { this.phone = phone; }

    public void deposit(double amount) {
        if (amount <= 0) throw new ValidationException("Deposit amount must be > 0");
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0) throw new ValidationException("Withdraw amount must be > 0");
        if (balance < amount) throw new ValidationException("Not enough balance. Need: " + amount + ", have: " + balance);
        balance -= amount;
    }

    @Override
    public String toString() {
        return "id=" + id + ", name='" + fullName + "', phone='" + phone + "', balance=" + balance;
    }
}
