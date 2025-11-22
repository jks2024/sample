package com.sbs.sample.controller;

import com.sbs.sample.dto.LoginReqDto;
import com.sbs.sample.dto.SignUpReqDto;
import com.sbs.sample.service.AuthService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@CrossOrigin(origins = "http://localhost:3000") // 동일 출처 에러 방지를 위해서
@RestController  // Rest API 통신을 위한 것. JSON 역직렬화 지원
@RequestMapping("/auth")
@RequiredArgsConstructor // 생성자를 자동으로 만들어줌
public class AuthController {
    private final AuthService authService;
    // 회원 가입 여부 확인 // http://localhost:8111/auth/exists/jks2024@gmail.com
    @GetMapping("/exists/{email}")
    public ResponseEntity<Boolean> memberExists(@PathVariable String email) {
        log.info("email: {}", email);
        boolean isTrue = authService.isMember(email);
        return ResponseEntity.ok(!isTrue);
    }
    // 회원 가입
    @PostMapping("/signup")  // 데이터를 추가하기 위한 POST, Body에 데이터를 실어서 전송하는 방식
    public ResponseEntity<Boolean> signup(@RequestBody SignUpReqDto signUpReqDto) {
        log.info("signUpReqDto: {}", signUpReqDto);
        log.info("signUpReqDto: {}", signUpReqDto.getPwd());
        log.info("signUpReqDto: {}", signUpReqDto.getName());
        return ResponseEntity.ok(authService.signup(signUpReqDto));
    }
    // 로그인
    @PostMapping("/login")
    public ResponseEntity<Boolean> login(@RequestBody LoginReqDto loginReqDto) {
        log.info("loginReqDto: {}", loginReqDto.getEmail());
        log.info("loginReqDto: {}", loginReqDto.getPwd());
        boolean isTrue = authService.login(loginReqDto);
        return  ResponseEntity.ok(isTrue);
    }


}
