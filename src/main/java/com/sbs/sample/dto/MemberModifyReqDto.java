package com.sbs.sample.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor  // 매개 변수가 없는 생성자
@AllArgsConstructor // 매개 변수가 전부 있는 생성자
public class MemberModifyReqDto {
    private String email;
    private String pwd;
    private String name;
    private String image;
}
