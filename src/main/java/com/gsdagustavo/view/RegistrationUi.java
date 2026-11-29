package com.gsdagustavo.view;

import com.gsdagustavo.model.exception.GiroBluException;
import com.gsdagustavo.model.subscription.MonthlySubscription;
import com.gsdagustavo.model.subscription.SingleSubscription;
import com.gsdagustavo.model.subscription.StudentSubscription;
import com.gsdagustavo.model.subscription.Subscription;
import com.gsdagustavo.model.system.GiroBluSystem;
import com.gsdagustavo.model.vehicle.ElectricBicycle;
import com.gsdagustavo.model.vehicle.ElectricScooter;
import com.gsdagustavo.model.vehicle.MechanicalBicycle;
import com.gsdagustavo.model.vehicle.Vehicle;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.GridLayout;

public class RegistrationUi extends JFrame {
    private GiroBluSystem system;

    private JTextField txtStationName = new JTextField(12);
    private JTextField txtStationVacancies = new JTextField(4);
    private JButton btnRegisterStation = new JButton("Cadastrar estação");

    private JTextField txtVehicleCode = new JTextField(6);
    private JTextField txtVehicleModel = new JTextField(10);
    private JTextField txtVehicleStation = new JTextField(10);
    private JTextField txtVehicleBattery = new JTextField(4);
    private JButton btnRegisterMechanicalBicycle = new JButton("Cadastrar bicicleta mecânica");
    private JButton btnRegisterElectricBicycle = new JButton("Cadastrar bicicleta elétrica");
    private JButton btnRegisterElectricScooter = new JButton("Cadastrar patinete elétrico");

    private JTextField txtUserName = new JTextField(10);
    private JTextField txtUserEmail = new JTextField(12);
    private JComboBox<Subscription> cmbUserPlan = new JComboBox<>();
    private JButton btnRegisterUser = new JButton("Cadastrar usuário");

    private JButton btnBack = new JButton("Voltar");

    public RegistrationUi(GiroBluSystem system) {
        super("Cadastros");
        this.system = system;

        cmbUserPlan.addItem(new SingleSubscription());
        cmbUserPlan.addItem(new MonthlySubscription());
        cmbUserPlan.addItem(new StudentSubscription());

        final var pnlStation = new JPanel(new GridLayout(0, 2, 5, 5));
        pnlStation.setBorder(BorderFactory.createTitledBorder("Estação"));
        pnlStation.add(new JLabel("Nome:"));
        pnlStation.add(txtStationName);
        pnlStation.add(new JLabel("Vagas:"));
        pnlStation.add(txtStationVacancies);
        pnlStation.add(new JLabel());
        pnlStation.add(btnRegisterStation);

        final var pnlVehicleFields = new JPanel(new GridLayout(0, 2, 5, 5));
        pnlVehicleFields.add(new JLabel("Código:"));
        pnlVehicleFields.add(txtVehicleCode);
        pnlVehicleFields.add(new JLabel("Modelo:"));
        pnlVehicleFields.add(txtVehicleModel);
        pnlVehicleFields.add(new JLabel("Estação:"));
        pnlVehicleFields.add(txtVehicleStation);
        pnlVehicleFields.add(new JLabel("Bateria (%):"));
        pnlVehicleFields.add(txtVehicleBattery);

        final var pnlVehicleButtons = new JPanel(new GridLayout(1, 3, 5, 5));
        pnlVehicleButtons.add(btnRegisterMechanicalBicycle);
        pnlVehicleButtons.add(btnRegisterElectricBicycle);
        pnlVehicleButtons.add(btnRegisterElectricScooter);

        final var pnlVehicle = new JPanel(new BorderLayout(5, 5));
        pnlVehicle.setBorder(BorderFactory.createTitledBorder("Veículo"));
        pnlVehicle.add(pnlVehicleFields, BorderLayout.CENTER);
        pnlVehicle.add(pnlVehicleButtons, BorderLayout.SOUTH);

        final var pnlUser = new JPanel(new GridLayout(0, 2, 5, 5));
        pnlUser.setBorder(BorderFactory.createTitledBorder("Usuário"));
        pnlUser.add(new JLabel("Nome:"));
        pnlUser.add(txtUserName);
        pnlUser.add(new JLabel("E-mail:"));
        pnlUser.add(txtUserEmail);
        pnlUser.add(new JLabel("Plano:"));
        pnlUser.add(cmbUserPlan);
        pnlUser.add(new JLabel());
        pnlUser.add(btnRegisterUser);

        final var pnlBack = new JPanel();
        pnlBack.add(btnBack);

        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));
        add(pnlStation);
        add(pnlVehicle);
        add(pnlUser);
        add(pnlBack);

        btnRegisterStation.addActionListener(e -> registerStation());
        btnRegisterMechanicalBicycle.addActionListener(e -> registerMechanicalBicycle());
        btnRegisterElectricBicycle.addActionListener(e -> registerElectricBicycle());
        btnRegisterElectricScooter.addActionListener(e -> registerElectricScooter());
        btnRegisterUser.addActionListener(e -> registerUser());
        btnBack.addActionListener(e -> setVisible(false));

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        pack();
    }

    private void registerStation() {
        try {
            final var vacancies = Integer.parseInt(txtStationVacancies.getText());
            system.registerStation(txtStationName.getText(), vacancies);
            JOptionPane.showMessageDialog(this, "Estação cadastrada com sucesso.");
            txtStationName.setText("");
            txtStationVacancies.setText("");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "A quantidade de vagas deve ser um número inteiro.");
        } catch (GiroBluException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void registerMechanicalBicycle() {
        try {
            registerVehicle(new MechanicalBicycle(txtVehicleCode.getText(), txtVehicleModel.getText()));
        } catch (GiroBluException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void registerElectricBicycle() {
        try {
            final var battery = readBattery();
            registerVehicle(new ElectricBicycle(txtVehicleCode.getText(), txtVehicleModel.getText(), battery));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "A bateria deve ser um número inteiro entre 0 e 100.");
        } catch (GiroBluException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void registerElectricScooter() {
        try {
            final var battery = readBattery();
            registerVehicle(new ElectricScooter(txtVehicleCode.getText(), txtVehicleModel.getText(), battery));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "A bateria deve ser um número inteiro entre 0 e 100.");
        } catch (GiroBluException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private int readBattery() {
        return Integer.parseInt(txtVehicleBattery.getText());
    }

    private void registerVehicle(Vehicle vehicle) {
        system.registerVehicle(vehicle, txtVehicleStation.getText());
        JOptionPane.showMessageDialog(this, vehicle.getTypeName() + " cadastrado(a) com sucesso.");
        txtVehicleCode.setText("");
        txtVehicleModel.setText("");
        txtVehicleBattery.setText("");
    }

    private void registerUser() {
        try {
            final var plan = (Subscription) cmbUserPlan.getSelectedItem();
            system.registerUser(txtUserName.getText(), txtUserEmail.getText(), plan);
            JOptionPane.showMessageDialog(this, "Usuário cadastrado com sucesso.");
            txtUserName.setText("");
            txtUserEmail.setText("");
        } catch (GiroBluException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
}
