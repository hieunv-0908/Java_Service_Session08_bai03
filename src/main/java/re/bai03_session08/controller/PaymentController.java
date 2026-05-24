package re.bai03_session08.controller;

import re.bai03_session08.model.dto.PaymentRequestDTO;
import re.bai03_session08.model.dto.RefundRequestDTO;
import re.bai03_session08.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/domestic")
    public String domestic(
            @Valid @RequestBody PaymentRequestDTO request
    ) {
        return paymentService.processDomesticPayment(request);
    }

    @PostMapping("/international")
    public String international(
            @Valid @RequestBody PaymentRequestDTO request
    ) {
        return paymentService.processInternationalPayment(request);
    }

    @PostMapping("/refund")
    public String refund(
            @Valid @RequestBody RefundRequestDTO request
    ) {
        return paymentService.processRefund(request);
    }
}
