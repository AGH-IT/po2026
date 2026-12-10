package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class SamochodController {
    @FXML private Button startButton;
    @FXML public Button stopButton;
    @FXML public Button gearUpButton;
    @FXML public Button gearDownButton;
    @FXML public Button accelerateButton;
    @FXML public Button decelerateButton;
    @FXML public Button pressClutchButton;
    @FXML public Button releaseClutchButton;
    @FXML public TextField modelTextField;
    @FXML public TextField registrationNumberTextField;
    @FXML public TextField weightTextField;
    @FXML public TextField speedTextField;
    @FXML public TextField rpmTextField;
    @FXML public TextField gearTextField;
    @FXML public TextField clutchStateTextField;
    @FXML public ImageView carImageView;
    public Samochód car = new Samochód(
            new Silnik("VW", "V8", 9000),
            new SkrzyniaBiegów("VW", "DSG", 7),
            new Pozycja(2.5, 3.2),
            new Sprzęgło("VW", "3GD")
    );
    @FXML public Pane mapPane;
    @FXML
    public void onStarButton(ActionEvent actionEvent) {
        car.wlacz();
    }
    @FXML
    public void onStopButton(ActionEvent actionEvent) {
        car.wylacz();
    }
    @FXML
    public void onPressClutch(ActionEvent actionEvent) {
        car.sprzeglo.wcisnij();
    }
    @FXML
    public void onReleaseClutch(ActionEvent actionEvent) {
        car.sprzeglo.zwolnij();
    }
    @FXML
    public void onGearUp(ActionEvent actionEvent) {
        car.skrzynia.zwiekszBieg(car.sprzeglo);
    }
    @FXML
    public void onGearDown(ActionEvent actionEvent) {
        car.skrzynia.zmniejszBieg(car.sprzeglo);
    }

    public void onAccelerate(ActionEvent actionEvent) {

    }
}
