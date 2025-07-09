package tipone.buone.api.vehiclemanagement.services;

public interface OtpService {
    String generateOtp(String email);
    boolean isOtpLimitExceeded(String email);
    void increaseRequestCount(String email);
    boolean deleteOtp(String email, String cacheName);
    String getOtp(String email);
    boolean verifyOtp(String email, String inputOtp);
}