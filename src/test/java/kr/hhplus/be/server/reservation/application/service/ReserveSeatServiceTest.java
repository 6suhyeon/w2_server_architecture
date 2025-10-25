package kr.hhplus.be.server.reservation.application.service;

import kr.hhplus.be.server.common.exception.BusinessException;
import kr.hhplus.be.server.common.exception.ErrorCode;
import kr.hhplus.be.server.concert.domain.Concert;
import kr.hhplus.be.server.concert.domain.ConcertSchedule;
import kr.hhplus.be.server.concert.domain.Seat;
import kr.hhplus.be.server.concert.domain.enums.SeatStatus;
import kr.hhplus.be.server.reservation.application.port.in.command.ReserveSeatCommand;
import kr.hhplus.be.server.reservation.application.port.out.ReservationPort;
import kr.hhplus.be.server.reservation.application.port.out.SeatPort;
import kr.hhplus.be.server.reservation.domain.Reservation;
import kr.hhplus.be.server.reservation.domain.dto.response.ReservationResponse;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
@DisplayName("좌석 예약 UseCase 테스트")
public class ReserveSeatServiceTest {

    private static final Logger log = LoggerFactory.getLogger(ReserveSeatServiceTest.class);
    @Mock
    private SeatPort seatPort;

    @Mock
    private ReservationPort reservationPort;

    @InjectMocks
    private ReservationService reservationService;


    @Test
    @DisplayName("좌석 예약 성공")
    void reserveSeat_Success() {
        // given
        Concert concert = Concert.create("BTS 콘서트", "설명");
        ConcertSchedule schedule = ConcertSchedule.create(
                LocalDateTime.of(2025, 6, 1, 18, 0),
                "잠실", 50, 40, 150000, concert);
        Seat availableSeat = new Seat(1L, 1, SeatStatus.AVAILABLE, schedule);

        ReserveSeatCommand command = new ReserveSeatCommand(1L, 1L);
        given(seatPort.findByIdWithLock(1L)).willReturn(Optional.of(availableSeat));

        given(reservationPort.save(any(Reservation.class))).will(invocation -> {
            Reservation arg = invocation.getArgument(0);

            Reservation result = new Reservation(
                    1L,
                    arg.getStatus(),
                    arg.getCreatedAt(),
                    arg.getExpiredAt(),
                    arg.getSeat(),
                    arg.getUserId()
            );
            return result;
        });

        // when
        ReservationResponse.Create response = reservationService.execute(command);

        // then
        assertThat(response).isNotNull();
    }

    @Test
    @DisplayName("좌석 예약 실패 - 좌석 없음")
    void reserveSeat_Fail_SeatNotFound() {
        // given
        ReserveSeatCommand command = new ReserveSeatCommand(1L, 999L);
        given(seatPort.findByIdWithLock(999L)).willReturn(Optional.empty());

        // when & then
        assertThatThrownBy(() -> reservationService.execute(command))
                .isInstanceOf(BusinessException.class)
                .extracting("errorCode")
                .isEqualTo(ErrorCode.SEAT_NOT_FOUND);

        verify(reservationPort, never()).save(any(Reservation.class));
    }

    @Test
    @DisplayName("좌석 예약 실패 - 이미 예약됨")
    void reserveSeat_Fail_AlreadyReserved() {
        // given
        Concert concert = Concert.create("BTS 콘서트", "설명");
        ConcertSchedule schedule = ConcertSchedule.create(
                LocalDateTime.of(2025, 6, 1, 18, 0),
                "잠실", 50, 40, 150000, concert);
        Seat reservedSeat = Seat.create(1, schedule);
        reservedSeat.reserve();

        ReserveSeatCommand command = new ReserveSeatCommand(1L, 1L);
        given(seatPort.findByIdWithLock(1L)).willReturn(Optional.of(reservedSeat));

        // when & then
        assertThatThrownBy(() -> reservationService.execute(command))
                .isInstanceOf(BusinessException.class)
                .extracting("errorCode")
                .isEqualTo(ErrorCode.SEAT_NOT_AVAILABLE);
    }

    @Test
    @DisplayName("좌석 예약 실패 - 완료된 좌석")
    void reserveSeat_Fail_CompletedSeat() {
        // given
        Concert concert = Concert.create("BTS 콘서트", "설명");
        ConcertSchedule schedule = ConcertSchedule.create(
                LocalDateTime.of(2025, 6, 1, 18, 0),
                "잠실", 50, 40, 150000, concert);
        Seat completedSeat = Seat.create(1, schedule);
        completedSeat.reserve();
        completedSeat.complete();

        ReserveSeatCommand command = new ReserveSeatCommand(1L, 1L);
        given(seatPort.findByIdWithLock(1L)).willReturn(Optional.of(completedSeat));

        // when & then
        assertThatThrownBy(() -> reservationService.execute(command))
                .isInstanceOf(BusinessException.class)
                .extracting("errorCode")
                .isEqualTo(ErrorCode.SEAT_NOT_AVAILABLE);
    }
}