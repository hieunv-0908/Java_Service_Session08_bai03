package re.bai03_session08.service;

import re.bai03_session08.model.dto.PaymentRequestDTO;
import re.bai03_session08.model.dto.RefundRequestDTO;
import re.bai03_session08.RequireManagerApproval;
import re.bai03_session08.RequireOtp;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    public String processDomesticPayment(PaymentRequestDTO request) {
        return "Domestic payment success";
    }

    @RequireOtp
    public String processInternationalPayment(PaymentRequestDTO request) {
        return "International payment success";
    }

    @RequireManagerApproval
    public String processRefund(RefundRequestDTO request) {
        return "Refund success";
    }
}
