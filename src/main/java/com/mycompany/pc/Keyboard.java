package com.mycompany.pc;

public class Keyboard extends Devices {
    public Keyboard() {
        this("Keyboard");
    }

    public Keyboard(String name) {
        super(name);
    }

    @Override
    public boolean connect() {
        if (super.connect()) {
            System.out.println(getName() + " connected. Keyboard ready for input.");
            return true;
        }
        return false;
    }
}
