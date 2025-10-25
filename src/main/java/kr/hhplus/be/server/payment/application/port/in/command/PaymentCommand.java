package kr.hhplus.be.server.payment.application.port.in.command;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class PaymentCommand {
    private final Long userId;
    private final Long reservationId;
    private final Long accountId;
}
