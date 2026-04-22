import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ToDoListApp extends JFrame {
    private DefaultListModel<String> listModel;
    private JList<String> lista;
    private JTextField itemdod;
    private JButton dodaj;
    private JButton usun;
    private JLabel counterLabel;
    public ToDoListApp() {
        setTitle("Menedżzer Zadań (To-Do List)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        setPreferredSize(new Dimension(400, 500));
        JPanel inputPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        itemdod = new JTextField(20);
        itemdod.setName("itemInput");
        dodaj = new JButton("Dodaj");
        dodaj.setName("addButton");
        inputPanel.add(itemdod);
        inputPanel.add(dodaj);
        add(inputPanel, BorderLayout.NORTH);
        listModel = new DefaultListModel<>();
        lista = new JList<>(listModel);
        lista.setName("itemsList");
        lista.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(lista);
        scrollPane.setPreferredSize(new Dimension(380, 350));
        add(scrollPane, BorderLayout.CENTER);
        JPanel southPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        southPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        usun = new JButton("Usuń zaznaczone");
        usun.setName("usun");
        counterLabel = new JLabel("Zadań: 0");
        southPanel.add(usun);
        southPanel.add(counterLabel);
        add(southPanel, BorderLayout.SOUTH);
        dodaj.addActionListener(e -> addTask());
        usun.addActionListener(e -> deleteSelectedTask());
        itemdod.addActionListener(e -> addTask());
        lista.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    deleteSelectedTask();
                }
            }
        });
        pack();
        setLocationRelativeTo(null);
        updateCounter();
    }
    private void addTask() {
        String text = itemdod.getText().trim();
        if (text.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pole nie może być puste!", "Błąd", JOptionPane.ERROR_MESSAGE);
            return;
        }
        listModel.addElement(text);
        itemdod.setText("");
        lista.setSelectedIndex(listModel.getSize() - 1);
        updateCounter();
        lista.ensureIndexIsVisible(lista.getSelectedIndex());
    }private void deleteSelectedTask() {
        int idx = lista.getSelectedIndex();
        if (idx >= 0) {
            listModel.removeElementAt(idx);
            updateCounter();
        } else {
            JOptionPane.showMessageDialog(this, "Zaznacz zadaniee do usunięcia!", "Informacja", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    private void updateCounter() {
        counterLabel.setText("Zadań: " + listModel.getSize());
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ToDoListApp().setVisible(true);
        });
    }
}
