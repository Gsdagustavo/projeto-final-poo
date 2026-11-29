package com.gsdagustavo;

import com.gsdagustavo.file.StationPersistence;
import com.gsdagustavo.file.UserPersistence;
import com.gsdagustavo.model.system.GiroBluSystem;
import com.gsdagustavo.view.MainUi;

import javax.swing.JOptionPane;
import java.io.IOException;

public class Main {
    static void main() {
        try {
            GiroBluSystem system = new GiroBluSystem(StationPersistence.load(), UserPersistence.load());
            new MainUi(system).setVisible(true);
        } catch (IOException | ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null, "Erro ao carregar os dados: " + e.getMessage());
        }
    }
}
