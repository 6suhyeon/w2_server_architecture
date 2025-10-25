package kr.hhplus.be.server.concert.domain.dto.response;

import kr.hhplus.be.server.concert.domain.Concert;
import kr.hhplus.be.server.concert.domain.ConcertSchedule;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;

public class ConcertResponse {

    @Getter
    @AllArgsConstructor
    public static class ConcertSchedules {
        private Long concertId;
        private String title;
        private List<ConcertScheduleInfo> availableDates;

        public static ConcertSchedules from(Concert concert, List<ConcertScheduleInfo> concertScheduleInfos) {
            return new ConcertSchedules(
                    concert.getId(),
                    concert.getTitle(),
                    concertScheduleInfos
            );
        }

        @Getter
        @AllArgsConstructor
        public static class ConcertScheduleInfo {
            private Long concertScheduleId;
            private LocalDateTime date;
            private String location;
            private int totalSeats;
            private int availableSeats;

            public static ConcertScheduleInfo from(ConcertSchedule concertSchedule) {
                return new ConcertScheduleInfo(concertSchedule.getId(),
                        concertSchedule.getDate(),
                        concertSchedule.getLocation(),
                        concertSchedule.getTotalSeats(),
                        concertSchedule.getAvailableSeats());
            }
        }
    }


}
