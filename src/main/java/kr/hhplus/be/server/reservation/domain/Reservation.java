package kr.hhplus.be.server.reservation.domain;

import jakarta.persistence.*;
import kr.hhplus.be.server.common.entity.BaseEntity;
import kr.hhplus.be.server.concert.domain.Seat;
import kr.hhplus.be.server.reservation.domain.enums.ReservationStatus;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "reservation")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
public class Reservation extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "reservation_id")
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "reservation_status")
    private ReservationStatus status;

    @Column
    private LocalDateTime reservedAt;

    @Column
    private LocalDateTime expiredAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "seat_id")
    private Seat seat;

    @Column(nullable = false)
    private Long userId;

    // 생성자
    public Reservation(ReservationStatus status, LocalDateTime reservedAt, LocalDateTime expiredAt, Seat seat, Long userId) {
        this.status = status;
        this.reservedAt = reservedAt;
        this.expiredAt = expiredAt;
        this.seat = seat;
        this.userId = userId;
    }

    // 생성 메서드
    public static Reservation Create(Long userId, Seat seat) {
        return new Reservation(ReservationStatus.PENDING, LocalDateTime.now(), LocalDateTime.now().plusMinutes(5), seat, userId);
    }

    // 비즈니스 로직
    // 예약 만료
    public void expire() {
        this.status = ReservationStatus.EXPIRED;
    }

    // 예약 완료
    public void confirm() {
        this.status = ReservationStatus.CONFIRMED;
    }
}
