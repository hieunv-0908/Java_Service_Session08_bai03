package re.bai03_session08.aspect;

import re.bai03_session08.RequireManagerApproval;
import re.bai03_session08.RequireOtp;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
@RequiredArgsConstructor
public class SecurityAspect {

    private final HttpServletRequest request;

    @Before("@annotation(requireOtp)")
    public void validateOtp(
            JoinPoint joinPoint,
            RequireOtp requireOtp
    ) {

        String otp = request.getHeader("X-OTP");

        if (otp == null || !otp.equals("123456")) {
            throw new RuntimeException("OTP không hợp lệ");
        }

        System.out.println(
                "OTP verified for method: "
                        + joinPoint.getSignature().getName()
        );
    }

    @Before("@annotation(requireManagerApproval)")
    public void validateManager(
            JoinPoint joinPoint,
            RequireManagerApproval requireManagerApproval
    ) {

        String role = request.getHeader("X-Role");

        if (role == null || !role.equals("MANAGER")) {
            throw new RuntimeException("Bạn không có quyền hoàn tiền");
        }

        System.out.println(
                "Manager verified for method: "
                        + joinPoint.getSignature().getName()
        );
    }
}