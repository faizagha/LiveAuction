package com.livebidding.shared.DTOs;

import java.util.UUID;

public final class AuthorizationDtos {
    private AuthorizationDtos() {}

    public record AuthorizationResponse(boolean granted) {}
}