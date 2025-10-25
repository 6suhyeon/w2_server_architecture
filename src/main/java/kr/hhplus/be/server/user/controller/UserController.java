package kr.hhplus.be.server.user.controller;

import jakarta.validation.Valid;
import kr.hhplus.be.server.common.response.ApiResponse;
import kr.hhplus.be.server.user.domain.dto.request.LoginRequest;
import kr.hhplus.be.server.user.domain.dto.response.UserResponse;
import kr.hhplus.be.server.user.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    @PostMapping("/login")
    public ApiResponse<UserResponse.Auth> login(@Valid @RequestBody LoginRequest request) {
        log.info("로그인 요청 - username: {}", request.getUsername());

        UserResponse.Auth response = userService.login(request);

        return ApiResponse.success("로그인 성공", response);
    }
}
