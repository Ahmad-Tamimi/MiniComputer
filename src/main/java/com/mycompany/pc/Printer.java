package com.mycompany.pc;

public class Printer extends Devices {
    public Printer() {
        this("Printer");
    }

    public Printer(String name) {
        super(name);
    }

    @Override
    public boolean connect() {
        if (super.connect()) {
            System.out.println(getName() + " connected. Printer ready to print.");
            return true;
        }
        return false;
    }
}
