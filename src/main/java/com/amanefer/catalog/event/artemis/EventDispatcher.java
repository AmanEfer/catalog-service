package com.amanefer.catalog.event.artemis;

import com.amanefer.catalog.event.artemis.handler.EventHandler;
import com.amanefer.catalog.event.dto.jms.BaseEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Slf4j
@Component
public class EventDispatcher {

    private final Map<Class<? extends BaseEvent>, EventHandler<?>> handlers;

    public EventDispatcher(List<EventHandler<?>> handlerList) {
        this.handlers = handlerList.stream()
                .collect(Collectors.toMap(
                        EventHandler::getSupportedType,
                        Function.identity()));
    }

    @SuppressWarnings("unchecked")
    public void dispatch(BaseEvent event) {
        EventHandler<BaseEvent> handler = (EventHandler<BaseEvent>) handlers.get(event.getClass());

        if (handler != null) {
            handler.handle(event);
        } else {
            log.warn("Handler doesn't exist for: event class={}", event.getClass().getName());
        }
    }

}
