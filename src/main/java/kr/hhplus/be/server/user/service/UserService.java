package kr.hhplus.be.server.user.service;

import kr.hhplus.be.server.auth.JwtTokenProvider;
import kr.hhplus.be.server.common.exception.BusinessException;
import kr.hhplus.be.server.common.exception.ErrorCode;
import kr.hhplus.be.server.user.domain.User;
import kr.hhplus.be.server.user.domain.dto.request.LoginRequest;
import kr.hhplus.be.server.user.domain.dto.response.UserResponse;
import kr.hhplus.be.server.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class UserService {
    private final UserRepository userRepository;
    private final JwtTokenProvider jwtTokenProvider;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public UserResponse.Auth login(LoginRequest request) {
        // 사용자 조회
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));

        // 비밀번호 검증
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new BusinessException(ErrorCode.INVALID_PASSWORD);
        }

        // Access Token 생성
        String accessToken = jwtTokenProvider.createAccessToken(user.getId(), user.getUsername());

        // Refresh Token 생성
        String refreshToken = jwtTokenProvider.createRefreshToken(user.getId());

        // 토큰 반환
        return UserResponse.Auth.of(
                user.getId(),
                user.getUsername(),
                accessToken,
                refreshToken
        );
    }
}
