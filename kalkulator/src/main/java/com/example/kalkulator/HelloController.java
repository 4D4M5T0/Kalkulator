package com.example.kalkulator;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class HelloController {

    @FXML
    private Label display;

    private double firstNumber = 0;
    private String operator = "";
    private boolean startNewNumber = true;

    @FXML
    protected void onDigitClick(ActionEvent event) {
        String digit = ((Button) event.getSource()).getText();

        if (startNewNumber || display.getText().equals("Error") || display.getText().equals("0")) {
            if (digit.equals(".")) {
                display.setText("0.");
            } else {
                display.setText(digit);
            }
            startNewNumber = false;
        } else {
            if (digit.equals(".")) {
                if (!display.getText().contains(".")) {
                    display.setText(display.getText() + ".");
                }
            } else {
                display.setText(display.getText() + digit);
            }
        }
    }

    @FXML
    protected void onOperatorClick(ActionEvent event) {
        String currentText = display.getText();
        if (currentText.equals("Error")) return;

        firstNumber = Double.parseDouble(currentText);
        operator = ((Button) event.getSource()).getText();
        startNewNumber = true;
    }

    @FXML
    protected void onEqualsClick() {
        if (operator.isEmpty() || display.getText().equals("Error")) return;

        double secondNumber = Double.parseDouble(display.getText());
        double result = 0;

        switch (operator) {
            case "+": result = firstNumber + secondNumber; break;
            case "–": result = firstNumber - secondNumber; break;
            case "×": result = firstNumber * secondNumber; break;
            case "÷":
                if (secondNumber == 0) {
                    display.setText("Error");
                    operator = "";
                    startNewNumber = true;
                    return;
                }
                result = firstNumber / secondNumber;
                break;
        }

        if (result % 1 == 0) {
            display.setText(String.valueOf((int) result));
        } else {
            display.setText(String.valueOf(result));
        }

        operator = "";
        startNewNumber = true;
    }

    @FXML
    protected void onFunctionClick(ActionEvent event) {
        String text = ((Button) event.getSource()).getText();
        String currentText = display.getText();

        if (currentText.equals("Error") && !text.equals("C")) return;

        switch (text) {
            case "C":
                display.setText("0");
                firstNumber = 0;
                operator = "";
                startNewNumber = true;
                break;

            case "CE":
                display.setText("0");
                startNewNumber = true;
                break;

            case "X": // Backspace
                if (currentText.length() > 1) {
                    display.setText(currentText.substring(0, currentText.length() - 1));
                } else {
                    display.setText("0");
                    startNewNumber = true;
                }
                break;

            case "+/-":
                double val = Double.parseDouble(currentText);
                val = val * -1;
                display.setText(val % 1 == 0 ? String.valueOf((int)val) : String.valueOf(val));
                break;

            case "x²":
                double square = Math.pow(Double.parseDouble(currentText), 2);
                display.setText(square % 1 == 0 ? String.valueOf((int)square) : String.valueOf(square));
                startNewNumber = true;
                break;

            case "²√x":
                double num = Double.parseDouble(currentText);
                if (num >= 0) {
                    double sqrt = Math.sqrt(num);
                    display.setText(sqrt % 1 == 0 ? String.valueOf((int)sqrt) : String.valueOf(sqrt));
                } else {
                    display.setText("Error");
                }
                startNewNumber = true;
                break;

            case "¹/x":
                double numRec = Double.parseDouble(currentText);
                if (numRec != 0) {
                    double rec = 1 / numRec;
                    display.setText(rec % 1 == 0 ? String.valueOf((int)rec) : String.valueOf(rec));
                } else {
                    display.setText("Error");
                }
                startNewNumber = true;
                break;

            case "%":
                double percent = Double.parseDouble(currentText) / 100;
                display.setText(percent % 1 == 0 ? String.valueOf((int)percent) : String.valueOf(percent));
                startNewNumber = true;
                break;
        }
    }
}