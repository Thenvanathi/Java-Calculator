import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator extends JFrame implements ActionListener {

    private JTextField display;
    private String operator = "";
    private double num1, num2, result;
    private boolean operatorClicked = false;

    public Calculator() {
        // Frame settings
        setTitle("Calculator");
        setSize(350, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Display field
        display = new JTextField();
        display.setEditable(false);
        display.setFont(new Font("Segoe UI", Font.BOLD, 34));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setBackground(new Color(245, 245, 245));
        display.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        add(display, BorderLayout.NORTH);

        // Panel for buttons
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 4, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.setBackground(new Color(230, 230, 230));

        // Buttons
        String[] buttons = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", ".", "%", "+",
            "C", "=", "", ""
        };

        for (String text : buttons) {
            if (text.equals("")) {
                panel.add(new JLabel()); // empty slot
            } else {
                JButton btn = new JButton(text);
                btn.setFont(new Font("Segoe UI", Font.BOLD, 20));

                // Styling
                btn.setFocusPainted(false);
                btn.setOpaque(true);
                btn.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
                btn.setForeground(Color.WHITE);

                if (text.matches("[+\\-*/%]")) {
                    btn.setBackground(new Color(58, 123, 213)); // royal blue
                } else if (text.equals("C")) {
                    btn.setBackground(new Color(58, 123, 213)); // royal purple
                } else if (text.equals("=")) {
                    btn.setBackground(new Color(58, 123, 213)); // teal green
                } else {
                    btn.setBackground(new Color(180, 180, 180)); // soft glass gray
                    btn.setForeground(Color.BLACK);
                }

                btn.addActionListener(this);
                panel.add(btn);
            }
        }

        add(panel, BorderLayout.CENTER);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        if (cmd.matches("[0-9]") || cmd.equals(".")) {
            if (operatorClicked) {
                display.setText(display.getText() + cmd);
            } else {
                display.setText(display.getText() + cmd);
            }
        } else if (cmd.matches("[+\\-*/%]")) {
            num1 = Double.parseDouble(display.getText());
            operator = cmd;
            display.setText(display.getText() + operator); 
            operatorClicked = true;
        } else if (cmd.equals("=")) {
            try {
                String exp = display.getText();
                String[] parts = exp.split("[" + "\\+\\-*/%"+ "]");
                if (parts.length < 2) return;

                num1 = Double.parseDouble(parts[0]);
                num2 = Double.parseDouble(parts[1]);

                switch (operator) {
                    case "+": result = num1 + num2; break;
                    case "-": result = num1 - num2; break;
                    case "*": result = num1 * num2; break;
                    case "/": 
                        if (num2 != 0) result = num1 / num2;
                        else { display.setText("Error"); return; }
                        break;
                    case "%": result = num1 % num2; break;
                }
                display.setText(String.valueOf(result));
                operatorClicked = false;
            } catch (Exception ex) {
                display.setText("Error");
            }
        } else if (cmd.equals("C")) {
            display.setText("");
            num1 = num2 = result = 0;
            operator = "";
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Calculator calc = new Calculator();
            calc.setVisible(true);
        });
    }
}
