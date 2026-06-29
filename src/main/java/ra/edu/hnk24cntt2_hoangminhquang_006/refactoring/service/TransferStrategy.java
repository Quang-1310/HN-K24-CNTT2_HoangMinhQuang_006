package ra.edu.hnk24cntt2_hoangminhquang_006.refactoring.service;

public interface TransferStrategy {
    boolean supports(String transferType);
    double calculateFee(double amount);
    void executeRouting();
}
