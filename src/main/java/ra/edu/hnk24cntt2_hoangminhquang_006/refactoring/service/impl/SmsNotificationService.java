package ra.edu.hnk24cntt2_hoangminhquang_006.refactoring.service.impl;

import ra.edu.hnk24cntt2_hoangminhquang_006.refactoring.entity.Account;
import ra.edu.hnk24cntt2_hoangminhquang_006.refactoring.service.NotificationService;

public class SmsNotificationService implements NotificationService {
    @Override
    public void sendNotification(Account account, String message) {
        System.out.println("Sending SMS to " + account.getPhone() + ": " + message);
    }
}
