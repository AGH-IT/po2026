package agh.po.symulatorgui;

import agh.po.symulator.*;
import agh.po.symulator.Samochód;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

import static java.time.zone.ZoneRulesProvider.refresh;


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

    private Silnik silnik = new Silnik("kkk", "2.0 tdi", 120, 4500, 6500);
    private Sprzęgło sprzeglo = new Sprzęgło("kkk", "jednotarczowe", 12, 800);
    private SkrzyniaBiegów skrzynia = new SkrzyniaBiegów("kkk", "Manual 69", 45, 2500, 5, sprzeglo);
    private Samochód samochod = new Samochód(silnik, skrzynia, new Pozycja(0,0), "KR 12345", "Fiat 56", 200);

    @FXML
    private void onStartButton() {
        samochod.wlacz();
        System.out.println("Włączono samochód");
    }

    @FXML
    private void onStopButton() {
        samochod.wylacz();
        System.out.println("Wyłączono samochód");
    }

    @FXML
    private void onGearUpButton() {
        try {
            samochod.getSkrzynia().zwiekszBieg();
            System.out.println("Bieg w górę: " + skrzynia.getAktBieg());
        } catch (Exception e) {
            System.out.println("Błąd zmiany biegu: " + e.getMessage());
        }
    }

    @FXML
    private void onGearDownButton() {
        try {
            samochod.getSkrzynia().zmniejszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
        refresh();
    }

    @FXML
    private void onIncreaseRpmButton() {
        samochod.getSilnik().zwiekszObroty();
        System.out.println("Dodano gazu, obroty: " + samochod.getSilnik().getObroty());
    }

    @FXML
    private void onDecreaseRpmButton() {
        samochod.getSilnik().zmniejszObroty();
        System.out.println("Ujęto gazu, obroty: " + samochod.getSilnik().getObroty());
    }

    @FXML
    private void onPressClutchButton() {
        samochod.getSkrzynia().getSprzeglo().wcisnij();
        System.out.println("Wciśnięto sprzęgło");
    }

    @FXML
    private void onReleaseClutchButton() {
        samochod.getSkrzynia().getSprzeglo().zwolnij();
        System.out.println("Zwolniono sprzęgło");
    }

    private void pokazBlad(String wiadomosc) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }
}
