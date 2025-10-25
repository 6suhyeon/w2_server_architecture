package kr.hhplus.be.server;

import kr.hhplus.be.server.concert.domain.Concert;
import kr.hhplus.be.server.concert.domain.ConcertSchedule;
import kr.hhplus.be.server.concert.domain.Seat;
import kr.hhplus.be.server.concert.domain.enums.SeatStatus;
import kr.hhplus.be.server.concert.repository.ConcertRepository;
import kr.hhplus.be.server.concert.repository.ConcertScheduleRepository;
import kr.hhplus.be.server.concert.repository.SeatRepository;
import kr.hhplus.be.server.user.domain.Account;
import kr.hhplus.be.server.user.domain.User;
import kr.hhplus.be.server.user.repository.AccountRepository;
import kr.hhplus.be.server.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;

@Slf4j
@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    @Bean
    @Profile("!Test")
    public CommandLineRunner initData(
            ConcertRepository concertRepository,
            ConcertScheduleRepository concertScheduleRepository,
            UserRepository userRepository,
            AccountRepository accountRepository,
            SeatRepository seatRepository,
            PasswordEncoder passwordEncoder
    ) {

        return args -> {
            log.info("========== 데이터 초기화 시작 ==========");

            // 1. 콘서트 생성
            Concert concert = Concert.create("BTS 월드투어 2025", "방탄소년단의 귀환!");
            concertRepository.save(concert);

            // 2. 스케줄 생성
            ConcertSchedule schedule1 = ConcertSchedule.create(
                    LocalDateTime.of(2025, 6, 1, 18, 0),
                    "서울 잠실종합운동장", 50, 40, 150000, concert);

            ConcertSchedule schedule2 = ConcertSchedule.create(
                    LocalDateTime.of(2025, 6, 2, 18, 0),
                    "부산 아시아드주경기장", 50, 50, 150000, concert
            );

            concertScheduleRepository.save(schedule1);
            concertScheduleRepository.save(schedule2);


            // 3. 좌석 생성 (Schedule 1 - 50석)
            for (int i = 1; i <= 50; i++) {
                SeatStatus status;

                if (i <= 40) {
                    status = SeatStatus.AVAILABLE;      // 1-40번: 예약 가능
                } else if (i <= 45) {
                    status = SeatStatus.RESERVED;       // 41-45번: 예약 중
                } else {
                    status = SeatStatus.COMPLETED;      // 46-50번: 예약 완료
                }

                Seat seat = Seat.create(i, schedule1);
                seatRepository.save(seat);
            }

            // 4. 좌석 생성 (Schedule 2 - 50석, 모두 예약 가능)
            for (int i = 1; i <= 50; i++) {
                Seat seat = Seat.create(i, schedule2);
                seatRepository.save(seat);
            }

            // 사용자 생성 (비밀번호 암호화)
            User user1 = User.create("유수현", passwordEncoder.encode("1234"));
            User user2 = User.create("김아현", passwordEncoder.encode("1234"));

            userRepository.save(user1);
            userRepository.save(user2);

            Account account1 = Account.create(400000, user1);
            Account account2 = Account.create(500000, user1);
            Account account3 = Account.create(300000, user1);
            Account account4 = Account.create(450000, user2);
            Account account5 = Account.create(350000, user2);

            accountRepository.save(account1);
            accountRepository.save(account2);
            accountRepository.save(account3);
            accountRepository.save(account4);
            accountRepository.save(account5);
        };
    }
}