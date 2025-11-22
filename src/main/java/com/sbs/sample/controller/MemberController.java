package com.sbs.sample.controller;

import com.sbs.sample.dto.MemberModifyReqDto;
import com.sbs.sample.dto.MemberResDto;
import com.sbs.sample.service.MemberService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController // Rest API 방식(GET, POST, PUT, DELETE)에 대한 요청, JSON 역 직렬화 지원
@RequiredArgsConstructor  // 롬복으로 생성자 자동 생성
@CrossOrigin(origins = "http://localhost:3000")  // 동일 출처 에러 방지
@RequestMapping("/users")  // MemberController 에 대한 공통 URL
public class MemberController {
    private final MemberService memberService;

    // 회원 전체 조회
    @GetMapping("/list")
    public ResponseEntity<List<MemberResDto>> getMembers() {
        return ResponseEntity.ok(memberService.findAll());
    }
    // 개별 회원 조회 : Path Variable
    @GetMapping("/{email}")
    public ResponseEntity<MemberResDto> getMember(@PathVariable String email) {
        return ResponseEntity.ok(memberService.findByEmail(email));
    }

    // 회원 정보 수정(PUT) : @RequestBody
    @PutMapping("/modify")
    public ResponseEntity<Boolean> updateMember(@RequestBody MemberModifyReqDto memberDto) {
        return ResponseEntity.ok(memberService.modifyMember(memberDto));
    }

    // 회원 정보 삭제(DELETE) : Path Variable
    @DeleteMapping("/delete/{email}")
    public ResponseEntity<Boolean> deleteMember(@PathVariable String email) {
        return ResponseEntity.ok(memberService.deleteMember(email));
    }

}
