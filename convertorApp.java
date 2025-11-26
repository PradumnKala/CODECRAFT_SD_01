package Tasks.temperature;

import javax.swing.*;

public class convertorApp extends JFrame {
    public static void main(String[] args) {
        JFrame frame = new JFrame(Constants.APP_NAME); // create a frame
        JComboBox<String> scaleSelector = new JComboBox<>(Constants.scale);// dropdown menu
        JButton convert = new JButton("Convert");
        JTextField inputField = new JTextField();
        JLabel resultLabel = new JLabel("Result: ");
        frame.setSize(Constants.FRAME_WIDTH, Constants.FRAME_HEIGHT); // set size of the frame
        frame.setLocationRelativeTo(null); // always null
        frame.setResizable(false); // does not allow user to resize
        frame.setLayout(null); // gives you the custom ability to resize the elements
        frame.add(new JLabel("Temperature Convertor"));
        frame.add(scaleSelector);
        frame.add(convert);
        frame.add(inputField);
        frame.add(resultLabel);
        scaleSelector.setBounds(Constants.COMPONENT_X_POSITION, Constants.BUTTON_Y_POSITION,
                Constants.INPUT_FIELD_WIDTH, Constants.INPUT_FIELD_HEIGHT);
        convert.setBounds(210, Constants.BUTTON_Y_POSITION, Constants.BUTTON_WIDTH, Constants.BUTTON_HEIGHT);
        inputField.setBounds(50, Constants.INPUT_FIELD_Y_POSITION, Constants.INPUT_FIELD_WIDTH,
                Constants.INPUT_FIELD_HEIGHT);
        resultLabel.setBounds(50, Constants.RESULT_LABEL_Y_POSITION, Constants.LABEL_WIDTH, Constants.LABEL_HEIGHT);
        frame.setVisible(true); // always true
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // app exit when you click close
        convert.addActionListener(e -> {
            String selectedScale = (String) scaleSelector.getSelectedItem();
            try {
                double inputValue = Double.parseDouble(inputField.getText());
                double result = 0.0;
                switch (selectedScale) {
                    case "Celsius to Fahrenheit":
                        result = Conversions.celsiusToFahrenheit(inputValue);
                        break;
                    case "Fahrenheit to Celsius":
                        result = Conversions.fahrenheitToCelsius(inputValue);
                        break;
                    case "Kelvin to Celsius":
                        result = Conversions.kelvinToCelsius(inputValue);
                        break;
                    case "Celsius to Kelvin":
                        result = Conversions.celsiusToKelvin(inputValue);
                        break;
                    case "Fahrenheit to Kelvin":
                        result = Conversions.fahrenheitToKelvin(inputValue);
                        break;
                    case "Kelvin to Fahrenheit":
                        result = Conversions.kelvinToFahrenheit(inputValue);
                        break;
                }
                resultLabel.setText("Result: " + result);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Please enter a valid number.", "Invalid Input",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}

interface Constants {
    String APP_NAME = "Temperature Convertor";
    int FRAME_WIDTH = 400;
    int FRAME_HEIGHT = 300;
    int BUTTON_WIDTH = 150;
    int BUTTON_HEIGHT = 30;
    int INPUT_FIELD_WIDTH = 150;
    int INPUT_FIELD_HEIGHT = 30;
    int LABEL_WIDTH = 300;
    int LABEL_HEIGHT = 30;
    int BUTTON_Y_POSITION = 100;
    int INPUT_FIELD_Y_POSITION = 50;
    int RESULT_LABEL_Y_POSITION = 150;
    int COMPONENT_X_POSITION = 50;

    String[] scale = { "Celsius to Fahrenheit", "Fahrenheit to Celsius", " Kelvin to Celsius", "Celsius to Kelvin",
            "Fahrenheit to Kelvin", "Kelvin to Fahrenheit" };

}

class Conversions {
    public static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }

    public static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }

    public static double kelvinToCelsius(double kelvin) {
        return kelvin - 273.15;
    }

    public static double celsiusToKelvin(double celsius) {
        return celsius + 273.15;
    }

    public static double fahrenheitToKelvin(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9 + 273.15;
    }

    public static double kelvinToFahrenheit(double kelvin) {
        return (kelvin - 273.15) * 9 / 5 + 32;
    }

}