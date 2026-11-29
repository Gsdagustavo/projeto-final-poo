package com.gsdagustavo.view;

import com.gsdagustavo.model.exception.GiroBluException;
import com.gsdagustavo.model.report.BillingReport;
import com.gsdagustavo.model.report.BillingReportLine;
import com.gsdagustavo.model.system.GiroBluSystem;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import java.awt.FlowLayout;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class BillingUi extends JFrame {
    private GiroBluSystem system;

    private JTextField txtStartDate = new JTextField(8);
    private JTextField txtEndDate = new JTextField(8);
    private JButton btnReport = new JButton("Consultar");
    private JTextArea txaResult = new JTextArea(12, 48);

    private JButton btnBack = new JButton("Voltar");

    public BillingUi(GiroBluSystem system) {
        super("Faturamento");
        this.system = system;

        txaResult.setEditable(false);

        JPanel pnlPeriod = new JPanel();
        pnlPeriod.add(new JLabel("Data inicial:"));
        pnlPeriod.add(txtStartDate);
        pnlPeriod.add(new JLabel("Data final:"));
        pnlPeriod.add(txtEndDate);
        pnlPeriod.add(new JLabel("(Data: " + DateInput.DATE_PATTERN + ")"));
        pnlPeriod.add(btnReport);

        setLayout(new FlowLayout());
        add(pnlPeriod);
        add(new JScrollPane(txaResult));
        add(btnBack);

        btnReport.addActionListener(e -> showReport());
        btnBack.addActionListener(e -> setVisible(false));

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(560, 380);
    }

    private void showReport() {
        try {
            LocalDate startDate = DateInput.parseDate(txtStartDate.getText());
            LocalDate endDate = DateInput.parseDate(txtEndDate.getText());
            BillingReport report = system.getBillingReport(startDate, endDate);

            String text = "Faturamento de " + DateInput.format(report.getStartDate())
                    + " a " + DateInput.format(report.getEndDate()) + "\n\n";
            if (report.getLines().size() == 0) {
                text += "Nenhuma viagem encerrada no período.\n";
            }
            for (BillingReportLine line : report.getLines()) {
                text += line.getVehicleTypeName()
                        + " | Viagens: " + line.getTravelCount()
                        + " | Arrecadado: " + String.format("R$ %.2f", line.getTotalAmount())
                        + "\n";
            }
            text += "\nTotal | Viagens: " + report.getTotalTravelCount()
                    + " | Arrecadado: " + String.format("R$ %.2f", report.getTotalAmount())
                    + "\n";
            txaResult.setText(text);
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, "Data inválida.");
        } catch (GiroBluException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
}
