package ra.edu.hnk24cntt2_hoangminhquang_006.refactoring.service.impl;

import ra.edu.hnk24cntt2_hoangminhquang_006.refactoring.service.TransferStrategy;

public class InternalTransferStrategy implements TransferStrategy {
    @Override
    public boolean supports(String transferType) {
        return "INTERNAL".equals(transferType);
    }

    @Override
    public double calculateFee(double amount) {
        return 0;
    }

    @Override
    public void executeRouting() {
        System.out.println("Processing internal system transfer...");
    }
}
