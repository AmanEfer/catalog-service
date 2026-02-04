package com.amanefer.catalog.event.artemis.handler;

import com.amanefer.catalog.event.dto.jms.BaseEvent;

public interface EventHandler {

    boolean isSupported(BaseEvent event);

    void handle(BaseEvent event);
}
