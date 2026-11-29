package com.gsdagustavo.view;

import com.gsdagustavo.model.exception.GiroBluException;
import com.gsdagustavo.model.system.GiroBluSystem;
import com.gsdagustavo.model.vehicle.Vehicle;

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
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.List;

public class FleetUi extends JFrame {
    private GiroBluSystem system;

    private JTextField txtVehicleCode = new JTextField(8);
    private JButton btnSendToMaintenance = new JButton("Enviar para manutenção");
    private JButton btnReturnFromMaintenance = new JButton("Retornar da manutenção");
    private JButton btnRechargeBattery = new JButton("Recarregar bateria");

    private JTextField txtStation = new JTextField(12);
    private JButton btnAvailableVehicles = new JButton("Consultar disponíveis");
    private JTextArea txaResult = new JTextArea(12, 58);

    private JButton btnBack = new JButton("Voltar");

    public FleetUi(GiroBluSystem system) {
        super("Frota");
        this.system = system;

        txaResult.setEditable(false);

        JPanel pnlVehicleCode = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlVehicleCode.add(new JLabel("Código do veículo:"));
        pnlVehicleCode.add(txtVehicleCode);

        JPanel pnlVehicleButtons = new JPanel(new GridLayout(1, 3, 5, 5));
        pnlVehicleButtons.add(btnSendToMaintenance);
        pnlVehicleButtons.add(btnReturnFromMaintenance);
        pnlVehicleButtons.add(btnRechargeBattery);

        JPanel pnlVehicle = new JPanel(new BorderLayout(5, 5));
        pnlVehicle.setBorder(BorderFactory.createTitledBorder("Veículo"));
        pnlVehicle.add(pnlVehicleCode, BorderLayout.NORTH);
        pnlVehicle.add(pnlVehicleButtons, BorderLayout.CENTER);

        JPanel pnlStation = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlStation.setBorder(BorderFactory.createTitledBorder("Veículos disponíveis"));
        pnlStation.add(new JLabel("Estação:"));
        pnlStation.add(txtStation);
        pnlStation.add(btnAvailableVehicles);

        JPanel pnlTop = new JPanel(new BorderLayout(5, 5));
        pnlTop.add(pnlVehicle, BorderLayout.NORTH);
        pnlTop.add(pnlStation, BorderLayout.CENTER);

        JPanel pnlBack = new JPanel();
        pnlBack.add(btnBack);

        setLayout(new BorderLayout(5, 5));
        add(pnlTop, BorderLayout.NORTH);
        add(new JScrollPane(txaResult), BorderLayout.CENTER);
        add(pnlBack, BorderLayout.SOUTH);

        btnSendToMaintenance.addActionListener(e -> sendToMaintenance());
        btnReturnFromMaintenance.addActionListener(e -> returnFromMaintenance());
        btnRechargeBattery.addActionListener(e -> rechargeBattery());
        btnAvailableVehicles.addActionListener(e -> showAvailableVehicles());
        btnBack.addActionListener(e -> setVisible(false));

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        pack();
    }

    private void sendToMaintenance() {
        try {
            system.sendVehicleToMaintenance(txtVehicleCode.getText());
            JOptionPane.showMessageDialog(this, "Veículo enviado para manutenção.");
        } catch (GiroBluException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void returnFromMaintenance() {
        try {
            system.returnVehicleFromMaintenance(txtVehicleCode.getText());
            JOptionPane.showMessageDialog(this, "Veículo devolvido à operação.");
        } catch (GiroBluException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void rechargeBattery() {
        try {
            system.rechargeVehicleBattery(txtVehicleCode.getText());
            JOptionPane.showMessageDialog(this, "Bateria recarregada para 100%.");
        } catch (GiroBluException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void showAvailableVehicles() {
        try {
            List<Vehicle> vehicles = system.getAvailableVehicles(txtStation.getText());
            String text = "Veículos disponíveis em " + txtStation.getText() + "\n\n";
            if (vehicles.size() == 0) {
                text += "Nenhum veículo disponível.\n";
            }
            for (Vehicle vehicle : vehicles) {
                text += vehicle.getDescription() + "\n";
            }
            txaResult.setText(text);
        } catch (GiroBluException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
}
