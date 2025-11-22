package com.sbs.sample.service;

import com.sbs.sample.dto.LoginReqDto;
import com.sbs.sample.dto.SignUpReqDto;
import com.sbs.sample.entity.Member;
import com.sbs.sample.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.Optional;

@Service // 스프링 빈 컨테이너에 등록된 싱글톤 객체
@Transactional // 여러개의 물리적 작업 단위를 논리적으로 묶음
@RequiredArgsConstructor
@Slf4j  // log 메시지를 사용하기 위함. 롬복에서 제공
public class AuthService {
    private final MemberRepository memberRepository;  // 생성자를 통한 의존성 주입

    // 회원 가입 여부 확인
    public boolean isMember(String email) {
        return memberRepository.existsByEmail(email);
    }
    // 회원 가입
    public boolean signup(SignUpReqDto signUpReqDto) {
        try {
            Member member = convertDtoToEntity(signUpReqDto);
            memberRepository.save(member);  // INSERT와 UPDATE
            return true;
        } catch (Exception e) {
            log.error("회원 가입 시 오류 발생 : {}", e.getMessage());
            return false;
        }
    }
    // 로그인
    public boolean login(LoginReqDto loginReqDto) {
        // Optional
        Optional<Member> member = memberRepository
                .findByEmailAndPwd(loginReqDto.getEmail(), loginReqDto.getPwd());
        return member.isPresent(); // 객체가 있으면 true, 없으면 false
    }

    // DTO를 Entity로 변환하는 메서드
    private Member convertDtoToEntity(SignUpReqDto signUpReqDto) {
        Member member = new Member(); // Member 빈 객체 생성
        member.setEmail(signUpReqDto.getEmail());
        member.setPwd(signUpReqDto.getPwd());
        member.setName(signUpReqDto.getName());
        return member;
    }
}
