package com.gsdagustavo.view;

import com.gsdagustavo.model.exception.GiroBluException;
import com.gsdagustavo.model.statement.StatementLine;
import com.gsdagustavo.model.system.GiroBluSystem;
import com.gsdagustavo.model.travel.Travel;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.List;

public class UserUi extends JFrame {
    private static final String INVALID_DATE_MESSAGE = "Data inválida.";

    private GiroBluSystem system;

    private JTextField txtEmail = new JTextField(12);

    private JTextField txtRechargeDate = new JTextField(10);
    private JTextField txtRechargeValue = new JTextField(6);
    private JButton btnRecharge = new JButton("Recarregar");

    private JTextField txtStartVehicleCode = new JTextField(6);
    private JTextField txtStartStation = new JTextField(10);
    private JTextField txtStartDate = new JTextField(10);
    private JButton btnStartTravel = new JButton("Iniciar viagem");

    private JTextField txtFinishStation = new JTextField(10);
    private JTextField txtFinishDate = new JTextField(10);
    private JButton btnFinishTravel = new JButton("Encerrar viagem");

    private JButton btnStatement = new JButton("Extrato");
    private JTextArea txaResult = new JTextArea(12, 64);

    private JButton btnBack = new JButton("Voltar");

    public UserUi(GiroBluSystem system) {
        super("Usuário");
        this.system = system;

        txaResult.setEditable(false);

        JPanel pnlUser = new JPanel(new GridLayout(0, 2, 5, 5));
        pnlUser.setBorder(BorderFactory.createTitledBorder("Usuário"));
        pnlUser.add(new JLabel("E-mail do usuário:"));
        pnlUser.add(txtEmail);
        pnlUser.add(new JLabel("Formato da data:"));
        pnlUser.add(new JLabel(DateInput.DATE_TIME_PATTERN));

        JPanel pnlRecharge = new JPanel(new GridLayout(0, 2, 5, 5));
        pnlRecharge.setBorder(BorderFactory.createTitledBorder("Recarga"));
        pnlRecharge.add(new JLabel("Data:"));
        pnlRecharge.add(txtRechargeDate);
        pnlRecharge.add(new JLabel("Valor (R$):"));
        pnlRecharge.add(txtRechargeValue);
        pnlRecharge.add(new JLabel());
        pnlRecharge.add(new JLabel());
        pnlRecharge.add(new JLabel());
        pnlRecharge.add(btnRecharge);

        JPanel pnlStart = new JPanel(new GridLayout(0, 2, 5, 5));
        pnlStart.setBorder(BorderFactory.createTitledBorder("Início da viagem"));
        pnlStart.add(new JLabel("Veículo:"));
        pnlStart.add(txtStartVehicleCode);
        pnlStart.add(new JLabel("Estação:"));
        pnlStart.add(txtStartStation);
        pnlStart.add(new JLabel("Data:"));
        pnlStart.add(txtStartDate);
        pnlStart.add(new JLabel());
        pnlStart.add(btnStartTravel);

        JPanel pnlFinish = new JPanel(new GridLayout(0, 2, 5, 5));
        pnlFinish.setBorder(BorderFactory.createTitledBorder("Término da viagem"));
        pnlFinish.add(new JLabel("Estação:"));
        pnlFinish.add(txtFinishStation);
        pnlFinish.add(new JLabel("Data:"));
        pnlFinish.add(txtFinishDate);
        pnlFinish.add(new JLabel());
        pnlFinish.add(new JLabel());
        pnlFinish.add(new JLabel());
        pnlFinish.add(btnFinishTravel);

        JPanel pnlOperations = new JPanel(new GridLayout(1, 3, 5, 5));
        pnlOperations.add(pnlRecharge);
        pnlOperations.add(pnlStart);
        pnlOperations.add(pnlFinish);

        JPanel pnlTop = new JPanel(new BorderLayout(5, 5));
        pnlTop.add(pnlUser, BorderLayout.NORTH);
        pnlTop.add(pnlOperations, BorderLayout.CENTER);

        JPanel pnlStatementButton = new JPanel();
        pnlStatementButton.add(btnStatement);

        JPanel pnlStatement = new JPanel(new BorderLayout(5, 5));
        pnlStatement.setBorder(BorderFactory.createTitledBorder("Extrato"));
        pnlStatement.add(pnlStatementButton, BorderLayout.NORTH);
        pnlStatement.add(new JScrollPane(txaResult), BorderLayout.CENTER);

        JPanel pnlBack = new JPanel();
        pnlBack.add(btnBack);

        setLayout(new BorderLayout(5, 5));
        add(pnlTop, BorderLayout.NORTH);
        add(pnlStatement, BorderLayout.CENTER);
        add(pnlBack, BorderLayout.SOUTH);

        btnRecharge.addActionListener(e -> recharge());
        btnStartTravel.addActionListener(e -> startTravel());
        btnFinishTravel.addActionListener(e -> finishTravel());
        btnStatement.addActionListener(e -> showStatement());
        btnBack.addActionListener(e -> setVisible(false));

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        pack();
    }

    private void recharge() {
        try {
            LocalDateTime date = DateInput.parseDateTime(txtRechargeDate.getText());
            double value = Double.parseDouble(txtRechargeValue.getText());
            system.rechargeUserCredits(txtEmail.getText(), date, value);
            JOptionPane.showMessageDialog(this, "Recarga registrada com sucesso.");
            txtRechargeDate.setText("");
            txtRechargeValue.setText("");
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, INVALID_DATE_MESSAGE);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Valor inválido.");
        } catch (GiroBluException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void startTravel() {
        try {
            LocalDateTime date = DateInput.parseDateTime(txtStartDate.getText());
            system.startTravel(txtEmail.getText(), txtStartVehicleCode.getText(), txtStartStation.getText(), date);
            JOptionPane.showMessageDialog(this, "Viagem iniciada com sucesso.");
            txtStartVehicleCode.setText("");
            txtStartStation.setText("");
            txtStartDate.setText("");
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, INVALID_DATE_MESSAGE);
        } catch (GiroBluException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void finishTravel() {
        try {
            LocalDateTime date = DateInput.parseDateTime(txtFinishDate.getText());
            Travel travel = system.finishTravel(txtEmail.getText(), txtFinishStation.getText(), date);
            JOptionPane.showMessageDialog(this, "Viagem encerrada.\n"
                    + "Duração: " + travel.getDurationInMinutes() + " minutos\n"
                    + "Valor cobrado: " + String.format("R$ %.2f", travel.getPrice()));
            txtFinishStation.setText("");
            txtFinishDate.setText("");
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, INVALID_DATE_MESSAGE);
        } catch (GiroBluException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void showStatement() {
        try {
            List<StatementLine> lines = system.getStatement(txtEmail.getText());
            String text = "Extrato de " + txtEmail.getText() + "\n\n";
            if (lines.size() == 0) {
                text += "Nenhum lançamento.\n";
            }
            for (StatementLine line : lines) {
                String type = "Crédito";
                if (!line.isCredit()) {
                    type = "Débito";
                }
                text += DateInput.format(line.getDateTime())
                        + " | " + line.getDescription()
                        + " | " + type + ": " + String.format("R$ %.2f", Math.abs(line.getValue()))
                        + " | Saldo: " + String.format("R$ %.2f", line.getBalanceAfter())
                        + "\n";
            }
            txaResult.setText(text);
        } catch (GiroBluException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
}
