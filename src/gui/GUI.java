package gui;

import java.util.ArrayList;

import domain.Shift;
import domain.Figure;
import domain.Level;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class GUI {

    private Scene myScene;
    private Pane pContainer;

    private Label lTitle;

    private Label lPlayer1;
    private Label lIdPlayer1;
    private Label lNamePlayer1;
    private Label lNicknamePlayer1;

    private TextField tFIdPlayer1;
    private TextField tFNamePlayer1;
    private TextField tFNicknamePlayer1;

    private Label lPlayer2;
    private Label lIdPlayer2;
    private Label lNamePlayer2;
    private Label lNicknamePlayer2;

    private TextField tFIdPlayer2;
    private TextField tFNamePlayer2;
    private TextField tFNicknamePlayer2;

    private Label lNationality;
    private TextField tFNationality;

    private Label lLevel;
    private ComboBox<Level> cBLevel;

    private Label lAvailableFigures;
    private ComboBox<Figure> cBFigure1;
    private ComboBox<Figure> cBFigure2;
    private ComboBox<Figure> cBFigure3;
    private ComboBox<Figure> cBFigure4;
    private ComboBox<Figure> cBFigure5;
    private ComboBox<Figure> cBFigure6;

    private Label lCurrentPlayer;
    private Label lAttempts;
    private Label lResult;

    private Button bStartGame;
    private Button bReviewAttempt;
    private Button bRestart;

    private TableView<Shift> tVAttempts;
    private ObservableList<Shift> oLAttempts;

    public GUI() {

        setPContainer();

        setTitle();
        setPlayer1Section();
        setPlayer2Section();
        setGameDataSection();
        setFigureSection();
        setGameStatusSection();
        setButtons();
        setTVAttempts();

        setMyScene(pContainer);
    }

    public void start(Stage primaryStage) {

        primaryStage.setTitle("Adivinar Figuras");
        primaryStage.setMinWidth(1050);
        primaryStage.setMinHeight(700);
        primaryStage.setScene(myScene);
        primaryStage.show();
    }

    public void setPContainer() {
        pContainer = new Pane();
    }

    public Pane getPContainer() {
        return pContainer;
    }

    public void setMyScene(Pane pContainer) {
        myScene = new Scene(pContainer);
    }

    public Scene getMyScene() {
        return myScene;
    }

    public void setTitle() {

        lTitle = new Label("Juego: Adivinar Figuras");
        lTitle.setTranslateX(30);
        lTitle.setTranslateY(15);
        lTitle.setPrefSize(250, 25);

        pContainer.getChildren().add(lTitle);
    }

    public void setPlayer1Section() {

        lPlayer1 = new Label("Jugador 1");
        lPlayer1.setTranslateX(30);
        lPlayer1.setTranslateY(60);

        lIdPlayer1 = new Label("Cédula:");
        lIdPlayer1.setTranslateX(30);
        lIdPlayer1.setTranslateY(95);

        tFIdPlayer1 = new TextField();
        tFIdPlayer1.setPrefSize(140, 20);
        tFIdPlayer1.setTranslateX(110);
        tFIdPlayer1.setTranslateY(90);

        lNamePlayer1 = new Label("Nombre:");
        lNamePlayer1.setTranslateX(30);
        lNamePlayer1.setTranslateY(130);

        tFNamePlayer1 = new TextField();
        tFNamePlayer1.setPrefSize(140, 20);
        tFNamePlayer1.setTranslateX(110);
        tFNamePlayer1.setTranslateY(125);

        lNicknamePlayer1 = new Label("Nickname:");
        lNicknamePlayer1.setTranslateX(30);
        lNicknamePlayer1.setTranslateY(165);

        tFNicknamePlayer1 = new TextField();
        tFNicknamePlayer1.setPrefSize(140, 20);
        tFNicknamePlayer1.setTranslateX(110);
        tFNicknamePlayer1.setTranslateY(160);

        pContainer.getChildren().addAll(
                lPlayer1, lIdPlayer1, tFIdPlayer1,
                lNamePlayer1, tFNamePlayer1,
                lNicknamePlayer1, tFNicknamePlayer1
        );
    }

    public void setPlayer2Section() {

        lPlayer2 = new Label("Jugador 2");
        lPlayer2.setTranslateX(300);
        lPlayer2.setTranslateY(60);

        lIdPlayer2 = new Label("Cédula:");
        lIdPlayer2.setTranslateX(300);
        lIdPlayer2.setTranslateY(95);

        tFIdPlayer2 = new TextField();
        tFIdPlayer2.setPrefSize(140, 20);
        tFIdPlayer2.setTranslateX(380);
        tFIdPlayer2.setTranslateY(90);

        lNamePlayer2 = new Label("Nombre:");
        lNamePlayer2.setTranslateX(300);
        lNamePlayer2.setTranslateY(130);

        tFNamePlayer2 = new TextField();
        tFNamePlayer2.setPrefSize(140, 20);
        tFNamePlayer2.setTranslateX(380);
        tFNamePlayer2.setTranslateY(125);

        lNicknamePlayer2 = new Label("Nickname:");
        lNicknamePlayer2.setTranslateX(300);
        lNicknamePlayer2.setTranslateY(165);

        tFNicknamePlayer2 = new TextField();
        tFNicknamePlayer2.setPrefSize(140, 20);
        tFNicknamePlayer2.setTranslateX(380);
        tFNicknamePlayer2.setTranslateY(160);

        pContainer.getChildren().addAll(
                lPlayer2, lIdPlayer2, tFIdPlayer2,
                lNamePlayer2, tFNamePlayer2,
                lNicknamePlayer2, tFNicknamePlayer2
        );
    }

    public void setGameDataSection() {

        lNationality = new Label("Nacionalidad:");
        lNationality.setTranslateX(580);
        lNationality.setTranslateY(95);

        tFNationality = new TextField();
        tFNationality.setPrefSize(150, 20);
        tFNationality.setTranslateX(680);
        tFNationality.setTranslateY(90);

        lLevel = new Label("Nivel:");
        lLevel.setTranslateX(580);
        lLevel.setTranslateY(130);

        cBLevel = new ComboBox<Level>();
        cBLevel.getItems().addAll(Level.beguinner, Level.inter, Level.MASTER);
        cBLevel.setPrefSize(150, 20);
        cBLevel.setTranslateX(680);
        cBLevel.setTranslateY(125);

        pContainer.getChildren().addAll(
                lNationality, tFNationality,
                lLevel, cBLevel
        );
    }

    public void setFigureSection() {

        lAvailableFigures = new Label("Figuras seleccionadas para el intento");
        lAvailableFigures.setTranslateX(30);
        lAvailableFigures.setTranslateY(230);

        cBFigure1 = createFigureComboBox(30, 265);
        cBFigure2 = createFigureComboBox(190, 265);
        cBFigure3 = createFigureComboBox(350, 265);
        cBFigure4 = createFigureComboBox(510, 265);
        cBFigure5 = createFigureComboBox(670, 265);
        cBFigure6 = createFigureComboBox(830, 265);

        pContainer.getChildren().addAll(
                lAvailableFigures,
                cBFigure1, cBFigure2, cBFigure3,
                cBFigure4, cBFigure5, cBFigure6
        );
    }

    public ComboBox<Figure> createFigureComboBox(int x, int y) {

        ComboBox<Figure> comboBox = new ComboBox<Figure>();
        comboBox.setPrefSize(130, 20);
        comboBox.setTranslateX(x);
        comboBox.setTranslateY(y);

        return comboBox;
    }

    public void setGameStatusSection() {

        lCurrentPlayer = new Label("Turno actual:");
        lCurrentPlayer.setTranslateX(30);
        lCurrentPlayer.setTranslateY(320);
        lCurrentPlayer.setPrefSize(250, 20);

        lAttempts = new Label("Intentos:");
        lAttempts.setTranslateX(300);
        lAttempts.setTranslateY(320);
        lAttempts.setPrefSize(200, 20);

        lResult = new Label("Resultado:");
        lResult.setTranslateX(530);
        lResult.setTranslateY(320);
        lResult.setPrefSize(400, 20);

        pContainer.getChildren().addAll(lCurrentPlayer, lAttempts, lResult);
    }

    public void setButtons() {

        bStartGame = new Button("Iniciar juego");
        bStartGame.setPrefSize(130, 25);
        bStartGame.setTranslateX(860);
        bStartGame.setTranslateY(90);

        bReviewAttempt = new Button("Revisar intento");
        bReviewAttempt.setPrefSize(130, 25);
        bReviewAttempt.setTranslateX(30);
        bReviewAttempt.setTranslateY(360);

        bRestart = new Button("Reiniciar");
        bRestart.setPrefSize(130, 25);
        bRestart.setTranslateX(180);
        bRestart.setTranslateY(360);

        pContainer.getChildren().addAll(bStartGame, bReviewAttempt, bRestart);
    }

    public void setTVAttempts() {

        oLAttempts = FXCollections.observableArrayList();
        tVAttempts = new TableView<Shift>(oLAttempts);

        TableColumn<Shift, Integer> attemptColumn = new TableColumn<Shift, Integer>("Intento");
        attemptColumn.setPrefWidth(80);
        attemptColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleIntegerProperty(
                        cellData.getValue().getNumTry()).asObject());

        TableColumn<Shift, String> playerColumn = new TableColumn<Shift, String>("Jugador");
        playerColumn.setPrefWidth(160);
        playerColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(
                        cellData.getValue().getPlayer().getNickNamePlayer()));

        TableColumn<Shift, String> figuresColumn = new TableColumn<Shift, String>("Figuras seleccionadas");
        figuresColumn.setPrefWidth(300);
        figuresColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(
                        cellData.getValue().getFiguresSelecction().toString()));

        TableColumn<Shift, Integer> goodColumn = new TableColumn<Shift, Integer>("Buenas");
        goodColumn.setPrefWidth(100);
        goodColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleIntegerProperty(
                        cellData.getValue().getGood()).asObject());

        TableColumn<Shift, Integer> regularColumn = new TableColumn<Shift, Integer>("Regulares");
        regularColumn.setPrefWidth(100);
        regularColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleIntegerProperty(
                        cellData.getValue().getRegular()).asObject());

        TableColumn<Shift, Integer> wrongColumn = new TableColumn<Shift, Integer>("Malas");
        wrongColumn.setPrefWidth(100);
        wrongColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleIntegerProperty(
                        cellData.getValue().getWrong()).asObject());

        tVAttempts.getColumns().addAll(
                attemptColumn, playerColumn, figuresColumn,
                goodColumn, regularColumn, wrongColumn
        );

        tVAttempts.setPrefSize(850, 220);
        tVAttempts.setTranslateX(30);
        tVAttempts.setTranslateY(410);

        pContainer.getChildren().add(tVAttempts);
    }

    public void loadFigures(ArrayList<Figure> figures) {

        cBFigure1.getItems().clear();
        cBFigure2.getItems().clear();
        cBFigure3.getItems().clear();
        cBFigure4.getItems().clear();
        cBFigure5.getItems().clear();
        cBFigure6.getItems().clear();

        cBFigure1.getItems().addAll(figures);
        cBFigure2.getItems().addAll(figures);
        cBFigure3.getItems().addAll(figures);
        cBFigure4.getItems().addAll(figures);
        cBFigure5.getItems().addAll(figures);
        cBFigure6.getItems().addAll(figures);
    }

    public ArrayList<Figure> getSelectedFigures() {

        ArrayList<Figure> selectedFigures = new ArrayList<Figure>();

        if(cBFigure1.getValue() != null) {
            selectedFigures.add(cBFigure1.getValue());
        }

        if(cBFigure2.getValue() != null) {
            selectedFigures.add(cBFigure2.getValue());
        }

        if(cBFigure3.getValue() != null) {
            selectedFigures.add(cBFigure3.getValue());
        }

        if(cBFigure4.getValue() != null) {
            selectedFigures.add(cBFigure4.getValue());
        }

        if(cBFigure5.getValue() != null) {
            selectedFigures.add(cBFigure5.getValue());
        }

        if(cBFigure6.getValue() != null) {
            selectedFigures.add(cBFigure6.getValue());
        }

        return selectedFigures;
    }

    public void clearSelectedFigures() {

        cBFigure1.setValue(null);
        cBFigure2.setValue(null);
        cBFigure3.setValue(null);
        cBFigure4.setValue(null);
        cBFigure5.setValue(null);
        cBFigure6.setValue(null);
    }

    public void updateCurrentPlayer(String nickname) {
        lCurrentPlayer.setText("Turno actual: " + nickname);
    }

    public void updateAttempts(int currentAttempt, int maxAttempts) {
        lAttempts.setText("Intentos: " + currentAttempt + " / " + maxAttempts);
    }

    public void updateResult(String message) {
        lResult.setText("Resultado: " + message);
    }

    public void addAttemptToTable(Shift attempt) {
        oLAttempts.add(attempt);
        tVAttempts.refresh();
    }

    public void clearTable() {
        oLAttempts.clear();
        tVAttempts.refresh();
    }

    public void notify(String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Notificación");
        alert.setHeaderText("Adivinar Figuras");
        alert.setContentText(message);
        alert.showAndWait();
    }

    public TextField getTFIdPlayer1() {
        return tFIdPlayer1;
    }

    public TextField getTFNamePlayer1() {
        return tFNamePlayer1;
    }

    public TextField getTFNicknamePlayer1() {
        return tFNicknamePlayer1;
    }

    public TextField getTFIdPlayer2() {
        return tFIdPlayer2;
    }

    public TextField getTFNamePlayer2() {
        return tFNamePlayer2;
    }

    public TextField getTFNicknamePlayer2() {
        return tFNicknamePlayer2;
    }

    public TextField getTFNationality() {
        return tFNationality;
    }

    public ComboBox<Level> getCBLevel() {
        return cBLevel;
    }

    public ComboBox<Figure> getCBFigure1() {
        return cBFigure1;
    }

    public ComboBox<Figure> getCBFigure2() {
        return cBFigure2;
    }

    public ComboBox<Figure> getCBFigure3() {
        return cBFigure3;
    }

    public ComboBox<Figure> getCBFigure4() {
        return cBFigure4;
    }

    public ComboBox<Figure> getCBFigure5() {
        return cBFigure5;
    }

    public ComboBox<Figure> getCBFigure6() {
        return cBFigure6;
    }

    public Button getBStartGame() {
        return bStartGame;
    }

    public Button getBReviewAttempt() {
        return bReviewAttempt;
    }

    public Button getBRestart() {
        return bRestart;
    }

    public TableView<Shift> getTVAttempts() {
        return tVAttempts;
    }

    public ObservableList<Shift> getOLAttempts() {
        return oLAttempts;
    }
}