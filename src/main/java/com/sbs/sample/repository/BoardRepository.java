package com.sbs.sample.repository;

import com.sbs.sample.entity.Board;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BoardRepository extends JpaRepository<Board, Long> {
    // 제목을 포함한 게시글 찾기 : LIKE 검색
    List<Board> findByTitleContaining(String title);

    // email로 게시글 찾기
    List<Board> findByMemberEmail(String email);

    // 페이지네이션
    Page<Board> findAll(Pageable pageable);
}
