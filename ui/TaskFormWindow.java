package ui;

import controller.TaskManager;
import model.AbstractTask;
import model.Task;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class TaskFormWindow extends JFrame {
    private TaskManager taskManager;
    private MainWindow mainWindow;

    private JTextField idField;
    private JTextField nameField;
    private JTextArea descriptionArea;
    private JComboBox<AbstractTask.Status> statusComboBox;

    public TaskFormWindow(TaskManager taskManager, MainWindow mainWindow) {
        this.taskManager = taskManager;
        this.mainWindow = mainWindow;

        setTitle("Add New Task");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initComponents();
    }

    private void initComponents() {
        JPanel panel = new JPanel(new GridLayout(5, 2, 5, 5));

        panel.add(new JLabel("Task ID:"));
        idField = new JTextField(String.valueOf(taskManager.getNextTaskId()));
        idField.setEditable(false);
        panel.add(idField);

        panel.add(new JLabel("Task Name:"));
        nameField = new JTextField();
        panel.add(nameField);

        panel.add(new JLabel("Task Description:"));
        descriptionArea = new JTextArea(3, 20);
        panel.add(new JScrollPane(descriptionArea));

        panel.add(new JLabel("Status:"));
        statusComboBox = new JComboBox<>(AbstractTask.Status.values());
        statusComboBox.setSelectedItem(AbstractTask.Status.NOT_STARTED);
        panel.add(statusComboBox);

        JButton saveButton = new JButton("Save Task");
        saveButton.addActionListener((ActionEvent e) -> saveTask());

        panel.add(new JLabel());
        panel.add(saveButton);

        add(panel);
    }

    private void saveTask() {
        String name = nameField.getText().trim();
        String description = descriptionArea.getText().trim();

        if (name.isEmpty() || description.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name and Description cannot be empty.");
            return;
        }

        int taskId = Integer.parseInt(idField.getText());
        AbstractTask.Status status = (AbstractTask.Status) statusComboBox.getSelectedItem();

        Task newTask = new Task(taskId, name, description, status);
        taskManager.addTask(newTask);

        mainWindow.refreshTable();
        dispose();
    }
}
