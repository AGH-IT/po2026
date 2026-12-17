package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class SamochodController implements SamochodListener {
    @FXML private ComboBox<Samochod> carComboBox;
    @FXML private Button startButton;
    @FXML private Button stopButton;
    @FXML private Button gearUpButton;
    @FXML private Button gearDownButton;
    @FXML private Button accelerateButton;
    @FXML private Button decelerateButton;
    @FXML private Button pressClutchButton;
    @FXML private Button releaseClutchButton;

    @FXML private TextField modelTextField;
    @FXML private TextField registrationNumberTextField;
    @FXML private TextField weightTextField;
    @FXML private TextField speedTextField;
    @FXML private TextField rpmTextField;
    @FXML private TextField gearTextField;
    @FXML private TextField clutchStateTextField;

    @FXML private Pane mapPane;
    @FXML private ImageView carImageView;

    private final ObservableList<Samochod> samochody = FXCollections.observableArrayList();
    private Samochod car;

    @FXML
    public void initialize() {
        Sprzeglo s1 = new Sprzeglo("VW", "3GD");
        Samochod car1 = new Samochod("Audi RS4", "KR 12345", 1750,
                new Silnik("VW", "V8", 9000),
                new SkrzyniaBiegow("VW", "DSG", 7, s1),
                new Pozycja(20, 20), s1);

        Sprzeglo s2 = new Sprzeglo("Sachs", "S2");
        Samochod car2 = new Samochod("Fiat 500", "KR 67890", 980,
                new Silnik("Fiat", "1.2", 6500),
                new SkrzyniaBiegow("Fiat", "Manual", 5, s2),
                new Pozycja(100, 100), s2);

        samochody.addAll(car1, car2);
        carComboBox.setItems(samochody);
        carComboBox.setOnAction(event -> ustawAktywny(carComboBox.getSelectionModel().getSelectedItem()));
        carComboBox.getSelectionModel().selectFirst();
        ustawAktywny(carComboBox.getSelectionModel().getSelectedItem());

        mapPane.setOnMouseClicked(event -> {
            if (car != null) {
                car.jedzDo(new Pozycja(event.getX(), event.getY()));
            }
        });
    }

    private void ustawAktywny(Samochod nowy) {
        if (car != null) car.removeListener(this);
        car = nowy;
        if (car != null) car.addListener(this);
        refresh();
    }

    @Override
    public void update() {
        Platform.runLater(this::refresh);
    }

    private void pokazBlad(String wiadomosc) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }

    @FXML private void onStartButton() { if (car != null) car.wlacz(); }
    @FXML private void onStopButton() { if (car != null) car.wylacz(); }
    @FXML private void onPressClutch() { if (car != null) car.wcisnijSprzeglo(); }
    @FXML private void onReleaseClutch() { if (car != null) car.zwolnijSprzeglo(); }
    @FXML private void onAccelerate() { if (car != null) car.dodajGazu(); }
    @FXML private void onDecelerate() { if (car != null) car.ujmijGazu(); }

    @FXML
    private void onGearUp() {
        if (car == null) return;
        try {
            car.zwiekszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
    }

    @FXML
    private void onGearDown() {
        if (car == null) return;
        try {
            car.zmniejszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
    }

    private void refresh() {
        if (car == null) return;
        modelTextField.setText(car.getModel());
        registrationNumberTextField.setText(car.getNrRejestracyjny());
        weightTextField.setText(String.valueOf(car.getWaga()));
        speedTextField.setText(String.format("%.1f", car.getPredkosc()));
        rpmTextField.setText(String.valueOf(car.getSilnik().getObroty()));
        gearTextField.setText(String.valueOf(car.getSkrzynia().getAktualnyBieg()));
        clutchStateTextField.setText(car.getSprzeglo().isWcisniete() ? "Wciśnięte" : "Zwolnione");

        carImageView.setTranslateX(car.getPozycja().getX());
        carImageView.setTranslateY(car.getPozycja().getY());
    }
}