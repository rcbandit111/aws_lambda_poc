package com.aws.lambda.rest.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class PartnershipRequestDTO {

    private String partnerType;
    private String websiteUrl;
    private String firstName;
    private String lastName;
    private String phone;
    private String email;
    private String companyName;
    private String country;
    private String message;
}
