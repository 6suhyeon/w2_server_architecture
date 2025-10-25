package kr.hhplus.be.server.payment.domain.dto.response;

import kr.hhplus.be.server.payment.domain.Payment;
import lombok.AllArgsConstructor;
import lombok.Getter;

public class PaymentResponse {

    @Getter
    @AllArgsConstructor
    public static class Create {
        private Long reservationId;
        private Long accountId;
        private Integer amount;
        private Integer remainingBalance;
        private String status;

        public static Create of(Payment payment, Integer remainingBalance) {
            return new Create(
                    payment.getReservation().getId(),
                    payment.getAccount().getId(),
                    payment.getAmount(),
                    remainingBalance,
                    payment.getReservation().getStatus().getCode()
            );
        }
    }
}
