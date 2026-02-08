package com.amanefer.catalog.event.messaging.handler;

import com.amanefer.catalog.event.dto.messaging.EventMessage;

public interface EventHandler<T extends EventMessage> {

    Class<T> getSupportedType();

    void handle(T event);
}
