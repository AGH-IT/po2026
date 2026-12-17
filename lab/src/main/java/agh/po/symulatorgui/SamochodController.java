package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;

public class SamochodController implements SamochodListener {
    @FXML private ComboBox<Samochod> carComboBox;
    @FXML private Button addCarButton;
    @FXML private Button removeCarButton;

    @FXML private TextField modelTextField;
    @FXML private TextField registrationTextField;
    @FXML private TextField weightTextField;
    @FXML private TextField speedTextField;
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
    @FXML private Button gasUpButton;
    @FXML private Button gasDownButton;

    @FXML private TextField clutchNameTextField;
    @FXML private TextField clutchPriceTextField;
    @FXML private TextField clutchWeightTextField;
    @FXML private TextField clutchStateTextField;
    @FXML private Button clutchPressButton;
    @FXML private Button clutchReleaseButton;

    @FXML private Pane mapPane;
    @FXML private ImageView carImageView;

    private ObservableList<Samochod> samochody=FXCollections.observableArrayList();
    private Samochod samochod;

    @FXML
    public void initialize() {
        carImageView.setTranslateX(0);
        carImageView.setTranslateY(0);

        Sprzeglo sprzeglo1=new Sprzeglo("Sachs", "S100", 800, 8);
        samochody.add(new Samochod("Toyota Corolla", "KR 12345", 1300,
                new Silnik("Toyota", "1.8 VVT-i", 6500, 9000, 130),
                new SkrzyniaBiegow("Aisin", "M6", 6, 3000, 45, sprzeglo1),
                new Pozycja(0, 0)));
        Sprzeglo sprzeglo2=new Sprzeglo("Valeo", "V20", 500, 6);
        samochody.add(new Samochod("Fiat Panda", "KRA 7788", 950,
                new Silnik("Fiat", "1.2 Fire", 6000, 5000, 90),
                new SkrzyniaBiegow("Fiat", "C514", 5, 2000, 35, sprzeglo2),
                new Pozycja(100, 50)));
        Sprzeglo sprzeglo3=new Sprzeglo("LuK", "L300", 1200, 9);
        samochody.add(new Samochod("BMW 330i", "BI 555XX", 1550,
                new Silnik("BMW", "B48 2.0T", 7000, 20000, 150),
                new SkrzyniaBiegow("ZF", "S6-53", 6, 6000, 50, sprzeglo3),
                new Pozycja(200, 150)));

        carComboBox.setItems(samochody);
        carComboBox.valueProperty().addListener((obs, stary, nowy) -> ustawSamochod(nowy));
        carComboBox.getSelectionModel().selectFirst();
        ustawSamochod(carComboBox.getValue());

        mapPane.setOnMouseClicked(event -> {
            if(samochod!=null) {
                double x=event.getX()-carImageView.getLayoutX()-carImageView.getBoundsInLocal().getWidth()/2;
                double y=event.getY()-carImageView.getLayoutY()-carImageView.getBoundsInLocal().getHeight()/2;
                samochod.jedzDo(x, y);
            }
        });
    }

    private void ustawSamochod(Samochod nowy) {
        if(samochod!=null) {
            samochod.usunListener(this);
        }
        samochod=nowy;
        if(samochod!=null) {
            samochod.dodajListener(this);
        }
        refresh();
    }

    @Override
    public void update() {
        Platform.runLater(() -> refresh());
    }

    @FXML
    private void onWlacz() {
        if(samochod!=null) {
            samochod.wlacz();
        }
    }

    @FXML
    private void onWylacz() {
        if(samochod!=null) {
            samochod.wylacz();
        }
    }

    @FXML
    private void onZwiekszBieg() {
        if(samochod==null) {
            return;
        }
        try {
            samochod.zwiekszBieg();
        } catch(Exception e) {
            pokazBlad(e.getMessage());
        }
    }

    @FXML
    private void onZmniejszBieg() {
        if(samochod==null) {
            return;
        }
        try {
            samochod.zmniejszBieg();
        } catch(Exception e) {
            pokazBlad(e.getMessage());
        }
    }

    @FXML
    private void onDodajGazu() {
        if(samochod!=null) {
            samochod.zwiekszObroty();
        }
    }

    @FXML
    private void onUjmijGazu() {
        if(samochod!=null) {
            samochod.zmniejszObroty();
        }
    }

    @FXML
    private void onWcisnijSprzeglo() {
        if(samochod!=null) {
            samochod.wcisnijSprzeglo();
        }
    }

    @FXML
    private void onZwolnijSprzeglo() {
        if(samochod!=null) {
            samochod.zwolnijSprzeglo();
        }
    }

    @FXML
    private void onDodajNowy() {
        try {
            FXMLLoader loader=new FXMLLoader(SamochodApp.class.getResource("dodaj-samochod-view.fxml"));
            Parent root=loader.load();
            DodajSamochodController kontroler=loader.getController();
            kontroler.setGlownyKontroler(this);
            Stage stage=new Stage();
            stage.setTitle("Dodaj samochód");
            stage.setScene(new Scene(root));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.show();
        } catch(IOException e) {
            pokazBlad("Nie udało się otworzyć okna: "+e.getMessage());
        }
    }

    @FXML
    private void onUsun() {
        Samochod wybrany=carComboBox.getValue();
        if(wybrany==null) {
            return;
        }
        samochody.remove(wybrany);
        if(samochody.isEmpty()) {
            carComboBox.setValue(null);
            ustawSamochod(null);
        } else {
            carComboBox.getSelectionModel().selectFirst();
            ustawSamochod(carComboBox.getValue());
        }
    }

    @FXML
    private void onZamknij() {
        Platform.exit();
    }

    public boolean czyRejestracjaZajeta(String rejestracja) {
        for(Samochod s : samochody) {
            if(s.getNrRejestracyjny().equalsIgnoreCase(rejestracja)) {
                return true;
            }
        }
        return false;
    }

    public void dodajSamochod(Samochod nowy) {
        samochody.add(nowy);
        carComboBox.getSelectionModel().select(nowy);
        ustawSamochod(nowy);
    }

    private void refresh() {
        if(samochod==null) {
            modelTextField.setText("");
            registrationTextField.setText("");
            weightTextField.setText("");
            speedTextField.setText("");
            gearTextField.setText("");
            rpmTextField.setText("");
            clutchStateTextField.setText("");
            pokazKomponent(null, gearboxNameTextField, gearboxPriceTextField, gearboxWeightTextField);
            pokazKomponent(null, engineNameTextField, enginePriceTextField, engineWeightTextField);
            pokazKomponent(null, clutchNameTextField, clutchPriceTextField, clutchWeightTextField);
            carImageView.setVisible(false);
            return;
        }
        modelTextField.setText(samochod.getModel());
        registrationTextField.setText(samochod.getNrRejestracyjny());
        weightTextField.setText(String.valueOf(samochod.getWaga()));
        speedTextField.setText(samochod.getPredkosc()+" km/h");
        gearTextField.setText(String.valueOf(samochod.getSkrzynia().getAktualnyBieg()));
        rpmTextField.setText(String.valueOf(samochod.getSilnik().getObroty()));
        if(samochod.getSprzeglo().getStanSprzegla()) {
            clutchStateTextField.setText("wciśnięte");
        } else {
            clutchStateTextField.setText("zwolnione");
        }
        pokazKomponent(samochod.getSkrzynia(), gearboxNameTextField, gearboxPriceTextField, gearboxWeightTextField);
        pokazKomponent(samochod.getSilnik(), engineNameTextField, enginePriceTextField, engineWeightTextField);
        pokazKomponent(samochod.getSprzeglo(), clutchNameTextField, clutchPriceTextField, clutchWeightTextField);

        carImageView.setVisible(true);
        carImageView.setTranslateX(samochod.getPozycja().getX());
        carImageView.setTranslateY(samochod.getPozycja().getY());
    }

    private void pokazKomponent(Komponent k, TextField nazwa, TextField cena, TextField waga) {
        if(k==null) {
            nazwa.setText("");
            cena.setText("");
            waga.setText("");
        } else {
            nazwa.setText(k.getNazwa());
            cena.setText(String.valueOf(k.getCena()));
            waga.setText(String.valueOf(k.getWaga()));
        }
    }

    private void pokazBlad(String wiadomosc) {
        Alert alert=new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }
}
