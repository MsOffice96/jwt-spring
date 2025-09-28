package org.example.jwt.dto.sign;

import lombok.Getter;
import org.example.jwt.entity.MemberEntity;

@Getter
public class SignUpResp {
    private String userId;
    private String userName;
    private String userPhoneNumber;

    public SignUpResp(MemberEntity memberEntity){
        this.userId = memberEntity.getLoginId();
        this.userName = memberEntity.getUsername();
        this.userPhoneNumber = memberEntity.getPhoneNumber();
    }
}
