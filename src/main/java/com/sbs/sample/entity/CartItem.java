package com.sbs.sample.entity;
// Cart <-> CartItem, 1:N 관계 만들기

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.persistence.*;

@Entity
@Getter @Setter @ToString
public class CartItem {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    @Column(name = "cart_item_id")
    private Long id;

    @ManyToOne  // 여러 CartItem은 한개의 cart 속함 N:1
    @JoinColumn(name = "cart_id")
    private Cart cart;  // Cart 객체

    @ManyToOne  // 여러 CartItem은 하나의 Item(상품)에 속할 수 있으므로 N : 1
    @JoinColumn(name = "item_id")
    private Item item;

    private int count;
}
