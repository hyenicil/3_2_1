package com.game79._3_2_1.ui.styles;

import com.game79._3_2_1.ui.MainMenuView;
import com.vaadin.flow.dom.Style;

public final class MainMenuStyles {
    public static void applyRootStyle(MainMenuView mainMenuView) {
        Style style = mainMenuView.getStyle();
        style.set("background-color", "white")
                .set("min-height", "100vh")
                .set("position", "relative"); // main menu referans noktasi
    }

    public static void applyLogoutButtonStyle(MainMenuView mainMenuView) {
        
    }

}
