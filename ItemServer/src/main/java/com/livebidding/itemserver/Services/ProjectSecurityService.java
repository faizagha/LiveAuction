package com.livebidding.itemserver.Services;

import com.livebidding.itemserver.Repositories.ItemRepository;
import com.livebidding.serviceclients.Clients.IdentityServerClient;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.UUID;

@Component("projectSecurity")
@RequiredArgsConstructor
public class ProjectSecurityService {
    private final ItemRepository itemRepository;

    private final IdentityServerClient identityServerClient;

    public boolean isItemOwner(Authentication authentication, UUID itemId){
        if (authentication == null) {
            return false;
        }
        UUID userId = UUID.fromString(authentication.getName());
        return itemRepository.existsByIdAndOwnerId(itemId, userId);
    }

    public boolean hasRole(Authentication authentication, String role) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return false;
        }
        return authentication.getAuthorities().stream()
                .anyMatch(grantedAuthority -> grantedAuthority.getAuthority().equals(role));
    }

    public boolean hasPermission(UUID resourceId, String permissionNeeded) {
        String jwtToken = getCurrentJwt();
        return identityServerClient.checkPermission(
                jwtToken,
                resourceId,
                permissionNeeded
        );
    }

    private String getCurrentJwt() {
        var requestAttributes = RequestContextHolder.getRequestAttributes();
        if (requestAttributes instanceof ServletRequestAttributes) {
            HttpServletRequest request = ((ServletRequestAttributes) requestAttributes).getRequest();
            final String authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);
            if (authHeader != null && authHeader.startsWith("Bearer ")) {
                return authHeader.substring(7);
            }
        }
        return null;
    }
}