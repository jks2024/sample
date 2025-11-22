package com.sbs.sample.repository;
import com.sbs.sample.entity.Cart;
import com.sbs.sample.entity.Member;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import javax.persistence.EntityManager;
import javax.persistence.EntityNotFoundException;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@Slf4j
@SpringBootTest // 스프링 컨텍스트를 가져와 테스트 환경 설정
@Transactional  // 데이터베이스의 논리적인 작업 단위, 모두 성공하는 경우가 아니면 롤백
class CartRepositoryTest {
    @Autowired  // 스프링 컨테이너에서 해당 빈에 해당하는 의존성을 주입 받음
    CartRepository cartRepository;  // 의존성 주입으로 사용하기 때문에 객체 생성 하지 않음
    @Autowired
    MemberRepository memberRepository;  // 회원 정보 DB을 엑세스 하기 위해서 의존성 주입 받음

    @PersistenceContext  //JPA의 EntityManager를 주입
    EntityManager em;

    // 회원 엔티티 생성
    public Member createMemberInfo() {
        Member member = new Member();
        member.setName("곰돌이사육사");
        member.setEmail("jks2024@gmail.com");
        member.setPwd("sphb8250");
        member.setRegDate(LocalDateTime.now()); // ??
        return member;
    }
    @Test
    @DisplayName("장바구니 회원 매핑 조회 테스트")
    public void findCartAndMemberTest() {
        Member member = createMemberInfo(); // 생성된 회원 정보를 대입 받음
        memberRepository.save(member);

        Cart cart = new Cart();
        cart.setCartName("장바구니");
        cart.setMember(member);
        cartRepository.save(cart);

        em.flush(); // 강제 쓰기 동작
        em.clear(); // 쓰기 동작 이후에 클리어 작업

        Cart saveCart = cartRepository.findById(cart.getId()).orElseThrow(EntityNotFoundException::new);

    }




}