package com.my.chat.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChatUserDto {
    private String username;
    private String nickname;
//    private boolean online;
}
