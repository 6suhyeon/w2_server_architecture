package kr.hhplus.be.server.concert.domain.dto.response;

import kr.hhplus.be.server.concert.domain.ConcertSchedule;
import kr.hhplus.be.server.concert.domain.Seat;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;

public class ConcertScheduleResponse {

    @Getter
    @AllArgsConstructor
    public static class Seats {
        private Long concertScheduleId;
        private String title;
        private LocalDateTime date;
        private String location;
        private List<SeatInfo> seats;

        public static Seats from(ConcertSchedule concertSchedule, List<SeatInfo> seatInfos) {
            return new Seats(
                    concertSchedule.getId(),
                    concertSchedule.getConcert().getTitle(),
                    concertSchedule.getDate(),
                    concertSchedule.getLocation(),
                    seatInfos
            );
        }

        @Getter
        @AllArgsConstructor
        public static class SeatInfo {
            private Long seatId;
            private Integer seatNumber;
            private String status;

            public static SeatInfo from(Seat seat) {
                return new SeatInfo(
                        seat.getId(),
                        seat.getSeatNumber(),
                        seat.getStatus().getCode()
                );
            }
        }


    }
}
