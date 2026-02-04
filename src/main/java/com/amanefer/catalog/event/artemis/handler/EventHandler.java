package com.amanefer.catalog.event.artemis.handler;

import com.amanefer.catalog.event.dto.jms.BaseEvent;

public interface EventHandler<T extends BaseEvent> {

    Class<T> getSupportedType();

    void handle(T event);
}
