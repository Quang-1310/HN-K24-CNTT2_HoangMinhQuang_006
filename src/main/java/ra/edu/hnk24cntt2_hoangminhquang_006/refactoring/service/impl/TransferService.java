package ra.edu.hnk24cntt2_hoangminhquang_006.refactoring.service.impl;

import ra.edu.hnk24cntt2_hoangminhquang_006.refactoring.entity.Account;
import ra.edu.hnk24cntt2_hoangminhquang_006.refactoring.entity.Transaction;
import ra.edu.hnk24cntt2_hoangminhquang_006.refactoring.service.NotificationService;
import ra.edu.hnk24cntt2_hoangminhquang_006.refactoring.service.TransferStrategy;

import java.util.List;

public class TransferService {
    private final List<TransferStrategy> strategies;
    private final NotificationService notificationService;

    // Khởi tạo thông qua Constructor (Dependency Injection)
    public TransferService(List<TransferStrategy> strategies, NotificationService notificationService) {
        this.strategies = strategies;
        this.notificationService = notificationService;
    }

    public Transaction processTransfer(Account sender, Account receiver, double amount, String transferType) {
        // 1. Tìm chiến lược xử lý phù hợp dựa trên transferType
        TransferStrategy strategy = strategies.stream()
                .filter(s -> s.supports(transferType))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Transfer type not supported: " + transferType));

        // 2. Tính toán phí
        double fee = strategy.calculateFee(amount);

        // 3. Kiểm tra số dư (Số tiền + Phí nếu có phát sinh trừ từ người gửi)
        if (sender.getBalance() < (amount + fee)) {
            throw new RuntimeException("Insufficient balance");
        }

        // 4. Định tuyến xử lý kết nối bên thứ 3
        strategy.executeRouting();

        // 5. Logic trừ tiền (đã rút gọn)
        sender.debit(amount + fee);

        // 6. Gửi thông báo thông qua Service tách biệt độc lập
        notificationService.sendNotification(sender, "Transaction completed successfully for amount: " + amount);

        return new Transaction(sender, receiver, amount, fee, "SUCCESS");
    }
}
