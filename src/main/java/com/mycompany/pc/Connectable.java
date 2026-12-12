package com.mycompany.pc;

public interface Connectable {
    boolean connect();
    boolean disconnect();
    boolean isConnected();
    String getName();
}
