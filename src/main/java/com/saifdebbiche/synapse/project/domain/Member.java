package com.saifdebbiche.synapse.project.domain;

import java.util.UUID;

public class Member {
    private MemberId id;
    private MemberEmail email;

    private MemberUsername username;

    private ImageReference portfolioImage;



    



    public record MemberId(UUID memberId){

    }
    public record MemberUsername(String username){

    }
}
