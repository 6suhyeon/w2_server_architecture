package kr.hhplus.be.server.concert.domain;

import jakarta.persistence.*;
import kr.hhplus.be.server.common.entity.BaseEntity;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "concert_schedule")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
public class ConcertSchedule extends BaseEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "concert_schedule_id")
    private Long id;

    @Column(nullable = false)
    private LocalDateTime date;

    @Column
    private String location;

    @Column
    private int totalSeats;

    @Column
    private int availableSeats;

    @Column
    private int price;

    // 연관관계
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "concert_id")
    private Concert concert;

    // 생성자
    public ConcertSchedule(LocalDateTime date, String location, int totalSeats, int availableSeats, int price, Concert concert) {
        this.date = date;
        this.location = location;
        this.totalSeats = totalSeats;
        this.availableSeats = availableSeats;
        this.price = price;
        this.concert = concert;
    }

    // 객체 생성
    public static ConcertSchedule create(LocalDateTime date, String location, int totalSeats, int availableSeats, int price, Concert concert) {
        return new ConcertSchedule(date, location, totalSeats, availableSeats, price, concert);
    }
}
