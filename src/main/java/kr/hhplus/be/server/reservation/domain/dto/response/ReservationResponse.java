package kr.hhplus.be.server.reservation.domain.dto.response;

import kr.hhplus.be.server.reservation.domain.Reservation;
import lombok.AllArgsConstructor;
import lombok.Getter;

public class ReservationResponse {

    @Getter
    @AllArgsConstructor
    public static class Create {
        private Long reservationId;
        private Long seatId;
        private Integer seatNumber;
        private String status;

        public static Create from(Reservation reservation) {
            return new Create(
                    reservation.getId(),
                    reservation.getSeat().getId(),
                    reservation.getSeat().getSeatNumber(),
                    reservation.getStatus().getCode()
            );
        }
    }
}
