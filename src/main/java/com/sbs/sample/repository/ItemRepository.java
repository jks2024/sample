package com.sbs.sample.repository;

import com.sbs.sample.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

// JpaRepository를 상속 받는 것 만으로도 기본적인 CRUD 구현 됨
@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {
    // SELECT * FROM ITEM WHERE item_nm = "{itemNm}"
    List<Item> findByItemNm(String itemNm);
    // OR 조건 처리, SELECT * FROM ITEM WHERE item_nm = 'nm' or item_detail = 'detail';
    List<Item> findByItemNmOrItemDetail(String nm, String detail);
    // LessThan, SELECT * FROM ITEM WHERE price < 매개변수로 전달 받은 가격
    List<Item> findByPriceLessThan(int price);
    // OrderBy로 정렬, SELECT * FROM ITEM ORDER BY price desc;
    List<Item> findAllByOrderByPriceDesc();
    // JPQL(자바에서 제공하는 객체지향 SQL)
    @Query("select i from Item i where i.itemDetail like %:itemDetail% order by i.price desc")
    List<Item> findByItemDetail(@Param("itemDetail") String itemDetail);
    // Native Query
    @Query(value="select * from item where item_detail like %:itemDetail% order by price desc",
            nativeQuery = true)
    List<Item> findByItemDetailByNative(@Param("itemDetail") String itemDetail);
}
