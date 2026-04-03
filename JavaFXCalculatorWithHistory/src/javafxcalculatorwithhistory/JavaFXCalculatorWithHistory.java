package javafxcalculatorwithhistory;

import java.util.ArrayList;
import java.util.List;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class JavaFXCalculatorWithHistory extends Application {

    TextField num1 = new TextField();
    TextField num2 = new TextField();
    Label resultLabel = new Label("Result:");
    TextArea historyArea = new TextArea();

    List<String> historyList = new ArrayList<>();

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {

        // Input fields
        num1.setPromptText("Enter first number");
        num2.setPromptText("Enter second number");

        num1.setPrefWidth(200);
        num2.setPrefWidth(200);

        // Buttons
        Button add = createBtn("+");
        Button sub = createBtn("-");
        Button mul = createBtn("*");
        Button div = createBtn("/");

        Button clear = new Button("Clear");
        Button historyBtn = new Button("History");

        clear.setPrefWidth(100);
        historyBtn.setPrefWidth(100);

        // History area
        historyArea.setEditable(false);
        historyArea.setPrefHeight(120);

        // Layout for inputs
        GridPane inputGrid = new GridPane();
        inputGrid.setVgap(10);
        inputGrid.setHgap(10);
        inputGrid.setAlignment(Pos.CENTER);

        inputGrid.add(new Label("Number 1:"), 0, 0);
        inputGrid.add(num1, 1, 0);

        inputGrid.add(new Label("Number 2:"), 0, 1);
        inputGrid.add(num2, 1, 1);

        // Operations +, -, *, /
        HBox operations = new HBox(10, add, sub, mul, div);
        operations.setAlignment(Pos.CENTER);

        // Buttons clear, history 
        HBox btns = new HBox(10, clear, historyBtn);
        btns.setAlignment(Pos.CENTER);

        // Main container
        VBox root = new VBox(15,inputGrid,operations,resultLabel,btns,new Label("History:"),historyArea);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);

        // Actions
        add.setOnAction(e -> calculate("+"));
        sub.setOnAction(e -> calculate("-"));
        mul.setOnAction(e -> calculate("*"));
        div.setOnAction(e -> calculate("/"));

        clear.setOnAction(e -> {
            num1.clear();
            num2.clear();
            resultLabel.setText("Result:");
            
            historyList.clear();
            historyArea.clear();
        });

        historyBtn.setOnAction(e -> {
            historyArea.clear();
            for (String h : historyList) {
                historyArea.appendText(h + "\n");
            }
        });

        Scene scene = new Scene(root, 400, 400);
        stage.setTitle("JavaFX Calculator With History");
        stage.setScene(scene);
        stage.show();
    }

    private Button createBtn(String text) {
        Button b = new Button(text);
        b.setPrefSize(60, 40);
        b.setFont(Font.font(16));
        return b;
    }

    private void calculate(String op) {
        try {
            double n1 = Double.parseDouble(num1.getText());
            double n2 = Double.parseDouble(num2.getText());

            if (op.equals("/") && n2 == 0) {
                resultLabel.setText("Result: Cannot divide by zero");
                historyList.add(n1 + " " + op + " " + n2 + " = Cannot divide by zero");
                return;
            }

            double result = 0;

            switch (op) {
                case "+":
                    result = n1 + n2;
                    break;
                case "-":
                    result = n1 - n2;
                    break;
                case "*":
                    result = n1 * n2;
                    break;
                case "/":
                    result = n1 / n2;
                    break;
            }

            resultLabel.setText("Result: " + result);
            historyList.add(n1 + " " + op + " " + n2 + " = " + result);

        } catch (Exception e) {
            resultLabel.setText("Result: error");
        }
    }
}

