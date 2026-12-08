package com.example;

// import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.DialogPane;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class ScoreboardController {
    Scoreboard sb = new Scoreboard();
    @FXML
    private TextArea board;
    @FXML
    private TextArea lastAction;
    @FXML
    private TextField homeInput;
    @FXML
    private TextField awayInput;
    @FXML
    private ToggleGroup radiobtns;
    @FXML
    private ImageView awayImg;
    @FXML
    private ImageView homeImg;

    @FXML
    void clearScore(ActionEvent event) {
        if(sb.checkteamsSet() == false){
            Alert setTeamsAlert = new Alert(Alert.AlertType.ERROR);
            setTeamsAlert.setTitle("Set Teams Error");
            setTeamsAlert.setHeaderText("Set the Teams");
            setTeamsAlert.setContentText(("Type both team names and push SET TEAMS button."));

            DialogPane dialogpane = setTeamsAlert.getDialogPane();
            dialogpane.setPrefWidth(450);
            dialogpane.setPrefHeight(150);
            dialogpane.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
            dialogpane.getStyleClass().add("alert");
            setTeamsAlert.showAndWait();
            return;
        }
        sb.clearGame();
        lastAction.setText("");
        board.setText(sb.getHomeScore()+ "-" + sb.getAwayScore());
    }

    @FXML
    void lastActionButton(ActionEvent event) {
        if(sb.checkteamsSet() == false){
            Alert setTeamsAlert = new Alert(Alert.AlertType.ERROR);
            setTeamsAlert.setTitle("Set Teams Error");
            setTeamsAlert.setHeaderText("Set the Teams");
            setTeamsAlert.setContentText(("Type both team names and push SET TEAMS button."));

            DialogPane dialogpane = setTeamsAlert.getDialogPane();
            dialogpane.setPrefWidth(450);
            dialogpane.setPrefHeight(150);
            dialogpane.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
            dialogpane.getStyleClass().add("alert");
            setTeamsAlert.showAndWait();
            return;
        }
        lastAction.setText(sb.getLastActionDescription());
    }

    @FXML
    void pickAway(ActionEvent event) {
        sb.setaway();
    }

    @FXML
    void pickHome(ActionEvent event) {
        sb.sethome();
    }

    @FXML
    void setTeamsButton(ActionEvent event) {
        String homestr = homeInput.getText();
        String awaystr = awayInput.getText();
        sb.setTeamNames(homestr,awaystr);
        lastAction.setText("");
        board.setText("");
        if(sb.isAggies(homestr)){
            Image aggiesHome = new Image(getClass().getResourceAsStream("aggies.png"));
            homeImg.setImage(aggiesHome);
        }
        else if(sb.isLonghorns(homestr)){
            Image tuHome = new Image(getClass().getResourceAsStream("tu.png"));
            homeImg.setImage(tuHome);
        }
        else{
            Image defaultHome = new Image(getClass().getResourceAsStream("iconDefault.png"));
            homeImg.setImage(defaultHome);
        }

        if(sb.isAggies(awaystr)){
            Image aggiesAway = new Image(getClass().getResourceAsStream("aggies.png"));
            awayImg.setImage(aggiesAway);
        }
        else if(sb.isLonghorns(awaystr)){
            Image tuAway = new Image(getClass().getResourceAsStream("tu.png"));
            awayImg.setImage(tuAway);
        }
        else{
            Image defaultAway = new Image(getClass().getResourceAsStream("iconDefault.png"));
            awayImg.setImage(defaultAway);
        }
    }

    @FXML
    void sixpoints(ActionEvent event) {
        if(sb.checkteamsSet() == false){
            Alert setTeamsAlert = new Alert(Alert.AlertType.ERROR);
            setTeamsAlert.setTitle("Set Teams Error");
            setTeamsAlert.setHeaderText("Set the Teams");
            setTeamsAlert.setContentText(("Type both team names and push SET TEAMS button."));

            DialogPane dialogpane = setTeamsAlert.getDialogPane();
            dialogpane.setPrefWidth(450);
            dialogpane.setPrefHeight(150);
            dialogpane.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
            dialogpane.getStyleClass().add("alert");
            setTeamsAlert.showAndWait();
            return;
        }

        sb.points(6);
        board.setText(sb.getHomeScore()+ "-" + sb.getAwayScore());
    }

    @FXML
    void threepoints(ActionEvent event) {
        if(sb.checkteamsSet() == false){
            Alert setTeamsAlert = new Alert(Alert.AlertType.ERROR);
            setTeamsAlert.setTitle("Set Teams Error");
            setTeamsAlert.setHeaderText("Set the Teams");
            setTeamsAlert.setContentText(("Type both team names and push SET TEAMS button."));

            DialogPane dialogpane = setTeamsAlert.getDialogPane();
            dialogpane.setPrefWidth(450);
            dialogpane.setPrefHeight(150);
            dialogpane.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
            dialogpane.getStyleClass().add("alert");
            setTeamsAlert.showAndWait();
            return;
        }

        sb.points(3);
        board.setText(sb.getHomeScore()+ "-" + sb.getAwayScore());
    }

    @FXML
    void twopoints(ActionEvent event) {
        if(sb.checkteamsSet() == false){
            Alert setTeamsAlert = new Alert(Alert.AlertType.ERROR);
            setTeamsAlert.setTitle("Set Teams Error");
            setTeamsAlert.setHeaderText("Set the Teams");
            setTeamsAlert.setContentText(("Type both team names and push SET TEAMS button."));

            DialogPane dialogpane = setTeamsAlert.getDialogPane();
            dialogpane.setPrefWidth(450);
            dialogpane.setPrefHeight(150);
            dialogpane.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
            dialogpane.getStyleClass().add("alert");
            setTeamsAlert.showAndWait();
            return;
        }

        sb.points(2);
        board.setText(sb.getHomeScore()+ "-" + sb.getAwayScore());
    }

    @FXML
    void onepoint(ActionEvent event) {
        if(sb.checkteamsSet() == false){
            Alert setTeamsAlert = new Alert(Alert.AlertType.ERROR);
            setTeamsAlert.setTitle("Set Teams Error");
            setTeamsAlert.setHeaderText("Set the Teams");
            setTeamsAlert.setContentText(("Type both team names and push SET TEAMS button."));

            DialogPane dialogpane = setTeamsAlert.getDialogPane();
            dialogpane.setPrefWidth(450);
            dialogpane.setPrefHeight(150);
            dialogpane.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
            dialogpane.getStyleClass().add("alert");
            setTeamsAlert.showAndWait();
            return;
        }

        sb.points(1);
        board.setText(sb.getHomeScore()+ "-" + sb.getAwayScore());
    }


    @FXML
    void undolast(ActionEvent event) {
        if(sb.checkteamsSet() == false){
            Alert setTeamsAlert = new Alert(Alert.AlertType.ERROR);
            setTeamsAlert.setTitle("Set Teams Error");
            setTeamsAlert.setHeaderText("Set the Teams");
            setTeamsAlert.setContentText(("Type both team names and push SET TEAMS button."));

            DialogPane dialogpane = setTeamsAlert.getDialogPane();
            dialogpane.setPrefWidth(450);
            dialogpane.setPrefHeight(150);
            dialogpane.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
            dialogpane.getStyleClass().add("alert");
            setTeamsAlert.showAndWait();
            return;
        }
        sb.undoLast();
        board.setText(sb.getHomeScore()+ "-" + sb.getAwayScore());
    }
}
