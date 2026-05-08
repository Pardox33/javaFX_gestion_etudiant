package ma.projet.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.cell.PropertyValueFactory;
import ma.projet.manager.EtudiantM;
import ma.projet.model.Etudiant;

import java.net.URL;
import java.util.ResourceBundle;

public class ControllerEtudiant implements Initializable {

    @FXML
    private TextField nom;

    @FXML
    private TextField prenom;

    @FXML
    private RadioButton female;

    @FXML
    private RadioButton male;

    @FXML
    private ComboBox<String> fili;

    @FXML
    private Button ajout;

    @FXML
    private Button supp;

    @FXML
    private Button modif;

    @FXML
    private TableView<Etudiant> tableView;

    @FXML
    private TableColumn<Etudiant, Integer> id;

    @FXML
    private TableColumn<Etudiant, String> nomL;

    @FXML
    private TableColumn<Etudiant, String> prenomL;

    @FXML
    private TableColumn<Etudiant, String> sexeL;

    @FXML
    private TableColumn<Etudiant, String> filiereL;

    private EtudiantM manager = new EtudiantM();
    private ToggleGroup sexeGroup;

    @Override
    public void initialize(URL url, ResourceBundle rb) {

        sexeGroup = new ToggleGroup();
        female.setToggleGroup(sexeGroup);
        male.setToggleGroup(sexeGroup);

        fili.setItems(FXCollections.observableArrayList(
                "DSI", "RSI", "SEM", "GC", "GM"));
        fili.getSelectionModel().selectFirst();

        id.setCellValueFactory(new PropertyValueFactory<>("id"));
        nomL.setCellValueFactory(new PropertyValueFactory<>("nom"));
        prenomL.setCellValueFactory(new PropertyValueFactory<>("prenom"));
        sexeL.setCellValueFactory(new PropertyValueFactory<>("sexe"));
        filiereL.setCellValueFactory(new PropertyValueFactory<>("filiere"));

        tableView.getSelectionModel().selectedItemProperty()
                .addListener((obs, oldVal, newVal) -> {
                    if (newVal != null) {
                        remplirFormulaire(newVal);
                    }
                });

        chargerDonnees();
    }

    @FXML
    private void handleAjouter() {
        if (!validerFormulaire()) {
            return;
        }

        Etudiant e = new Etudiant(
                nom.getText().trim(),
                prenom.getText().trim(),
                getSexe(),
                fili.getValue());

        if (manager.create(e)) {
            showAlert(Alert.AlertType.INFORMATION, "Succes", "Etudiant ajoute !");
            chargerDonnees();
            viderFormulaire();
        } else {
            showAlert(Alert.AlertType.ERROR, "Erreur", "Echec de l'ajout.");
        }
    }

    @FXML
    private void handleSupprimer() {
        Etudiant selected = tableView.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "Attention",
                    "Selectionnez un etudiant dans la liste.");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "Supprimer " + selected.getNom() + " ?",
                ButtonType.YES, ButtonType.NO);

        confirm.showAndWait().ifPresent(btn -> {
            if (btn == ButtonType.YES) {
                if (manager.delete(selected)) {
                    showAlert(Alert.AlertType.INFORMATION,
                            "Succes", "Etudiant supprime !");
                    chargerDonnees();
                    viderFormulaire();
                } else {
                    showAlert(Alert.AlertType.ERROR,
                            "Erreur", "Echec de la suppression.");
                }
            }
        });
    }

    @FXML
    private void handleModifier() {
        Etudiant selected = tableView.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "Attention",
                    "Selectionnez un etudiant dans la liste.");
            return;
        }

        if (!validerFormulaire()) {
            return;
        }

        selected.setNom(nom.getText().trim());
        selected.setPrenom(prenom.getText().trim());
        selected.setSexe(getSexe());
        selected.setFiliere(fili.getValue());

        if (manager.update(selected)) {
            showAlert(Alert.AlertType.INFORMATION, "Succes", "Etudiant modifie !");
            chargerDonnees();
            viderFormulaire();
        } else {
            showAlert(Alert.AlertType.ERROR, "Erreur", "Echec de la modification.");
        }
    }

    private void chargerDonnees() {
        ObservableList<Etudiant> data = FXCollections.observableArrayList(manager.findAll());
        tableView.setItems(data);
    }

    private void remplirFormulaire(Etudiant e) {
        nom.setText(e.getNom());
        prenom.setText(e.getPrenom());
        fili.setValue(e.getFiliere());
        if ("F".equals(e.getSexe())) {
            female.setSelected(true);
        } else if ("M".equals(e.getSexe())) {
            male.setSelected(true);
        }
    }

    private void viderFormulaire() {
        nom.clear();
        prenom.clear();
        sexeGroup.selectToggle(null);
        fili.getSelectionModel().selectFirst();
    }

    private String getSexe() {
        if (female.isSelected()) {
            return "F";
        }
        if (male.isSelected()) {
            return "M";
        }
        return "";
    }

    private boolean validerFormulaire() {
        if (nom.getText().trim().isEmpty()
                || prenom.getText().trim().isEmpty()
                || sexeGroup.getSelectedToggle() == null) {
            showAlert(Alert.AlertType.WARNING,
                    "Champs manquants", "Remplissez tous les champs !");
            return false;
        }
        return true;
    }

    private void showAlert(Alert.AlertType type, String title, String msg) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}