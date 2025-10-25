package kr.hhplus.be.server.reservation.application.port.in;

import kr.hhplus.be.server.reservation.application.port.in.command.ReserveSeatCommand;
import kr.hhplus.be.server.reservation.domain.dto.response.ReservationResponse;

public interface ReserveSeatUseCase {
    ReservationResponse.Create execute(ReserveSeatCommand command);
}
