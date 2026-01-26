package com.amanefer.catalog.event.dto;

import java.util.UUID;

public record UserDataRequest(
        UUID userId
) {
}
