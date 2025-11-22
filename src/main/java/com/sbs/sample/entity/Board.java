package com.sbs.sample.entity;
// 게시글 테이블 생성

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Getter @Setter @ToString @NoArgsConstructor
public class Board {
    @Id
    @Column(name = "board_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;  // PK이면서 글번호 생성용

    @Column(length = 256, nullable = false)
    private String title;  // 글 제목, 길이를 256으로 제한, Null 불가

    @Lob  // 대용량 텍스트 작성
    private String content;  // 게시글 내용
    private String image;    // 게시글 첨부 이미지
    private LocalDateTime createTime;
    @PrePersist
    public void prePersist() {
        this.createTime = LocalDateTime.now();
    }
    @ManyToOne(fetch = FetchType.LAZY) // 쓰기 지연 전략
    @JoinColumn(name = "member_id")
    private Member member;  // 회원 객체 가져 오기

}
