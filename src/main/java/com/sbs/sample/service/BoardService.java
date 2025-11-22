package com.sbs.sample.service;

import com.sbs.sample.dto.BoardResDto;
import com.sbs.sample.dto.BoardWriteDto;
import com.sbs.sample.entity.Board;
import com.sbs.sample.entity.Member;
import com.sbs.sample.repository.BoardRepository;
import com.sbs.sample.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@Transactional  //  개별 메서드에 걸수도 있고 클래스 걸수도 있음 (클래스에 설정하면 모든 메서드가 트랜잭션 처리가 됨)
@RequiredArgsConstructor
public class BoardService {
    private final BoardRepository boardRepository;
    private final MemberRepository memberRepository;
    // 게시글 등록
    public boolean saveBoard(BoardWriteDto boardWriteDto) {
        try {
            Board board = createBoardFromDto(boardWriteDto);
            boardRepository.save(board); // DB에 게시글 등록
            return true;
        } catch (Exception e) {
            log.error("게시글 등록 실패 : {}", e.getMessage());
            return false;
        }
    }

    // 게시글 전체 조회
    public List<BoardResDto> getBoardList() {
        List<Board> boards = boardRepository.findAll();  // 회원 목록 전체 조회
        List<BoardResDto> boardResDtos = new ArrayList<>(); // DTO로 반환하기 위한 리스트 생성
        for (Board board : boards) {
            // convertEntityToDto()의 반환값이 BoardResDto의 객체
            boardResDtos.add(convertEntityToDto(board));
        }
        return boardResDtos; // 리스트 반환
    }

    // 게시글 단건(상세) 조회
    public BoardResDto getBoardDetail(Long id) {
        // 게시글 존재 여부 확인
        Board board = boardRepository.findById(id)
                .orElseThrow(()->new RuntimeException("해당 게시글이 존재하지 않습니다."));
        return convertEntityToDto(board);
    }

    // 게시글 수정
    public boolean modifyBoard(Long id, BoardWriteDto boardWriteDto) {
        try {
            Board board = boardRepository.findById(id)
                    .orElseThrow(()-> new RuntimeException("해당 게시글이 존재 하지 않습니다."));

            Member member = memberRepository.findByEmail(boardWriteDto.getEmail())
                            .orElseThrow(()-> new RuntimeException("회원이 존재하지 않습니다."));

            board.setTitle(boardWriteDto.getTitle());
            board.setContent(boardWriteDto.getContent());
            board.setImage(boardWriteDto.getImg());
            board.setMember(member);
            boardRepository.save(board);
            return true;
        } catch (Exception e) {
            log.error("게시글 수정 실패 : {}", e.getMessage());
            return false;
        }
    }

    // 게시글 삭제

    // 게시글 페이지네이션
    public Page<BoardResDto> getBoardList(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);

        return boardRepository.findAll(pageable)
                .map(board -> convertEntityToDto(board));   // ★ DTO로 매핑
    }

    // Entity -> DTO 변환

    // DTO -> Entity 변환

    // 공통 메서드 : DTO -> Entity
    private Board createBoardFromDto(BoardWriteDto boardWriteDto) {

        // 회원 정보 확인 후 회원 객체 반환
        Member member = memberRepository.findByEmail(boardWriteDto.getEmail())
                .orElseThrow(() -> new RuntimeException("해당 회원이 존재 하지 않습니다."));

        Board board = new Board(); // 빈 객체 생성
        board.setTitle(boardWriteDto.getTitle());      // 제목
        board.setContent(boardWriteDto.getContent());  // 내용
        board.setImage(boardWriteDto.getImg());        // 이미지
        board.setMember(member);  // 회원 정보는 이메일을 통해서 회원 객체를 찾아서 넣어 줌
        return board;  // Entity 반환
    }
    // 공통 메서드 : Entity -> DTO
    private BoardResDto convertEntityToDto(Board board) {
        BoardResDto boardResDto = new BoardResDto(); // 빈 객체 생성
        boardResDto.setBoardId(board.getId());
        boardResDto.setEmail(board.getMember().getEmail());
        boardResDto.setTitle(board.getTitle());
        boardResDto.setImg(board.getImage());
        boardResDto.setContent(board.getContent());
        boardResDto.setRegDate(board.getCreateTime());
        return boardResDto;
    }

}
