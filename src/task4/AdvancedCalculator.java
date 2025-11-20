package task4;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AdvancedCalculator extends JFrame {
    private JTextField display;
    private double firstNumber = 0;
    private String operator = "";
    private boolean startNewNumber = true;

    public AdvancedCalculator() {
        super("Калькулятор");
        setLayout(new BorderLayout());
        setSize(300, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Поле отображения
        display = new JTextField();
        display.setFont(new Font("Arial", Font.BOLD, 20));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);

        // Панель с кнопками
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(5, 4, 5, 5));

        // Массив кнопок
        String[] buttons = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", ".", "=", "+",
                "C", "±", "√", "x²"
        };

        // Создаем кнопки и добавляем обработчики
        for (String text : buttons) {
            JButton button = new JButton(text);
            button.setFont(new Font("Arial", Font.BOLD, 18));
            button.addActionListener(new ButtonClickListener());
            buttonPanel.add(button);
        }

        add(display, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
    }

    private class ButtonClickListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String command = e.getActionCommand();

            if ((command.charAt(0) >= '0' && command.charAt(0) <= '9') || command.equals(".")) {
                // Цифры и точка
                if (startNewNumber) {
                    display.setText(command);
                    startNewNumber = false;
                } else {
                    if (command.equals(".") && display.getText().contains(".")) {
                        return; // Не допускаем две точки
                    }
                    display.setText(display.getText() + command);
                }
            } else if (command.equals("C")) {
                // Очистка
                display.setText("0");
                firstNumber = 0;
                operator = "";
                startNewNumber = true;
            } else if (command.equals("±")) {
                // Смена знака
                double value = Double.parseDouble(display.getText());
                value = -value;
                display.setText(String.valueOf(value));
            } else if (command.equals("√")) {
                // Квадратный корень
                double value = Double.parseDouble(display.getText());
                if (value >= 0) {
                    value = Math.sqrt(value);
                    display.setText(String.valueOf(value));
                } else {
                    display.setText("Ошибка");
                }
                startNewNumber = true;
            } else if (command.equals("x²")) {
                // Квадрат
                double value = Double.parseDouble(display.getText());
                value = value * value;
                display.setText(String.valueOf(value));
                startNewNumber = true;
            } else if (command.equals("=")) {
                // Вычисление
                if (!operator.isEmpty()) {
                    double secondNumber = Double.parseDouble(display.getText());
                    double result = calculate(firstNumber, secondNumber, operator);
                    display.setText(String.valueOf(result));
                    operator = "";
                    startNewNumber = true;
                }
            } else {
                // Операторы: +, -, *, /
                if (!operator.isEmpty() && !startNewNumber) {
                    // Если оператор уже выбран, вычисляем предыдущую операцию
                    double secondNumber = Double.parseDouble(display.getText());
                    double result = calculate(firstNumber, secondNumber, operator);
                    display.setText(String.valueOf(result));
                    firstNumber = result;
                } else {
                    firstNumber = Double.parseDouble(display.getText());
                }
                operator = command;
                startNewNumber = true;
            }
        }

        private double calculate(double first, double second, String op) {
            switch (op) {
                case "+":
                    return first + second;
                case "-":
                    return first - second;
                case "*":
                    return first * second;
                case "/":
                    if (second != 0) {
                        return first / second;
                    } else {
                        JOptionPane.showMessageDialog(null, "Ошибка: деление на ноль!", "Ошибка", JOptionPane.ERROR_MESSAGE);
                        return 0;
                    }
                default:
                    return second;
            }
        }
    }

    public static void main(String[] args) {
        new AdvancedCalculator().setVisible(true);
    }
}
