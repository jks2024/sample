package com.sbs.sample.entity;
// 한명의 회원은 여러 번 주문할 수 있으므로 주문 엔티티 기준으로 N:1 관계

import com.sbs.sample.constant.OrderStatus;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_id")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "member_id")
    private Member member;

    private LocalDateTime orderDate;

    @Enumerated (EnumType.STRING)
    private OrderStatus orderStatus;

    private LocalDateTime regTime;
    private LocalDateTime updateTime;

    @OneToMany (mappedBy = "order")
    private List<OrderItem> orderItems = new ArrayList<>();

}

