package com.livebidding.serviceclients.Clients;

import com.livebidding.shared.DTOs.AuthorizationDtos;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class IdentityServerClient {
    private final WebClient webClient;
    private final String identityServerBaseUrl = "http://localhost:8080";

    @Cacheable(value = "permissions", key = "{#authToken, #resourceId, #permissionNeeded}")
    public boolean checkPermission(
            String authToken,
            UUID resourceId,
            String permissionNeeded
    ){
        if (authToken == null || !authToken.startsWith("Bearer ")) {
            return false;
        }
        AuthorizationDtos.AuthorizationResponse response =  webClient
                .get()
                .uri(identityServerBaseUrl + "/api/authorization/check-permission", uriBuilder ->
                        uriBuilder
                                .queryParam("resourceId", resourceId)
                                .queryParam("permission", permissionNeeded)
                                .build()
                )
                .header("Authorization", "Bearer " + authToken)
                .retrieve()
                .bodyToMono(AuthorizationDtos.AuthorizationResponse.class)
                .block();
        return response != null && response.granted();
    }
}
