import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Map;

public class TagExtractorGUI extends JFrame {

    private JTextArea outputArea;
    private JLabel fileLabel;
    private File textFile;
    private File stopWordFile;

    public TagExtractorGUI() {
        setTitle("Tag / Keyword Extractor");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        buildGUI();
    }

    private void buildGUI() {
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new FlowLayout());

        JButton chooseTextButton = new JButton("Choose Text File");
        JButton chooseStopButton = new JButton("Choose Stop Word File");
        JButton extractButton = new JButton("Extract Tags");
        JButton saveButton = new JButton("Save Output");

        fileLabel = new JLabel("No file selected");

        chooseTextButton.addActionListener(this::chooseTextFile);
        chooseStopButton.addActionListener(this::chooseStopFile);
        extractButton.addActionListener(this::extractTags);
        saveButton.addActionListener(this::saveOutput);

        topPanel.add(chooseTextButton);
        topPanel.add(chooseStopButton);
        topPanel.add(extractButton);
        topPanel.add(saveButton);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);

        add(topPanel, BorderLayout.NORTH);
        add(fileLabel, BorderLayout.SOUTH);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void chooseTextFile(ActionEvent e) {
        JFileChooser chooser = new JFileChooser();
        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            textFile = chooser.getSelectedFile();
            fileLabel.setText("Selected text file: " + textFile.getName());
        }
    }

    private void chooseStopFile(ActionEvent e) {
        JFileChooser chooser = new JFileChooser();
        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            stopWordFile = chooser.getSelectedFile();
        }
    }

    private void extractTags(ActionEvent e) {
        if (textFile == null || stopWordFile == null) {
            JOptionPane.showMessageDialog(this,
                    "Please select BOTH a text file and a stop word file.",
                    "Missing File",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Map<String, Integer> freqMap = TagExtractor.processFiles(textFile, stopWordFile);

            outputArea.setText("");
            freqMap.forEach((word, count) ->
                    outputArea.append(word + ": " + count + "\n"));

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this,
                    "Error reading files: " + ex.getMessage(),
                    "File Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void saveOutput(ActionEvent e) {
        if (outputArea.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "No output to save.",
                    "Error",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        JFileChooser chooser = new JFileChooser();
        int result = chooser.showSaveDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            File saveFile = chooser.getSelectedFile();

            try (FileWriter writer = new FileWriter(saveFile)) {
                writer.write(outputArea.getText());
                JOptionPane.showMessageDialog(this,
                        "File saved successfully.");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this,
                        "Error saving file: " + ex.getMessage(),
                        "Save Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}