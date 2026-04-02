public class Main {
    public static void main(String[] args) {
        // Always start Swing apps on the Event Dispatch Thread
        javax.swing.SwingUtilities.invokeLater(() -> {
            TagExtractorGUI gui = new TagExtractorGUI();
            gui.setVisible(true);
        });
    }
}