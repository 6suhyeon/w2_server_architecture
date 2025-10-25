package kr.hhplus.be.server.reservation.domain.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class CreateReservationRequest {

    @NotNull(message = "좌석 ID는 필수입니다")
    @Positive(message = "좌석 ID는 양수여야 합니다.")
    private Long seatId;
}
