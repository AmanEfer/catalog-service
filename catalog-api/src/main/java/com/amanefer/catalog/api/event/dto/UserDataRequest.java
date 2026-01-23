package com.amanefer.catalog.api.event.dto;

import java.util.UUID;

public record UserDataRequest(
        UUID userId
) {
}
