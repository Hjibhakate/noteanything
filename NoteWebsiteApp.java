import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class NoteWebsiteApp extends JFrame {

    private JTextArea textArea;
    private JButton saveButton, loadButton;

    public NoteWebsiteApp() {
        setTitle("Simple Note Website");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the window

        textArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(textArea);

        saveButton = new JButton("Save Note");
        loadButton = new JButton("Load Note");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(saveButton);
        buttonPanel.add(loadButton);

        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        // Save button action
        saveButton.addActionListener(e -> saveNote());

        // Load button action
        loadButton.addActionListener(e -> loadNote());
    }

    private void saveNote() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save Note");
        int result = fileChooser.showSaveDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            File fileToSave = fileChooser.getSelectedFile();

            try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileToSave))) {
                writer.write(textArea.getText());
                JOptionPane.showMessageDialog(this, "Note saved successfully.");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error saving note: " + ex.getMessage());
            }
        }
    }

    private void loadNote() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Open Note");
        int result = fileChooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            File fileToOpen = fileChooser.getSelectedFile();

            try (BufferedReader reader = new BufferedReader(new FileReader(fileToOpen))) {
                textArea.setText("");
                String line;
                while ((line = reader.readLine()) != null) {
                    textArea.append(line + "\n");
                }
                JOptionPane.showMessageDialog(this, "Note loaded successfully.");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error loading note: " + ex.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new NoteWebsiteApp().setVisible(true);
        });
    }
}
