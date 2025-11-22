package com.sbs.sample.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.persistence.*;

@Entity  // 클래스를 DB Table로 만들기 위한 어느테이션
@Table(name = "cart")  // DB Table 이름, DB는 대/소문자 구분을 하지 않음
@Getter @Setter @ToString  // 롬복 라이브러리에서 제공
public class Cart {
    @Id  // Primary Key
    @Column(name="cart_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY) // MySQL 위임, 자동 증가
    private Long id;

    @Column(nullable = false)  // null을 허용하지 않음에 대한 제약 조건
    private String cartName;   // cart_name

    @OneToOne  // 1대1 연관관계 매핑
    @JoinColumn(name = "member_id")  // 매핑할 외래키 지정
    private Member member;

}
