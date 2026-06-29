package ra.edu.hnk24cntt2_hoangminhquang_006.refactoring.entity;

import lombok.Data;

@Data
public class Transaction {
    private Account sender;
    private Account receiver;
    private double amount;
    private double fee;
    private String status;

    public Transaction(Account sender, Account receiver, double amount, double fee, String status) {
        this.sender = sender;
        this.receiver = receiver;
        this.amount = amount;
        this.fee = fee;
        this.status = status;
    }
}
