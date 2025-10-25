package kr.hhplus.be.server.user.domain.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

public class UserResponse {

    @Getter
    @AllArgsConstructor
    public static class Auth {
        private Long userId;
        private String username;
        private String accessToken;
        private String refreshToken;
        private String tokenType;

        public static Auth of(Long userId, String username, String accessToken, String refreshToken) {
            return new Auth(userId, username, accessToken, refreshToken, "Bearer");
        }
    }

    @Getter
    @AllArgsConstructor
    public static class TokenRefresh {
        private String accessToken;
        private String tokenType;

        public static TokenRefresh of(String accessToken) {
            return new TokenRefresh(accessToken, "Bearer");
        }
    }

}
