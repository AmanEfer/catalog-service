package com.amanefer.catalog.event.artemis.handler;

public interface EventHandler {

    boolean isSupported(String eventType);

    void handle(Object event);
}
