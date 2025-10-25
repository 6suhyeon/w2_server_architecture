package kr.hhplus.be.server.user.domain.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ChargeBalanceRequest {

    @NotNull(message = "계좌 ID는 필수입니다.")
    @Positive(message = "계좌 ID는 양수여야 합니다")
    private Long accountId;

    @NotNull(message = "충전 금액은 필수입니다.")
    @Min(value = 1000, message = "최소 충전 금액은 1,000원입니다")
    private Integer amount;
}
