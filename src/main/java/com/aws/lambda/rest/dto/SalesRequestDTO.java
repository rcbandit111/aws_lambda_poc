package com.aws.lambda.rest.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class SalesRequestDTO {

    private String firstName;
    private String lastName;
    private String phone;
    private String email;
    private String companyName;
    private String country;
    private String projectedMonthlyVolume;
    private String industry;
    private String companyWebsite;
    private String isEcommercePlatform;
    private String businessDescription;
}
