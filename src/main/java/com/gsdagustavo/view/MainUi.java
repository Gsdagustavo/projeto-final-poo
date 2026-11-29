package com.gsdagustavo.view;

import com.gsdagustavo.file.StationPersistence;
import com.gsdagustavo.file.UserPersistence;
import com.gsdagustavo.model.system.GiroBluSystem;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import java.awt.GridLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;

public class MainUi extends JFrame {
    private GiroBluSystem system;

    private JLabel lblTitle = new JLabel("Painel de operação", SwingConstants.CENTER);
    private JButton btnRegistration = new JButton("Cadastros");
    private JButton btnUser = new JButton("Usuário");
    private JButton btnFleet = new JButton("Frota");
    private JButton btnBilling = new JButton("Faturamento");

    public MainUi(GiroBluSystem system) {
        super("GiroBlu");
        this.system = system;

        setLayout(new GridLayout(0, 1, 5, 5));
        add(lblTitle);
        add(btnRegistration);
        add(btnUser);
        add(btnFleet);
        add(btnBilling);

        btnRegistration.addActionListener(e -> new RegistrationUi(system).setVisible(true));
        btnUser.addActionListener(e -> new UserUi(system).setVisible(true));
        btnFleet.addActionListener(e -> new FleetUi(system).setVisible(true));
        btnBilling.addActionListener(e -> new BillingUi(system).setVisible(true));

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                try {
                    StationPersistence.save(system.getStations());
                    UserPersistence.save(system.getUsers());
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(MainUi.this, "Erro ao salvar os dados: " + ex.getMessage());
                }
            }
        });

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(220, 220);
    }
}
