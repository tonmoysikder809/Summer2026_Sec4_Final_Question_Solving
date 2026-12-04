package cse213.finalexam_2311978_3;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDate;

public class DataCreationViewController2311978
{
    @javafx.fxml.FXML
    private TextField userIdTF;
    @javafx.fxml.FXML
    private ComboBox<String> userTypeComboBox;
    @javafx.fxml.FXML
    private CheckBox isEmployeeCheckBox;
    @javafx.fxml.FXML
    private TextField userNameTF;
    @javafx.fxml.FXML
    private DatePicker dateOfBirthDatePicker;
    @javafx.fxml.FXML
    private DatePicker dateOfExpiryDatePicker;
    @javafx.fxml.FXML
    private ComboBox<String> bloodGroupComboBox;
    @javafx.fxml.FXML
    private Label dummyLabelNOTtoUse;

    @javafx.fxml.FXML
    public void initialize() {

        userTypeComboBox.getItems().addAll("Student", "Faculty", "NonFaculty", "Trustee");
        bloodGroupComboBox.getItems().addAll("A+", "B+", "O+", "A-", "B-", "O-", "AB+", "AB-");
    }

    @javafx.fxml.FXML
    public void validateAndAddButtonOnAction(ActionEvent actionEvent) {
        //String userId, String name, String bloodGroup, String userType, LocalDate dateOfBirth, LocalDate dateOfExpiry, boolean isEmployee
        IUBSmartCard card = new IUBSmartCard(
                userIdTF.getText(),
                userNameTF.getText(),
                bloodGroupComboBox.getValue(),
                userTypeComboBox.getValue(),
                dateOfBirthDatePicker.getValue(),
                dateOfExpiryDatePicker.getValue(),
                isEmployeeCheckBox.isSelected()
        );

        if ((card.getUserType().equals("Student") || card.getUserType().equals("Trustee")) && card.isEmployee()) {
            showAlert("Student/Trustee Can't Be An Employee.");
            return;
        }

        if (card.getDateOfExpiry() == null || card.getDateOfExpiry().isBefore(LocalDate.now())) {
            showAlert("Date of Expiry Field Can't Be Empty or A Previous Date.");
            return;
        }

        File f = new File("IUBSmartCard.Bin");
        try {
            FileOutputStream fos;
            ObjectOutputStream oos;
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(card);
            oos.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void goToDataProcessingViewButtonOnAction(ActionEvent actionEvent) {

        try {
            FXMLLoader myFxmlLoader = new FXMLLoader(MainApplication.class.getResource("DataProcessingView2311978.fxml"));
            Scene nextScene = new Scene(myFxmlLoader.load());
            Stage nextStage =  new Stage();
            nextStage.setTitle("Data Processing View");
            nextStage.setScene(nextScene);
            nextStage.show();
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    public void showAlert(String message) {
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setTitle("Validation Error");
        a.setContentText(message);
        a.showAndWait();
    }
}