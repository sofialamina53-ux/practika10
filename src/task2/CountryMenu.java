package task2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CountryMenu extends JFrame {
    private JComboBox<String> countryComboBox;
    private JTextArea infoTextArea;

    public CountryMenu() {
        super("Выбор страны");
        setLayout(new BorderLayout());
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Массив стран
        String[] countries = {"Выберите страну", "Россия", "США", "Германия", "Япония", "Франция"};

        countryComboBox = new JComboBox<>(countries);
        infoTextArea = new JTextArea(10, 30);
        infoTextArea.setEditable(false);

        // Добавляем полосу прокрутки для текстовой области
        JScrollPane scrollPane = new JScrollPane(infoTextArea);

        add(countryComboBox, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Обработчик для комбобокса
        countryComboBox.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String selectedCountry = (String) countryComboBox.getSelectedItem();
                displayCountryInfo(selectedCountry);
            }
        });
    }

    private void displayCountryInfo(String country) {
        switch(country) {
            case "Россия":
                infoTextArea.setText("Россия:\nСтолица: Москва\nНаселение: ~146 млн\nЯзык: Русский\nПлощадь: 17 098 246 км²");
                break;
            case "США":
                infoTextArea.setText("США:\nСтолица: Вашингтон\nНаселение: ~331 млн\nЯзык: Английский\nПлощадь: 9 833 520 км²");
                break;
            case "Германия":
                infoTextArea.setText("Германия:\nСтолица: Берлин\nНаселение: ~83 млн\nЯзык: Немецкий\nПлощадь: 357 588 км²");
                break;
            case "Япония":
                infoTextArea.setText("Япония:\nСтолица: Токио\nНаселение: ~126 млн\nЯзык: Японский\nПлощадь: 377 975 км²");
                break;
            case "Франция":
                infoTextArea.setText("Франция:\nСтолица: Париж\nНаселение: ~67 млн\nЯзык: Французский\nПлощадь: 643 801 км²");
                break;
            default:
                infoTextArea.setText("Выберите страну из списка для получения информации");
        }
    }

    public static void main(String[] args) {
        new CountryMenu().setVisible(true);
    }
}
