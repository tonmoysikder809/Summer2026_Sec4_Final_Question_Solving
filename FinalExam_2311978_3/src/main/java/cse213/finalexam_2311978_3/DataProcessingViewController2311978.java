package cse213.finalexam_2311978_3;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.time.LocalDate;

public class DataProcessingViewController2311978
{
    @javafx.fxml.FXML
    private TableColumn<IUBSmartCard, String> nameTableCol;
    @javafx.fxml.FXML
    private ComboBox<String> filteredUserTypeComboBox;
    @javafx.fxml.FXML
    private TableColumn<IUBSmartCard, String> userTypeTableCol;
    @javafx.fxml.FXML
    private TableColumn<IUBSmartCard, LocalDate> dateOfBirthTableCol;
    @javafx.fxml.FXML
    private TableColumn<IUBSmartCard, String> userIdTableCol;
    @javafx.fxml.FXML
    private TableColumn<IUBSmartCard, String> bloodGroupTableCol;
    @javafx.fxml.FXML
    private TableView<IUBSmartCard> tableView;
    @javafx.fxml.FXML
    private ComboBox<String> filteredBloodGroupComboBox;
    @javafx.fxml.FXML
    private Label DummyLabelNOTtoUse;
    @javafx.fxml.FXML
    private TableColumn<IUBSmartCard, Boolean> isEmployeeTableCol;
    @javafx.fxml.FXML
    private TableColumn<IUBSmartCard, LocalDate> dateOfExpiryTableCol;

    @javafx.fxml.FXML
    public void initialize() {
        filteredBloodGroupComboBox.getItems().addAll("A+", "B+", "O+", "A-", "B-", "O-", "AB+", "AB-");
        filteredUserTypeComboBox.getItems().addAll("Student", "Faculty", "NonFaculty", "Trustee");

        nameTableCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        userTypeTableCol.setCellValueFactory(new PropertyValueFactory<>("userType"));
        dateOfBirthTableCol.setCellValueFactory(new PropertyValueFactory<>("dateOfBirth"));
        userIdTableCol.setCellValueFactory(new PropertyValueFactory<>("userId"));
        bloodGroupTableCol.setCellValueFactory(new PropertyValueFactory<>("bloodGroup"));
        isEmployeeTableCol.setCellValueFactory(new PropertyValueFactory<>("employee"));
        dateOfExpiryTableCol.setCellValueFactory(new PropertyValueFactory<>("dateOfExpiry"));
    }

    @javafx.fxml.FXML
    public void loadTableButtonOnAction(ActionEvent actionEvent) {

        File f = new File("IUBSmartCard.Bin");
        try {
            FileInputStream fis = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fis);
            while (true) {
                try {
                    IUBSmartCard card = (IUBSmartCard) ois.readObject();
                    if (card.getUserType().equals(filteredUserTypeComboBox.getValue()) && card.getBloodGroup().equals(filteredBloodGroupComboBox.getValue())) {
                        tableView.getItems().add(card);
                    }
                } catch (EOFException e) {
                    break;
                }
                ois.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}