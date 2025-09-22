package com.qulron.qulron_yms_backend.dto;

import lombok.Data;
import org.springframework.http.HttpStatusCode;

@Data
public class RouteResponse {
    private HttpStatusCode statusCode;
    private String body;
}
