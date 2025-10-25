package kr.hhplus.be.server.reservation.application.port.in.command;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ReserveSeatCommand {
    private final Long userId;
    private final Long seatId;
}
