package com.amanefer.catalog.event.artemis;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
@RequiredArgsConstructor
public class JmsEventMapper {

    private final ObjectMapper mapper;

    public <T> T map(Object payload, Class<T> clazz) {
        return mapper.convertValue(payload, clazz);
    }
}
