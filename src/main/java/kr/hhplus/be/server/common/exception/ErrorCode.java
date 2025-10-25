package kr.hhplus.be.server.common.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {
    // ========== Concert ==========
    CONCERT_NOT_FOUND(HttpStatus.NOT_FOUND, "CNT001", "콘서트를 찾을 수 없습니다. ID : %s"),
    CONCERT_SCHEDULE_NOT_FOUND(HttpStatus.NOT_FOUND, "CNT002", "콘서트 일정을 찾을 수 없습니다."),
    SEAT_NOT_FOUND(HttpStatus.NOT_FOUND, "CNT003", "좌석을 찾을 수 없습니다. ID : %l"),

    // ========== Reservation ==========
    RESERVATION_NOT_FOUND(HttpStatus.NOT_FOUND, "RSV001", "예약을 찾을 수 없습니다."),
    SEAT_ALREADY_RESERVED(HttpStatus.CONFLICT, "RSV002", "이미 예약된 좌석입니다."),
    SEAT_NOT_AVAILABLE(HttpStatus.CONFLICT, "RSV004", "좌석을 예약할 수 없습니다."),

    // ========== User ==========
    USER_NOT_FOUND(HttpStatus.NOT_FOUND, "USR001", "사용자를 찾을 수 없습니다."),
    INVALID_PASSWORD(HttpStatus.UNAUTHORIZED, "AUTH003", "비밀번호가 일치하지 않습니다."),
    ACCOUNT_NOT_FOUND(HttpStatus.NOT_FOUND, "USR002", "계정을 찾을 수 없습니다."),
    INSUFFICIENT_BALANCE(HttpStatus.BAD_REQUEST, "USR003", "잔액이 부족합니다."),

    // ========== Common ==========
    INVALID_INPUT_VALUE(HttpStatus.BAD_REQUEST, "CMN001", "잘못된 입력값입니다."),
    METHOD_NOT_ALLOWED(HttpStatus.METHOD_NOT_ALLOWED, "CMN002", "지원하지 않는 HTTP 메서드입니다."),
    INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "CMN999", "서버 오류가 발생했습니다.");

    private final HttpStatus httpStatus;
    private final String code;
    private final String message;
}
