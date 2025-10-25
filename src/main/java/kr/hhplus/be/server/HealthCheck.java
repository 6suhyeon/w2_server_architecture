package kr.hhplus.be.server;

import kr.hhplus.be.server.common.response.ApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
public class HealthCheck {

    @GetMapping("/")
    public ApiResponse<String> healthCheck() {
        return ApiResponse.success("헬스체크", "ok");
    }
}
