package kr.hhplus.be.server.payment.application.port.in;

import kr.hhplus.be.server.payment.application.port.in.command.PaymentCommand;
import kr.hhplus.be.server.payment.domain.dto.response.PaymentResponse;

public interface PaymentUseCase {
    PaymentResponse.Create execute(PaymentCommand command);
}
