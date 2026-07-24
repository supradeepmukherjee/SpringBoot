package com.supradeep.jpa.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter @Setter
public class RegisteredUserResDto {
    private String name;
    private Long id;
}
