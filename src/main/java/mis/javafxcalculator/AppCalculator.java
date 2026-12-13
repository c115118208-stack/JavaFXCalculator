package mis.javafxcalculator;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class AppCalculator extends Application {

    private TextField firstField = new TextField();
    private TextField secondField = new TextField();
    private Label resultLabel = new Label();
    private Calculator calculator = new Calculator();

    @Override
    public void start(Stage stage) {
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(30));
        grid.setHgap(12);
        grid.setVgap(16);

        Button addButton = new Button("+");
        Button subtractButton = new Button("−");
        Button multiplyButton = new Button("×");
        Button divideButton = new Button("÷");

        addButton.getStyleClass().add("add-button");
        addButton.getStyleClass().add("big-sign");
        subtractButton.getStyleClass().add("big-sign");
        resultLabel.getStyleClass().add("screen");
        resultLabel.setMaxWidth(Double.MAX_VALUE);

        addButton.setOnAction(e -> calculate("＋"));
        subtractButton.setOnAction(e -> calculate("－"));
        multiplyButton.setOnAction(e -> calculate("×"));
        divideButton.setOnAction(e -> calculate("÷"));

        HBox buttons = new HBox(10, addButton, subtractButton, multiplyButton, divideButton);

        grid.add(new Label("第一個數字"), 0, 0);
        grid.add(firstField, 1, 0);
        grid.add(new Label("第二個數字"), 0, 1);
        grid.add(secondField, 1, 1);
        grid.add(buttons, 1, 2);
        grid.add(new Label("結果"), 0, 3);
        grid.add(resultLabel, 1, 3);

        Scene scene = new Scene(grid, 420, 310);
        scene.getStylesheets().add(getClass().getResource("/css/style.css").toExternalForm());
        stage.setScene(scene);
        stage.setTitle("簡易計算機");
        stage.show();
    }

    private void calculate(String operator) {
        try {
            double a = Double.parseDouble(firstField.getText());
            double b = Double.parseDouble(secondField.getText());
            calculator.setNumbers(a, b);

            if (operator.equals("＋")) {
                resultLabel.setText("" + calculator.add());
            } else if (operator.equals("－")) {
                resultLabel.setText("" + calculator.subtract());
            } else if (operator.equals("×")) {
                resultLabel.setText("" + calculator.multiply());
            } else if (b == 0) {
                resultLabel.setText("不能除以 0");
            } else {
                resultLabel.setText("" + calculator.divide());
            }
        } catch (NumberFormatException ex) {
            resultLabel.setText("請輸入數字！");
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
