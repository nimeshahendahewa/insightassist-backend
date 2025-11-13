package com.insightassist.insightassist_backend.dto;

import lombok.Data;


@Data
public class UpdateProfileRequest {
    private String name;
    private String email;
    private String phone;
    private String location;
    private String profileImage;
}

