package kr.hhplus.be.server.concert.domain.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum SeatStatus {
    AVAILABLE("available", "예약가능"),
    RESERVED("reserved", "예약중"),
    COMPLETED("completed", "예약 불가능");

    private final String code;
    private final String description;
}
