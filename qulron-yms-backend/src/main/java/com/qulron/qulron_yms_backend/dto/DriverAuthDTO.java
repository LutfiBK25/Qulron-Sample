package com.qulron.qulron_yms_backend.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qulron.qulron_yms_backend.entity.Trailer;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class DriverAuthDTO {
    private int statusCode;
    private String error;
    private String message;
    private String messageCode;
    private String token;
    private String refreshToken;
    private String expirationTime;
    private String phoneNumber;
    private String driverName;
    private String verificationCode;
    private boolean hasTrailer;
}
