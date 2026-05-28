package com.game79._3_2_1.ui;

import com.game79._3_2_1.team.entity.Team;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.PasswordField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route("oda-olustur")
@PageTitle("Oda Oluştur - Arena")
@CssImport("./styles/room.css")
public class RoomCreateView extends VerticalLayout {

    public RoomCreateView() {
        setSizeFull();
        setAlignItems(Alignment.CENTER);
        setJustifyContentMode(JustifyContentMode.CENTER);
        addClassName("dark-background");

        VerticalLayout panel = new VerticalLayout();
        panel.setAlignItems(Alignment.CENTER);
        panel.addClassName("room-panel");
        panel.setWidth("520px");
        panel.setPadding(true);
        panel.setSpacing(true);

        // Başlık
        H1 title = new H1("YENİ ODA OLUŞTUR");
        title.addClassName("room-title");

        // Form
        TextField roomName = new TextField("Oda İsmi");
        roomName.setPlaceholder("Örn: Türkçe Bilgi Yarışması #1");
        roomName.setWidthFull();
        roomName.setRequired(true);
        roomName.setHelperText("Diğer oyuncuların göreceği isim");

        PasswordField password = new PasswordField("Parola");
        password.setPlaceholder("Opsiyonel - Boş bırakırsanız herkes girebilir");
        password.setWidthFull();
        password.setHelperText("Parola korumalı oda için");

        // İki sütunlu alanlar
        HorizontalLayout twoColumns = new HorizontalLayout();
        twoColumns.setWidthFull();
        twoColumns.setSpacing(String.valueOf(20));

        IntegerField maxPlayers = new IntegerField("Maksimum Oyuncu");
        maxPlayers.setValue(8);
        maxPlayers.setMin(2);
        maxPlayers.setMax(20);
        maxPlayers.setWidthFull();
        maxPlayers.setHelperText("2 - 20 arası");

        IntegerField answerTime = new IntegerField("Cevap Süresi (saniye)");
        answerTime.setValue(30);
        answerTime.setMin(10);
        answerTime.setMax(120);
        answerTime.setWidthFull();
        answerTime.setHelperText("Her soru için");

        twoColumns.add(maxPlayers, answerTime);

        // Butonlar
        HorizontalLayout buttons = new HorizontalLayout();
        buttons.setWidthFull();
        buttons.setJustifyContentMode(JustifyContentMode.CENTER);
        buttons.setSpacing(String.valueOf(20));

        Button backButton = new Button("← ANA EKRANA DÖN");
        backButton.addClassName("back-btn");
        backButton.setWidth("200px");
        backButton.addClickListener(e -> UI.getCurrent().navigate(""));

        Button createButton = new Button("BAŞLA");
        createButton.addClassName("create-room-btn");
        createButton.setWidth("260px");
        createButton.setIcon(VaadinIcon.PLAY.create());

        buttons.add(backButton, createButton);

        // Panel'e ekle
        panel.add(title, roomName, password, twoColumns, buttons);
        add(panel);

        // Buton aksiyonu
        createButton.addClickListener(e -> {
            if (roomName.isEmpty()) {
                Notification.show("❌ Oda ismi boş olamaz!", 3000, Notification.Position.MIDDLE);
                roomName.focus();
                return;
            }
            Notification.show("✅ Oda oluşturuluyor: " + roomName.getValue(), 2500, Notification.Position.TOP_CENTER);
            // Burada oda oluşturma logic'i gelecek
        });
    }
}
