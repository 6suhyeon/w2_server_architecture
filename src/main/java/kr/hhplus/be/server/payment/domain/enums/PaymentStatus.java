package kr.hhplus.be.server.payment.domain.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum PaymentStatus {
    COMPLETED("completed", "결제 완료"),
    CANCELLED("cancelled", "결제 취소");

    private final String code;
    private final String description;
}
