package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class DodajSamochodController {
    @FXML private TextField modelTextField;
    @FXML private TextField registrationTextField;
    @FXML private TextField weightTextField;
    @FXML private ComboBox<RodzajSilnika> engineComboBox;
    @FXML private ComboBox<Integer> gearsComboBox;

    private SamochodController glownyKontroler;

    @FXML
    public void initialize() {
        engineComboBox.getItems().addAll(RodzajSilnika.values());
        engineComboBox.getSelectionModel().selectFirst();
        gearsComboBox.getItems().addAll(4, 5, 6);
        gearsComboBox.getSelectionModel().select(Integer.valueOf(5));
    }

    public void setGlownyKontroler(SamochodController glownyKontroler) {
        this.glownyKontroler=glownyKontroler;
    }

    @FXML
    private void onZatwierdz() {
        String model=modelTextField.getText().trim();
        String rejestracja=registrationTextField.getText().trim();

        if(model.isEmpty()) {
            pokazBlad("Model nie może być pusty.");
            return;
        }
        if(rejestracja.isEmpty()) {
            pokazBlad("Numer rejestracyjny nie może być pusty.");
            return;
        }
        if(glownyKontroler.czyRejestracjaZajeta(rejestracja)) {
            pokazBlad("Samochód o numerze "+rejestracja+" już istnieje.");
            return;
        }

        double waga;
        try {
            waga=Double.parseDouble(weightTextField.getText().trim().replace(',', '.'));
        } catch(NumberFormatException e) {
            pokazBlad("Waga musi być liczbą, np. 1200.");
            return;
        }
        if(waga<=0) {
            pokazBlad("Waga musi być większa od zera.");
            return;
        }

        Silnik silnik=engineComboBox.getValue().utworzSilnik();
        Sprzeglo sprzeglo=new Sprzeglo("Standard", "S1", 600, 7);
        SkrzyniaBiegow skrzynia=new SkrzyniaBiegow("Standard", "M"+gearsComboBox.getValue(), gearsComboBox.getValue(), 2500, 40, sprzeglo);
        Samochod nowy=new Samochod(model, rejestracja, waga, silnik, skrzynia, new Pozycja(0, 0));

        glownyKontroler.dodajSamochod(nowy);
        zamknij();
    }

    @FXML
    private void onAnuluj() {
        zamknij();
    }

    private void zamknij() {
        Stage stage=(Stage) modelTextField.getScene().getWindow();
        stage.close();
    }

    private void pokazBlad(String wiadomosc) {
        Alert alert=new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błędne dane");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }
}
