package com.qulron.qulron_yms_backend.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qulron.qulron_yms_backend.entity.Trailer;
import lombok.Data;

@Data
// Exclude null fields from JSON output to reduce payload size.
@JsonInclude(JsonInclude.Include.NON_NULL)
// Ignore unknown fields in JSON input to prevent errors when deserializing.
@JsonIgnoreProperties(ignoreUnknown = true)
public class TrailerDTO {
    private int statusCode;
    private String error;
    private String message;
    private String messageCode;
    private String trailerNumber;
    private Long orderId;
    private Trailer trailer;
    private boolean hasTrailer;
}
