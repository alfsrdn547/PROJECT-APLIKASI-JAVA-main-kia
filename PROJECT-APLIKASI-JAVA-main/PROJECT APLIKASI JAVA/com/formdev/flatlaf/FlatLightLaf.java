package com.formdev.flatlaf;

import javax.swing.LookAndFeel;
import javax.swing.UIDefaults;
import javax.swing.plaf.basic.BasicLookAndFeel;

/**
 * Fallback stub for FlatLightLaf when the real FlatLaf library is not on the
 * classpath. Extends BasicLookAndFeel so UIManager.setLookAndFeel accepts it.
 * To get the real FlatLaf look, add lib/flatlaf-3.5.4.jar to the classpath
 * BEFORE this compiled stub on the classpath order, or delete this file.
 */
public class FlatLightLaf extends BasicLookAndFeel {
    private static final long serialVersionUID = 1L;

    @Override
    public String getName() {
        return "FlatLightLaf (stub)";
    }

    @Override
    public String getID() {
        return "FlatLightLaf";
    }

    @Override
    public String getDescription() {
        return "Stub fallback for FlatLightLaf when the FlatLaf library is unavailable.";
    }

    @Override
    public boolean isNativeLookAndFeel() {
        return false;
    }

    @Override
    public boolean isSupportedLookAndFeel() {
        return true;
    }

    @Override
    public UIDefaults getDefaults() {
        return new UIDefaults();
    }
}