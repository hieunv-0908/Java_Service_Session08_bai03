package re.bai03_session08.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class RefundRequestDTO {

    @Pattern(
            regexp = "^[A-Za-z0-9]+$",
            message = "Transaction code không hợp lệ"
    )
    private String transactionCode;

    @NotNull
    private Double amount;
}
