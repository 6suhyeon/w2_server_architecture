package kr.hhplus.be.server.payment.domain;

import jakarta.persistence.*;
import kr.hhplus.be.server.common.entity.BaseEntity;
import kr.hhplus.be.server.payment.domain.enums.PaymentStatus;
import kr.hhplus.be.server.reservation.domain.Reservation;
import kr.hhplus.be.server.user.domain.Account;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "payment")
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Payment extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "payment_id")
    private Long id;

    @Column(name = "amount")
    private Integer amount;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private PaymentStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reservation_id")
    private Reservation reservation;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "account_id")
    private Account account;

    // 생성자
    public Payment(Integer amount, PaymentStatus status, Reservation reservation, Account account) {
        this.amount = amount;
        this.status = status;
        this.reservation = reservation;
        this.account = account;
    }

    // 객체 생성
    public static Payment create(Integer amount, Reservation reservation, Account account) {
        return new Payment(amount, PaymentStatus.COMPLETED, reservation, account);
    }

    // 비즈니스 로직
    // 결제 취소
    public void cancel() {
        this.status = PaymentStatus.CANCELLED;
    }
}
