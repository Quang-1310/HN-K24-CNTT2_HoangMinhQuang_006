package ra.edu.hnk24cntt2_hoangminhquang_006.refactoring.service.impl;

import ra.edu.hnk24cntt2_hoangminhquang_006.refactoring.service.TransferStrategy;

public class InternationalTransferStrategy implements TransferStrategy {
    @Override
    public boolean supports(String transferType) {
        return "INTERNATIONAL".equals(transferType);
    }

    @Override
    public double calculateFee(double amount) {
        return amount * 0.03 + 50000;
    }

    @Override
    public void executeRouting() {
        System.out.println("Connecting to SWIFT API...");
    }
}
