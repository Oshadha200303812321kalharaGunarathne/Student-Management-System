package Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

import java.io.IOException;

public class StudentsSummaryFormController {

    @FXML
    private Button btnBackToRegistration;

    @FXML
    private Button btnReload;

    @FXML
    private TableColumn<?, ?> colCourse;

    @FXML
    private TableColumn<?, ?> colEmail;

    @FXML
    private TableColumn<?, ?> colGender;

    @FXML
    private TableColumn<?, ?> coltFullName;

    @FXML
    private TableView<?> tblStudentInfo;

    Stage StudentDetailsStage=new Stage();

    @FXML
    void btnBackToRegistrationOnAction(ActionEvent event) {
        Stage StudentDetailsStage=new Stage();
        try {
            StudentDetailsStage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/student_registration_form.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        StudentDetailsStage.show();
    }

    @FXML
    void btnReloadOnAction(ActionEvent event) {

    }

}
