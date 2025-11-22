package com.sbs.sample.controller;

import com.sbs.sample.dto.BoardResDto;
import com.sbs.sample.dto.BoardWriteDto;
import com.sbs.sample.dto.PageResponse;
import com.sbs.sample.service.BoardService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/board")
public class BoardController {
    private final BoardService boardService;
    // 게시글 등록 (작성자, 제목, 내용, 이미지)
    @PostMapping("/new")
    public ResponseEntity<Boolean> boardRegister(@RequestBody BoardWriteDto boardWriteDto) {
        return ResponseEntity.ok(boardService.saveBoard(boardWriteDto));
    }

    // 게시글 목록 조회
    @GetMapping("/list")
    public ResponseEntity<List<BoardResDto>> boardList() {
        return ResponseEntity.ok(boardService.getBoardList());
    }

    // 게시글 상세 조회 (단건 조회, 댓글와 연계)
    @GetMapping("/{id}")  // URL 경로를 통해서 Board ID를 전달 받음
    public ResponseEntity<BoardResDto> boardDetail(@PathVariable Long id) {
        return ResponseEntity.ok(boardService.getBoardDetail(id));
    }

    // 게시글 수정
    @PutMapping("/{id}")
    public ResponseEntity<Boolean> boardModify(@PathVariable Long id,
                                               @RequestBody BoardWriteDto boardWriteDto) {
        // 서비스 로직에 id와 boardWriteDto를 넘겨서 반환값으로 성공, 실패에 대한 결과를 받음
        return ResponseEntity.ok(boardService.modifyBoard(id, boardWriteDto));
    }


    // 게시글 목록 페이징 (페이지번호, 사이즈)
    @GetMapping("/list/page")
    public ResponseEntity<PageResponse<BoardResDto>> boardList(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {

        Page<BoardResDto> pageResult = boardService.getBoardList(page, size);
        return ResponseEntity.ok(PageResponse.from(pageResult));
    }
    // 게시글 검색
}
