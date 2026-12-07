package com.fulfilment.application.monolith.stores;

public class StoreEvent {

    public enum Type { CREATED, UPDATED }

    private final Type type;
    private final Store store;

    public StoreEvent(Type type, Store store) {
        this.type = type;
        this.store = store;
    }

    public Type getType() { return type; }
    public Store getStore() { return store; }
}