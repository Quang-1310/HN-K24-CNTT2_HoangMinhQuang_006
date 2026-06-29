package ra.edu.hnk24cntt2_hoangminhquang_006.refactoring.entity;

import lombok.Data;

@Data
public class Account {
    private String phone;
    private double balance;

    public Account(String phone, double balance) {
        this.phone = phone;
        this.balance = balance;
    }
    public String getPhone() { return phone; }
    public double getBalance() { return balance; }
    public void debit(double amount) { this.balance -= amount; }
}


