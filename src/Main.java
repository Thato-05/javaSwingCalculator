import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
public class Main {


    public static class Calculator2 extends JFrame implements ActionListener {

        private String[] symbols = {
                "AC", "+/-", "%", "÷",
                "7", "8", "9", "x",
                "4", "5", "6", "-",
                "1", "2", "3", "+",
                "0", ".", "Adv", "="
        };

        private String[] advancedSymbols = {
                "√", "^", "sin", "cos",
                "tan", "log", "ln", "!",
                "1/x", "π", "Deg/Rad", "Exp"
        };

        private int operator = 0;
        private double firstNum = 0, secondNum = 0;
        private boolean isDegreeMode = true;

        private JPanel panel = new JPanel(new BorderLayout(5, 5));
        private JPanel btnPanel = new JPanel(new GridLayout(5, 4));
        private JPanel advPanel = new JPanel(new GridLayout(3, 4));
        private JPanel southPanel = new JPanel();

        private JButton[] btns = new JButton[symbols.length];
        private JButton[] advBtns = new JButton[advancedSymbols.length];

        // replaced JTextArea with JTextField for cleaner calculator display
        private JTextField screen = new JTextField(40);
        private JTextField calculatingTF = new JTextField(40);

        public Calculator2() {
            init();
        }

        private void init() {
            setTitle("Calculator");
            setSize(360, 500);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLocationRelativeTo(null);

            screen.setFont(new Font("Times New Roman", Font.BOLD, 22));
            screen.setBackground(Color.BLACK);
            screen.setForeground(Color.WHITE);
            screen.setEditable(false);
            screen.setHorizontalAlignment(JTextField.RIGHT);

            calculatingTF.setForeground(Color.WHITE);
            calculatingTF.setBackground(Color.BLACK);
            calculatingTF.setEditable(false);

            btnPanel.setBackground(Color.BLACK);
            advPanel.setBackground(Color.BLACK);
            panel.setBackground(Color.BLACK);
            southPanel.setBackground(Color.BLACK);
            southPanel.setLayout(new BoxLayout(southPanel, BoxLayout.Y_AXIS));

            for (int i = 0; i < btns.length; i++) {
                btns[i] = new JButton(symbols[i]);
                styleButton(btns[i]);
                btnPanel.add(btns[i]);
                btns[i].addActionListener(this);
            }

            for (int j = 0; j < advBtns.length; j++) {
                advBtns[j] = new JButton(advancedSymbols[j]);
                styleButton(advBtns[j]);
                advPanel.add(advBtns[j]);
                advBtns[j].addActionListener(this);
            }

            advPanel.setVisible(false);
            southPanel.add(calculatingTF);
            southPanel.add(advPanel);

            panel.add(screen, BorderLayout.NORTH);
            panel.add(btnPanel, BorderLayout.CENTER);
            panel.add(southPanel, BorderLayout.SOUTH);

            add(panel);
            setVisible(true);
        }

        private void styleButton(JButton btn) {
            btn.setOpaque(true); // show background color
            btn.setBorderPainted(false);
            btn.setBackground(Color.BLACK);
            btn.setForeground(Color.WHITE);
            btn.setFont(new Font("Arial", Font.BOLD, 16));
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            String cmd = e.getActionCommand();

            switch (cmd) {
                case ".":
                    if (!screen.getText().contains(".")) {
                        screen.setText(screen.getText() + ".");
                    }
                    break;
                case "0":
                case "1":
                case "2":
                case "3":
                case "4":
                case "5":
                case "6":
                case "7":
                case "8":
                case "9":
                    screen.setText(screen.getText() + cmd);
                    break;
                case "+":
                    prepareOperation(1);
                    break;
                case "-":
                    prepareOperation(2);
                    break;
                case "x":
                    prepareOperation(3);
                    break;
                case "÷":
                    prepareOperation(4);
                    break;
                case "%":
                    applyPercentage();
                    break;
                case "+/-":
                    toggleSign();
                    break;
                case "AC":
                    screen.setText("");
                    calculatingTF.setText("");
                    break;
                case "Adv":
                    advPanel.setVisible(!advPanel.isVisible());
                    southPanel.revalidate();
                    southPanel.repaint();
                    break;
                case "=":
                    calculateResult();
                    break;
                case "√":
                    applyUnary(Math::sqrt, "√");
                    break;
                case "^":
                    prepareOperation(5); // exponentiation
                    break;
                case "sin":
                    applyTrig(Math::sin, "sin");
                    break;
                case "cos":
                    applyTrig(Math::cos, "cos");
                    break;
                case "tan":
                    applyTrig(Math::tan, "tan");
                    break;
                case "log":
                    applyUnary(x -> Math.log10(x), "log");
                    break;
                case "ln":
                    applyUnary(Math::log, "ln");
                    break;
                case "!":
                    applyFactorial();
                    break;
                case "1/x":
                    applyUnary(x -> 1 / x, "1/");
                    break;
                case "π":
                    screen.setText(String.valueOf(Math.PI));
                    break;
                case "Deg/Rad":
                    isDegreeMode = !isDegreeMode;
                    calculatingTF.setText(isDegreeMode ? "Mode: Degrees" : "Mode: Radians");
                    break;
                case "Exp":
                    applyUnary(Math::exp, "exp");
                    break;
            }
        }

        private void prepareOperation(int opCode) {
            if (!screen.getText().isEmpty()) {
                try {
                    firstNum = Double.parseDouble(screen.getText());
                    operator = opCode;
                    screen.setText("");
                } catch (NumberFormatException ex) {
                    screen.setText("Error");
                }
            }
        }

        private void applyPercentage() {
            if (!screen.getText().isEmpty()) {
                try {
                    double num = Double.parseDouble(screen.getText());
                    screen.setText(String.valueOf(num / 100.0));
                } catch (NumberFormatException ex) {
                    screen.setText("Error");
                }
            }
        }

        private void toggleSign() {
            if (!screen.getText().isEmpty()) {
                try {
                    double neg = Double.parseDouble(screen.getText());
                    screen.setText(String.valueOf(neg * -1));
                } catch (NumberFormatException ex) {
                    screen.setText("Error");
                }
            }
        }

        private void calculateResult() {
            if (!screen.getText().isEmpty()) {
                try {
                    secondNum = Double.parseDouble(screen.getText());
                    double result = 0;
                    String expression = "";

                    switch (operator) {
                        case 1:
                            result = firstNum + secondNum;
                            expression = firstNum + " + " + secondNum;
                            break;
                        case 2:
                            result = firstNum - secondNum;
                            expression = firstNum + " - " + secondNum;
                            break;
                        case 3:
                            result = firstNum * secondNum;
                            expression = firstNum + " x " + secondNum;
                            break;
                        case 4:
                            if (secondNum == 0) {
                                screen.setText("Error");
                                calculatingTF.setText("Division by zero");
                                return;
                            }
                            result = firstNum / secondNum;
                            expression = firstNum + " ÷ " + secondNum;
                            break;
                        case 5:
                            result = Math.pow(firstNum, secondNum);
                            expression = firstNum + " ^ " + secondNum;
                            break;
                    }
                    screen.setText(String.valueOf(result));
                    calculatingTF.setText(expression + " = " + result);
                } catch (NumberFormatException ex) {
                    screen.setText("Error");
                }
            }
        }

        private void applyUnary(DoubleUnaryOp op, String label) {
            if (!screen.getText().isEmpty()) {
                try {
                    double num = Double.parseDouble(screen.getText());
                    double result = op.apply(num);
                    screen.setText(String.valueOf(result));
                    calculatingTF.setText(label + "(" + num + ") = " + result);
                } catch (NumberFormatException ex) {
                    screen.setText("Error");
                }
            }
        }

        private void applyTrig(DoubleUnaryOp op, String label) {
            if (!screen.getText().isEmpty()) {
                try {
                    double angle = Double.parseDouble(screen.getText());
                    double originalAngle = angle; // store original input
                    if (isDegreeMode) {
                        angle = Math.toRadians(angle);
                    }
                    double result = op.apply(angle);
                    screen.setText(String.valueOf(result));
                    calculatingTF.setText(label + "(" + originalAngle + ") = " + result);
                } catch (NumberFormatException ex) {
                    screen.setText("Error");
                }
            }
        }

        private void applyFactorial() {
            if (!screen.getText().isEmpty()) {
                try {
                    int num = Integer.parseInt(screen.getText());
                    long result = 1;
                    for (int i = 2; i <= num; i++) {
                        result *= i;
                    }
                    screen.setText(String.valueOf(result));
                    calculatingTF.setText(num + "! = " + result);
                } catch (NumberFormatException ex) {
                    screen.setText("Error");
                }
            }
        }

        @FunctionalInterface
        interface DoubleUnaryOp {
            double apply(double x);
        }

        public static void main(String[] args) {
            //SwingUtilities.invokeLater(Calculator2::new);
            new Calculator2();
        }
    }
}