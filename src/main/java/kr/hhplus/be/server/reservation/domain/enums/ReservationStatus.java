package kr.hhplus.be.server.reservation.domain.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ReservationStatus {
    PENDING("pending", "예약 대기"),
    CONFIRMED("confirmed", "예약 확인"),
    EXPIRED("expired", "예약 만료");

    private final String code;
    private final String description;

}
