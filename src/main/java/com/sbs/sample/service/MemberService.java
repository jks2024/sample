package com.sbs.sample.service;

import com.sbs.sample.dto.MemberModifyReqDto;
import com.sbs.sample.dto.MemberResDto;
import com.sbs.sample.entity.Member;
import com.sbs.sample.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.ArrayList;
import java.util.List;

// 회원 관리에 대한 CRUD Service 로직
@Slf4j  // log 메시지 사용
@Service // 스프링 빈 컨테이너에 등록 (싱글톤)
@Transactional  // 논리적인 작업 단위로 묶음 (Rollback 기능)
@RequiredArgsConstructor  // 롬복 기능을 이용해 생성자를 자동 생성
public class MemberService {
    private final MemberRepository memberRepository;  // 생성자를 통한 의존성 주입

    // 회원 전체 조회
    public List<MemberResDto> findAll() {
        List<Member> members = memberRepository.findAll();  // DB 회원 전체 정보를 받아 옴
        List<MemberResDto> memberResDtos = new ArrayList<>();   // 비어있는 ArrayList 생성
        for (Member member : members) {  // Enhanced for(이터러블 객체)문 순회
            memberResDtos.add(covertEntityToDto(member));
        }
        return  memberResDtos;
    }

    // 개별 회원 조회
    public MemberResDto findByEmail(String email) {
        Member member = memberRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("해당 회원이 존재하지 않습니다."));
        return covertEntityToDto(member);
    }

    // 회원 정보 수정
    public boolean modifyMember(MemberModifyReqDto memberDto) {
        try {
            Member member = memberRepository.findByEmail(memberDto.getEmail())
                    .orElseThrow(() -> new RuntimeException("해당 회원이 존재하지 않습니다."));
            member.setName(memberDto.getName());
            member.setPwd(memberDto.getPwd());
            member.setImage(memberDto.getImage());
            memberRepository.save(member);  // 추가와 수정은 둘 다 save 메서드 호출
            return true;

        } catch (Exception e) {
            log.error("회원 정보 수정 실패 : {}", e.getMessage());
            return false;
        }

    }

    // 회원 삭제
    public boolean deleteMember(String email) {
        try {
            Member member = memberRepository.findByEmail(email)
                    .orElseThrow(() -> new RuntimeException("해당 회원이 존재하지 않습니다."));
            memberRepository.delete(member);
            return true;
        } catch (Exception e) {
            log.error("회원 정보 삭제 실패 : {}", e.getMessage());
            return false;
        }
    }

    // 공통 루틴 : Entity -> Dto (DB의 정보를 Frontend로 전달하기 위해 매핑)
    private MemberResDto covertEntityToDto(Member member) {
        MemberResDto memberResDto = new MemberResDto(); // 회원 정보를 담을 빈 객체 생성
        memberResDto.setEmail(member.getEmail());
        memberResDto.setName(member.getName());
        memberResDto.setImage(member.getImage());
        memberResDto.setRegDate(member.getRegDate());
        return memberResDto;
    }

}
