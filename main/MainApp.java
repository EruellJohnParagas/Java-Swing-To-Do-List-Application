package main;

import controller.TaskManager;
import ui.MainWindow;

import javax.swing.SwingUtilities;

public class MainApp {
    public static void main(String[] args) {
        TaskManager taskManager = new TaskManager();

        SwingUtilities.invokeLater(() -> {
            MainWindow mainWindow = new MainWindow(taskManager);
            mainWindow.setVisible(true);
        });
    }
}
