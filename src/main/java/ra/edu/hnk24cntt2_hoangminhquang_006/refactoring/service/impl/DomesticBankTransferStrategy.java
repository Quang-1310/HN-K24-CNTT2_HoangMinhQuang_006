package ra.edu.hnk24cntt2_hoangminhquang_006.refactoring.service.impl;

import ra.edu.hnk24cntt2_hoangminhquang_006.refactoring.service.TransferStrategy;

public class DomesticBankTransferStrategy implements TransferStrategy {
    @Override
    public boolean supports(String transferType) {
        return "DOMESTIC_BANK".equals(transferType);
    }

    @Override
    public double calculateFee(double amount) {
        return amount * 0.01;
    }

    @Override
    public void executeRouting() {
        System.out.println("Connecting to Napas API...");
    }
}
