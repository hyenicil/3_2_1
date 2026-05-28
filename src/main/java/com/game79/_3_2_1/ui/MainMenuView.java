package com.game79._3_2_1.ui;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexLayout;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;

import static com.game79._3_2_1.ui.styles.MainMenuStyles.applyLogoutButtonStyle;
import static com.game79._3_2_1.ui.styles.MainMenuStyles.applyRootStyle;


@Route("")
@CssImport("./styles/main-menu.css")
public class MainMenuView extends VerticalLayout {

    public MainMenuView() {
        initializeRootLayout();
        add(buildMainCard());
    }

    private void initializeRootLayout() {
        setSizeFull();
        setAlignItems(Alignment.CENTER);
        setJustifyContentMode(JustifyContentMode.CENTER);
        //applyRootStyle(this);
    }


    private FlexLayout buildMainCard() {

    }

    private Button buildLogoutButton() {
        Button button = new Button("Logout");
        applyLogoutButtonStyle(button);

        return button;
    }

    private Div createMenuCard(String icon, String title, String description, Runnable onClick) {

    }
}