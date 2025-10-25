package kr.hhplus.be.server.concert.domain;

import jakarta.persistence.*;
import kr.hhplus.be.server.common.entity.BaseEntity;
import kr.hhplus.be.server.common.exception.BusinessException;
import kr.hhplus.be.server.common.exception.ErrorCode;
import kr.hhplus.be.server.concert.domain.enums.SeatStatus;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "seat")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
public class Seat extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "seat_id")
    private Long id;

    @Column(name = "seat_number")
    private int seatNumber;

    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private SeatStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "concert_schedule_id")
    private ConcertSchedule concertSchedule;

    // 생성자
    public Seat(int seatNumber, SeatStatus status, ConcertSchedule concertSchedule) {
        this.seatNumber = seatNumber;
        this.status = status;
        this.concertSchedule = concertSchedule;
    }

    // 객체 생성
    public static Seat create(int seatNumber, ConcertSchedule concertSchedule) {
        return new Seat(seatNumber, SeatStatus.AVAILABLE, concertSchedule);
    }

    // 비즈니스 로직
    // 좌석 예약
    public void reserve() {
        if (this.status != SeatStatus.AVAILABLE) {
            throw new BusinessException(ErrorCode.SEAT_ALREADY_RESERVED);
        }

        this.status = SeatStatus.RESERVED;
    }

    public void complete() {
        if (this.status != SeatStatus.RESERVED) {
            throw new BusinessException(ErrorCode.SEAT_NOT_AVAILABLE);
        }
        this.status = SeatStatus.COMPLETED;
    }

    public void release() {
        this.status = SeatStatus.AVAILABLE;
    }

    public boolean isAvailable() {
        return this.status == SeatStatus.AVAILABLE;
    }
}
