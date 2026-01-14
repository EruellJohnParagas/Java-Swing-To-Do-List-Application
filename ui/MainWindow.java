package ui;

import controller.TaskManager;
import model.AbstractTask;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;

public class MainWindow extends JFrame {
    private TaskManager taskManager;
    private JTable taskTable;
    private DefaultTableModel tableModel;
    private TaskFormWindow taskFormWindow;

    public MainWindow(TaskManager taskManager) {
        this.taskManager = taskManager;
        setTitle("To-Do List");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initComponents();
    }

    private void initComponents() {
        tableModel = new DefaultTableModel(new Object[]{"Task ID", "Task Name", "Task Description", "Status"}, 0);
        taskTable = new JTable(tableModel);

        JButton addButton = new JButton("Add Task");
        addButton.addActionListener((ActionEvent e) -> {
            if (taskFormWindow == null || !taskFormWindow.isDisplayable()) {
                taskFormWindow = new TaskFormWindow(taskManager, this);
                taskFormWindow.setVisible(true);
            } else {
                taskFormWindow.toFront();
            }
        });

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(new JScrollPane(taskTable), BorderLayout.CENTER);
        panel.add(addButton, BorderLayout.NORTH);

        add(panel);
    }

    public void refreshTable() {
        tableModel.setRowCount(0);
        for (AbstractTask task : taskManager.getTasks()) {
            tableModel.addRow(new Object[]{
                    task.getTaskId(),
                    task.getTaskName(),
                    task.getTaskDescription(),
                    task.getStatus()
            });
        }
    }
}
