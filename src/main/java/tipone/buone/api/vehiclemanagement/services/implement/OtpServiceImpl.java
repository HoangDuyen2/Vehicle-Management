package tipone.buone.api.vehiclemanagement.services.implement;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tipone.buone.api.vehiclemanagement.common.utils.CacheUtil;
import tipone.buone.api.vehiclemanagement.common.utils.Util;
import tipone.buone.api.vehiclemanagement.enums.ErrorCode;
import tipone.buone.api.vehiclemanagement.exceptions.AppException;
import tipone.buone.api.vehiclemanagement.services.OtpService;

@Service
@RequiredArgsConstructor
public class OtpServiceImpl implements OtpService {
    private static final String CACHE_OTP = "cacheOtp";
    private static final String CACHE_REQUEST_OTP = "cachedResendOtpRequestsPerDay";
    private static final int MAX_PER_DAY = 6;
    private final CacheUtil cacheUtil;

    @Override
    public String generateOtp(String email) {
        String otp;
        try {
            otp = Util.randomNumber(6);
            cacheUtil.putDataInCache(CACHE_OTP, email, otp);
        }
        catch (Exception e){
            throw new AppException(ErrorCode.OTP_SEND_FAILED);
        }
        return otp;
    }

    @Override
    public boolean checkDailyOTPRequestCount(String email) {
        Integer requestCount = cacheUtil.getDataFromCache(CACHE_REQUEST_OTP, email, Integer.class);
        if (requestCount == null)
            return true;
        return requestCount <= MAX_PER_DAY;
    }

    @Override
    public void increaseRequestCount(String email) {
        Integer data = cacheUtil.getDataFromCache(CACHE_REQUEST_OTP, email, Integer.class);
        int requestCount = (data == null) ? 0 : data;
        cacheUtil.putDataInCache(CACHE_REQUEST_OTP, email, requestCount+1);
    }

    @Override
    public void deleteOtpInCache(String email, String cacheName) {
        cacheUtil.deleteDataInCache(cacheName, email);
    }

    @Override
    public String getOtp(String email) {
        return cacheUtil.getDataFromCache(CACHE_OTP, email, String.class);
    }

    @Override
    public boolean verifyOtp(String inputOtp, String cachedOtp) {
        return cachedOtp.equals(inputOtp);
    }
}