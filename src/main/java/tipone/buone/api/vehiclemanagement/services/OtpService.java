package tipone.buone.api.vehiclemanagement.services;

public interface OtpService {
    String generateOtp(String email);
    boolean checkDailyOTPRequestCount(String email);
    void increaseRequestCount(String email);
    void deleteOtpInCache(String email, String cacheName);
    String getOtp(String email);
    boolean verifyOtp(String email, String inputOtp);
}