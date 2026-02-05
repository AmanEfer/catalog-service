package com.amanefer.catalog.event.artemis.handler;

import com.amanefer.catalog.event.dto.jms.EventMessage;

public interface EventHandler<T extends EventMessage> {

    Class<T> getSupportedType();

    void handle(T event);
}
