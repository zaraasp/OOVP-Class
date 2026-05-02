import java.awt.*;
import java.awt.event.*;

public class simplecalculator {
    public static void main(String[] args) {

        Frame f = new Frame();

        Label l1 = new Label("First Number:");
        Label l2 = new Label("Second Number:");
        Label l3 = new Label("Result:");

        TextField FirstNumber = new TextField(20);
        TextField SecondNumber = new TextField(20);
        TextField ResultField = new TextField(20);

        Button add = new Button("+");
        Button subtract = new Button("-");
        Button multiply = new Button("x");
        Button divide = new Button("/");

        ActionListener calculate = new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                try {

                    double num1 = Double.parseDouble(FirstNumber.getText());
                    double num2 = Double.parseDouble(SecondNumber.getText());
                    double result = 0;

                    if (e.getSource() == add) {
                        result = num1 + num2;
                    } else if (e.getSource() == subtract) {
                        result = num1 - num2;
                    } else if (e.getSource() == multiply) {
                        result = num1 * num2;
                    } else if (e.getSource() == divide) {
                        if (num2 == 0) {
                            ResultField.setText("Error: /0");
                            return;
                        }
                        result = num1 / num2;
                    }

                    ResultField.setText(String.valueOf(result));

                } catch (NumberFormatException ex) {
                    ResultField.setText("Error: Invalid input");
                }

            }
        };
         
        add.addActionListener(calculate);
        subtract.addActionListener(calculate);
        multiply.addActionListener(calculate);
        divide.addActionListener(calculate);

        f.setLayout(new FlowLayout());

        f.add(l1);
        f.add(FirstNumber);
        f.add(l2);
        f.add(SecondNumber);

        f.add(add);
        f.add(subtract);
        f.add(multiply);
        f.add(divide);

        f.add(l3);
        f.add(ResultField);

        f.setSize(400,300);
        f.setVisible(true);

        f.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });
    }
}
