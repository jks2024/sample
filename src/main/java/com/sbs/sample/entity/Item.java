package com.sbs.sample.entity;
// 상품 엔티티 클래스 설계

import com.sbs.sample.constant.ItemSellStatus;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.persistence.*;
import java.time.LocalDateTime;

@Getter @Setter  // 롬복 기능을 이용해 게터와 세터 자동 생성
@ToString  // ToString 메서드 자동 오버라이딩
@Entity
public class Item {
    @Id  // 기본 키 지정 필드 (PK, Primary Key)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="item_id")
    private Long id;           // 상품 코드

    @Column(nullable = false, length = 50)
    private String itemNm;     // 상품명

    @Column(nullable = false)
    private int price;         // 가격

    @Column(nullable = false)
    private int stockNumber;   // 재고 수량

    @Lob
    @Column(nullable = false)
    private String itemDetail; // 상품 상세 설명

    @Enumerated(EnumType.STRING)
    private ItemSellStatus itemSellStatus;  // 상품 판매 상태
    private LocalDateTime regTime; // 등록 시간
    private LocalDateTime updateTime;  // 수정 시간
}
