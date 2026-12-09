import javax.swing.*;
import java.awt.*;

public class TodoApp extends JFrame {

    private DefaultListModel<Task> listModel = new DefaultListModel<>();
    private JList<Task> taskList = new JList<>(listModel);

    private JTextField titleField = new JTextField(15);
    private JTextField extraField = new JTextField(12);
    private JComboBox<String> typeBox =
            new JComboBox<>(new String[]{"Study", "Work", "Personal"});
    private JLabel extraLabel = new JLabel("Subject:");

    public TodoApp() {
        setTitle("My To-Do List");
        setSize(650, 420);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        // ---------- উপরের অংশ: Task যোগ করার form ----------
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("Type:"));
        top.add(typeBox);
        top.add(new JLabel("Title:"));
        top.add(titleField);
        top.add(extraLabel);
        top.add(extraField);
        JButton addBtn = new JButton("Add");
        top.add(addBtn);
        add(top, BorderLayout.NORTH);

        // ---------- মাঝের অংশ: Task list ----------
        taskList.setFont(new Font("SansSerif", Font.PLAIN, 15));
        taskList.setCellRenderer(new TaskRenderer());
        add(new JScrollPane(taskList), BorderLayout.CENTER);

        // ---------- নিচের অংশ: বোতাম ----------
        JPanel bottom = new JPanel();
        JButton doneBtn = new JButton("Mark Done / Undo");
        JButton deleteBtn = new JButton("Delete");
        bottom.add(doneBtn);
        bottom.add(deleteBtn);
        add(bottom, BorderLayout.SOUTH);

        // Type বদলালে label বদলাবে
        typeBox.addActionListener(e -> updateExtraLabel());

        addBtn.addActionListener(e -> addTask());
        titleField.addActionListener(e -> addTask()); // Enter চাপলেও add হবে
        doneBtn.addActionListener(e -> toggleDone());
        deleteBtn.addActionListener(e -> deleteTask());
    }

    private void updateExtraLabel() {
        String type = (String) typeBox.getSelectedItem();
        if (type.equals("Study")) extraLabel.setText("Subject:");
        else if (type.equals("Work")) extraLabel.setText("Deadline:");
        else extraLabel.setText("Note:");
    }

    private void addTask() {
        String title = titleField.getText().trim();
        String extra = extraField.getText().trim();

        if (title.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please write a title!");
            return;
        }
        if (extra.isEmpty()) extra = "-";

        // Polymorphism: parent type (Task) এর variable এ child object
        Task task;
        String type = (String) typeBox.getSelectedItem();
        if (type.equals("Study")) task = new StudyTask(title, extra);
        else if (type.equals("Work")) task = new WorkTask(title, extra);
        else task = new PersonalTask(title, extra);

        listModel.addElement(task);
        titleField.setText("");
        extraField.setText("");
        titleField.requestFocus();
    }

    private void toggleDone() {
        int index = taskList.getSelectedIndex();
        if (index == -1) {
            JOptionPane.showMessageDialog(this, "Select a task first!");
            return;
        }
        Task t = listModel.get(index);
        t.setDone(!t.isDone());
        taskList.repaint();
    }

    private void deleteTask() {
        int index = taskList.getSelectedIndex();
        if (index == -1) {
            JOptionPane.showMessageDialog(this, "Select a task first!");
            return;
        }
        listModel.remove(index);
    }

    // List এ প্রতিটি Task কেমন দেখাবে (type অনুযায়ী আলাদা রং)
    private static class TaskRenderer extends DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value,
                int index, boolean isSelected, boolean cellHasFocus) {
            super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            Task t = (Task) value;
            setText(t.toString()); // Polymorphism: যে object, তার নিজের toString চলবে

            if (!isSelected) {
                if (t.isDone()) setForeground(Color.GRAY);
                else if (t.getType().equals("Study")) setForeground(new Color(0, 90, 170));
                else if (t.getType().equals("Work")) setForeground(new Color(170, 60, 0));
                else setForeground(new Color(0, 120, 60));
            }
            return this;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TodoApp().setVisible(true));
    }
}
