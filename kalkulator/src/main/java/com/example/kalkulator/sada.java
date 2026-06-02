/*package com.example.kalkulator;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class HelloController {

    @FXML
    private Label display; // Twój ekran kalkulatora (w FXML zmień fx:id z welcomeText na display)

    private double firstNumber = 0;
    private String operator = "";
    private boolean startNewNumber = true;

    // 1. OBSŁUGA CYFR I PRZECINKA
    @FXML
    protected void onDigitClick(ActionEvent event) {
        String digit = ((Button) event.getSource()).getText();

        // Jeśli na ekranie jest błąd lub zaczynamy nową liczbę
        if (startNewNumber || display.getText().equals("Error") || display.getText().equals("0")) {
            if (digit.equals(",")) {
                display.setText("0."); // Jeśli zaczniesz od przecinka
            } else {
                display.setText(digit);
            }
            startNewNumber = false;
        } else {
            if (digit.equals(",")) {
                // Zabezpieczenie przed dodaniem drugiego przecinka
                if (!display.getText().contains(".")) {
                    display.setText(display.getText() + ".");
                }
            } else {
                display.setText(display.getText() + digit);
            }
        }
    }

    // 2. OBSŁUGA OPERATORÓW (+, -, ×, ÷)
    @FXML
    protected void onOperatorClick(ActionEvent event) {
        String currentText = display.getText();
        if (currentText.equals("Error")) return;

        firstNumber = Double.parseDouble(currentText);
        operator = ((Button) event.getSource()).getText();
        startNewNumber = true; // Następna cyfra zacznie nową liczbę
    }

    // 3. OBLICZENIE WYNIKU (=)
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

        // Formatowanie wyniku, żeby nie pokazywać .0 dla liczb całkowitych
        if (result % 1 == 0) {
            display.setText(String.valueOf((int) result));
        } else {
            display.setText(String.valueOf(result));
        }

        operator = "";
        startNewNumber = true;
    }

    // 4. CZYSZCZENIE I FUNKCJE JEDNOARGUMENTOWE (C, CE, ⌫, x², ², √x, ¹/x, +/-)
    @FXML
    protected void onFunctionClick(ActionEvent event) {
        String fxId = ((Button) event.getSource()).getId();
        String currentText = display.getText();

        if (currentText.equals("Error") && !fxId.equals("btnC")) return;

        switch (fxId) {
            case "btnC": // Całkowity reset
                display.setText("0");
                firstNumber = 0;
                operator = "";
                startNewNumber = true;
                break;

            case "btnCE": // Czyszczenie wpisu
                display.setText("0");
                startNewNumber = true;
                break;

            case "btnBackspace": // Usuwanie ostatniego znaku (zakładając, że masz takie id dla ⌫)
                if (currentText.length() > 1) {
                    display.setText(currentText.substring(0, currentText.length() - 1));
                } else {
                    display.setText("0");
                    startNewNumber = true;
                }
                break;

            case "btnToggleSign": // +/-
                double val = Double.parseDouble(currentText);
                val = val * -1;
                display.setText(val % 1 == 0 ? String.valueOf((int)val) : String.valueOf(val));
                break;

            case "btnSquare": // x²
                double square = Math.pow(Double.parseDouble(currentText), 2);
                display.setText(square % 1 == 0 ? String.valueOf((int)square) : String.valueOf(square));
                startNewNumber = true;
                break;

            case "btnSquareRoot": // ²√x
                double num = Double.parseDouble(currentText);
                if (num >= 0) {
                    double sqrt = Math.sqrt(num);
                    display.setText(sqrt % 1 == 0 ? String.valueOf((int)sqrt) : String.valueOf(sqrt));
                } else {
                    display.setText("Error");
                }
                startNewNumber = true;
                break;

            case "btnReciprocal": // ¹/x
                double numRec = Double.parseDouble(currentText);
                if (numRec != 0) {
                    double rec = 1 / numRec;
                    display.setText(rec % 1 == 0 ? String.valueOf((int)rec) : String.valueOf(rec));
                } else {
                    display.setText("Error");
                }
                startNewNumber = true;
                break;
        }
    }
}*/