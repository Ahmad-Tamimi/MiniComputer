package com.mycompany.pc;

public abstract class Devices implements Connectable {
    private String name;
    private boolean connected;

    public Devices(String name) {
        this.name = name;
        this.connected = false;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public boolean isConnected() {
        return connected;
    }

    @Override
    public boolean connect() {
        if (connected) return false;
        connected = true;
        return true;
    }

    @Override
    public boolean disconnect() {
        if (!connected) return false;
        connected = false;
        System.out.println(name + " disconnected.");
        return true;
    }
}
