package com.amanefer.catalog.event.dto.jms;

import lombok.Getter;

@Getter
public enum EventType {
    ORDER_PAID(Types.ORDER_PAID);

    private final String name;

    EventType(String name) {
        this.name = name;
    }

    public static final class Types {

        private Types() {
        }

        public static final String ORDER_PAID = "ORDER_PAID";
    }
}