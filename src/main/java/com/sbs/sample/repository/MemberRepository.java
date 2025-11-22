package com.sbs.sample.repository;
import com.sbs.sample.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
// DB와 연결되는 부분, @Repository는 @Component의 일종, 싱글톤 개념이 적용되어 단 하나의 객체만 생성
public interface MemberRepository extends JpaRepository<Member, Long> {
    // findByAll() => SELECT * from member;

    // SELECT * from member WHERE email = '';
    Optional<Member> findByEmail(String email);
    boolean existsByEmail(String email);
    // SELECT * from member WHERE email = '' and pwd = '';
    Optional<Member> findByEmailAndPwd(String email, String pwd);
}
