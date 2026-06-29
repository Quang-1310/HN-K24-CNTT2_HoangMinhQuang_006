package ra.edu.hnk24cntt2_hoangminhquang_006.refactoring.service;

import ra.edu.hnk24cntt2_hoangminhquang_006.refactoring.entity.Account;

public interface NotificationService {
    void sendNotification(Account account, String message);
}
