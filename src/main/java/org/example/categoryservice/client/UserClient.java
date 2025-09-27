package org.example.categoryservice.client;

import org.example.categoryservice.model.dto.response.ApiResponse;
import org.example.categoryservice.model.dto.response.AppUserResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "auth-service", path = "/api/v1/profiles")
public interface UserClient {
    @GetMapping
    ApiResponse<AppUserResponse> getCurrentUserProfile();
}
