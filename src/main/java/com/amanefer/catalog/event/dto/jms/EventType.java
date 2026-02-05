package com.amanefer.catalog.event.dto.jms;

public enum EventType {
    ORDER_PAID(Types.ORDER_PAID);

    EventType(String name) {
        this.name = name;
    }

    private final String name;

    public String getName() {
        return name;
    }

    public static final class Types {

        private Types() {
        }

        public static final String ORDER_PAID = "ORDER_PAID";
    }
}