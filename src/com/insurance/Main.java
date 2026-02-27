package com.insurance;

import com.insurance.ui.*;

public class Main {

    private static final boolean USE_GUI = false;

    public static void main(String[] args) {

        if (USE_GUI) {
            new GUIUI().start();
        } else {
            new TerminalUI().start();
        }
    }
}