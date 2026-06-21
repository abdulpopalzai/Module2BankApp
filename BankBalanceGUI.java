import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BankBalanceGUI extends JFrame implements ActionListener {

    private BankAccount account;
    private JTextField amountField;
    private JLabel balanceLabel;
    private JButton depositButton;
    private JButton withdrawButton;
    private JButton showBalanceButton;
    private JButton exitButton;

    public BankBalanceGUI() {

        String input = JOptionPane.showInputDialog(
                "Enter your starting bank balance:");

        double startingBalance = Double.parseDouble(input);
        account = new BankAccount(startingBalance);

        setTitle("Bank Balance Application");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 2));

        panel.add(new JLabel("Amount:"));

        amountField = new JTextField();
        panel.add(amountField);

        depositButton = new JButton("Deposit");
        withdrawButton = new JButton("Withdraw");
        showBalanceButton = new JButton("Show Balance");
        exitButton = new JButton("Exit");

        depositButton.addActionListener(this);
        withdrawButton.addActionListener(this);
        showBalanceButton.addActionListener(this);
        exitButton.addActionListener(this);

        panel.add(depositButton);
        panel.add(withdrawButton);
        panel.add(showBalanceButton);
        panel.add(exitButton);

        balanceLabel = new JLabel("Balance: $" + account.getBalance());
        panel.add(balanceLabel);

        add(panel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        try {

            if (e.getSource() == depositButton) {
                double amount = Double.parseDouble(amountField.getText());
                account.deposit(amount);
                balanceLabel.setText("Balance: $" + account.getBalance());
            }

            if (e.getSource() == withdrawButton) {
                double amount = Double.parseDouble(amountField.getText());

                if (amount > account.getBalance()) {
                    JOptionPane.showMessageDialog(this,
                            "Insufficient funds.");
                } else {
                    account.withdraw(amount);
                    balanceLabel.setText("Balance: $" + account.getBalance());
                }
            }

            if (e.getSource() == showBalanceButton) {
                JOptionPane.showMessageDialog(this,
                        "Current Balance: $" + account.getBalance());
            }

            if (e.getSource() == exitButton) {
                JOptionPane.showMessageDialog(this,
                        "Remaining Balance: $" + account.getBalance());
                System.exit(0);
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a valid number.");
        }
    }

    public static void main(String[] args) {
        new BankBalanceGUI();
    }
}