package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class SamochodController {

    @FXML private TextField modelTextField;
    @FXML private TextField registrationTextField;
    @FXML private TextField carWeightTextField;
    @FXML private TextField speedTextField;
    @FXML private TextField carStateTextField;
    @FXML private Button startButton;
    @FXML private Button stopButton;

    @FXML private TextField gearboxNameTextField;
    @FXML private TextField gearboxPriceTextField;
    @FXML private TextField gearboxWeightTextField;
    @FXML private TextField gearTextField;
    @FXML private Button gearUpButton;
    @FXML private Button gearDownButton;

    @FXML private TextField engineNameTextField;
    @FXML private TextField enginePriceTextField;
    @FXML private TextField engineWeightTextField;
    @FXML private TextField rpmTextField;
    @FXML private Button increaseRpmButton;
    @FXML private Button decreaseRpmButton;

    @FXML private TextField clutchNameTextField;
    @FXML private TextField clutchPriceTextField;
    @FXML private TextField clutchWeightTextField;
    @FXML private TextField clutchStateTextField;
    @FXML private Button pressClutchButton;
    @FXML private Button releaseClutchButton;

    @FXML private ComboBox<Samochód> carComboBox;
    @FXML private Button addCarButton;
    @FXML private Button removeCarButton;
    @FXML private Pane mapPane;
    @FXML private ImageView carImageView;
    @FXML private Label carMapLabel;

    @FXML private Button driveButton;

    private Silnik silnik = new Silnik("kkk", "2.0 tdi", 120, 4500, 6500);
    private Sprzęgło sprzeglo = new Sprzęgło("kkk", "jednotarczowe", 12, 800);
    private SkrzyniaBiegów skrzynia = new SkrzyniaBiegów("kkk", "Manual 69", 45, 2500, 5, sprzeglo);
    private Samochód samochod = new Samochód(silnik, skrzynia, new Pozycja(0, 0), "KR 12345", "Fiat 56", 200);

    private final ObservableList<Samochód> samochody = FXCollections.observableArrayList();

    @FXML
    private void onDriveButton() {
        if (samochod == null) return;
        if (!samochod.isWlaczony() || samochod.getAktPredkosc() == 0) {
            pokazBlad("Wlacz samochód, wrzuć bieg i dodaj gazu, żeby ruszyć!");
            return;
        }

        Pozycja cel = new Pozycja(300, 200);
        for (int i = 0; i < 3; i++) {
            samochod.jedzDo(cel);
        }
        refresh();
    }

    @FXML
    private void onRemoveCarButton() {
        if (samochod == null) return;
        samochody.remove(samochod);
        if (!samochody.isEmpty()) {
            carComboBox.getSelectionModel().selectFirst();
            samochod = carComboBox.getSelectionModel().getSelectedItem();
        } else {
            samochod = null;
        }
        refresh();
    }

    @FXML
    public void initialize() {
        samochody.add(samochod);

        Silnik silnik2 = new Silnik("vag", "1.9 tdi", 140, 5000, 5000);
        Sprzęgło sprzeglo2 = new Sprzęgło("sachs", "dwumasowe", 16, 1500);
        SkrzyniaBiegów skrzynia2 = new SkrzyniaBiegów("ZF", "Manual 6", 55, 4000, 6, sprzeglo2);
        Samochód auto2 = new Samochód(silnik2, skrzynia2, new Pozycja(120, 80), "KR 67890", "Audi A4", 220);
        samochody.add(auto2);

        carComboBox.setItems(samochody);

        carComboBox.setOnAction(event -> {
            Samochód wybrany = carComboBox.getSelectionModel().getSelectedItem();
            if (wybrany != null) {
                samochod = wybrany;
                refresh();
            }
        });

        carComboBox.getSelectionModel().selectFirst();
        refresh();
    }

    @FXML
    private void onStartButton() {
        if (samochod == null) return;
        samochod.wlacz();
        refresh();
    }

    @FXML
    private void onStopButton() {
        if (samochod == null) return;
        samochod.wylacz();
        refresh();
    }

    @FXML
    private void onGearUpButton() {
        if (samochod == null) return;
        try {
            samochod.getSkrzynia().zwiekszBieg();
            System.out.println("Bieg w górę: " + samochod.getSkrzynia().getAktBieg());
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
        refresh();
    }

    @FXML
    private void onGearDownButton() {
        if (samochod == null) return;
        try {
            samochod.getSkrzynia().zmniejszBieg();
            System.out.println("Bieg w dół: " + samochod.getSkrzynia().getAktBieg());
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
        refresh();
    }

    @FXML
    private void onIncreaseRpmButton() {
        if (samochod == null) return;
        samochod.getSilnik().zwiekszObroty();
        refresh();
    }

    @FXML
    private void onDecreaseRpmButton() {
        if (samochod == null) return;
        samochod.getSilnik().zmniejszObroty();
        refresh();
    }

    @FXML
    private void onPressClutchButton() {
        if (samochod == null) return;
        samochod.getSkrzynia().getSprzeglo().wcisnij();
        refresh();
    }

    @FXML
    private void onReleaseClutchButton() {
        if (samochod == null) return;
        samochod.getSkrzynia().getSprzeglo().zwolnij();
        refresh();
    }

    private void refresh() {
        if (samochod == null) {
            TextField[] pola = {
                    modelTextField, registrationTextField, carWeightTextField, speedTextField, carStateTextField,
                    gearboxNameTextField, gearboxPriceTextField, gearboxWeightTextField, gearTextField,
                    engineNameTextField, enginePriceTextField, engineWeightTextField, rpmTextField,
                    clutchNameTextField, clutchPriceTextField, clutchWeightTextField, clutchStateTextField
            };
            for (TextField pole : pola) {
                pole.clear();
            }
            carMapLabel.setText("");
            carImageView.setVisible(false);
            return;
        }

        // Samochód
        modelTextField.setText(samochod.getModel());
        registrationTextField.setText(samochod.getNrRejest());
        carWeightTextField.setText(String.valueOf(samochod.getWaga()));
        speedTextField.setText(String.valueOf(samochod.getAktPredkosc()));
        carStateTextField.setText(samochod.isWlaczony() ? "Włączony" : "Wyłączony");

        // Skrzynia biegów
        SkrzyniaBiegów sb = samochod.getSkrzynia();
        gearboxNameTextField.setText(sb.getModel());
        gearboxPriceTextField.setText(String.valueOf(sb.getCena()));
        gearboxWeightTextField.setText(String.valueOf(sb.getWaga()));
        gearTextField.setText(String.valueOf(sb.getAktBieg()));

        // Silnik
        Silnik s = samochod.getSilnik();
        engineNameTextField.setText(s.getModel());
        enginePriceTextField.setText(String.valueOf(s.getCena()));
        engineWeightTextField.setText(String.valueOf(s.getWaga()));
        rpmTextField.setText(String.valueOf(s.getObroty()));

        // Sprzęgło
        Sprzęgło sp = sb.getSprzeglo();
        clutchNameTextField.setText(sp.getModel());
        clutchPriceTextField.setText(String.valueOf(sp.getCena()));
        clutchWeightTextField.setText(String.valueOf(sp.getWaga()));
        clutchStateTextField.setText(sp.czysprzeglo() ? "Wciśnięte" : "Zwolnione");

        // Pozycja na mapie
        double x = samochod.getAktualnaPozycja().getX();
        double y = samochod.getAktualnaPozycja().getY();
        carImageView.setTranslateX(x);
        carImageView.setTranslateY(y);
        carMapLabel.setTranslateX(x);
        carMapLabel.setTranslateY(y);
        carMapLabel.setText(samochod.getModel());
    }

    private void pokazBlad(String wiadomosc) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }
}