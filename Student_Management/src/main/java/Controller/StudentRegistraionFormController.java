package Controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class StudentRegistraionFormController implements Initializable {

    @FXML
    private ComboBox<String> Coursescombobox;
    ObservableList<String>list= FXCollections.observableArrayList("Computer Science","Cyber Security","Software Engineering");

    @FXML
    private Button btnReset;

    @FXML
    private Button btnSubmit;

    @FXML
    private Button btnViewDetails;

    @FXML
    private ToggleGroup gendergroup;

    @FXML
    private RadioButton radiobtnFemale;

    @FXML
    private RadioButton radiobtnMale;

    @FXML
    private TextField txtEmail;

    @FXML
    private TextField txtFullName;

    @FXML
    void btnResetOnAction(ActionEvent event) {
        txtFullName.clear();
        txtEmail.clear();
        gendergroup.selectToggle(null);
        Coursescombobox.getSelectionModel().clearSelection();
    }

    @FXML
    void btnSubmitOnAction(ActionEvent event) {
        String FullName=txtFullName.getText();
        String Email=txtEmail.getText();
        String Gender=(gendergroup.getSelectedToggle()!=null)?((RadioButton)gendergroup.getSelectedToggle()).getText():"";
        String courses=Coursescombobox.getValue();

        if (FullName.isEmpty()||Email.isEmpty()||Gender.isEmpty()||courses == null){
            Alert alert=new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Validation Error");
            alert.setContentText("Please fill in all fields before submitting");
            alert.showAndWait();
            return;
        }
        System.out.println("Full Name : "+FullName);
        System.out.println("Email : "+Email);
        System.out.println("Gender : "+Gender);
        System.out.println("Courses : "+courses);

        Alert alert=new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Student Registered Successfully");
        alert.setContentText(FullName + "has been Registered");
        alert.showAndWait();
    }

    Stage stage=new Stage();

    @FXML
    void btnViewDetailsOnAction(ActionEvent event) {

        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/students_summary_form.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Coursescombobox.setItems(list);
    }
}
