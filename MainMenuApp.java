import java.awt.BorderLayout;
import javax.swing.BorderFactory;
import javax.swing.Box;
import java.awt.Color;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

/** Creates and runs the application's main Swing window. */
public class MainMenuApp {
  /** Starts the application on the Swing event dispatch thread. */
  public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> {
      // Set up the main window.
      JFrame frame = new JFrame("User Interface");
      frame.setSize(600, 400);
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

      // Create a padded border layout panel for the window content.
      JPanel mainPanel = new JPanel(new BorderLayout());
      mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
      frame.setContentPane(mainPanel);

      // Put the text area inside a scroll pane so long text can be viewed.
      JTextArea textArea = new JTextArea(5, 30);
      frame.add(new JScrollPane(textArea), BorderLayout.CENTER);

      // Generate one green color when the window starts and keep it for the menu item.
      ColorSelector colorSelector = new ColorSelector();
      Color initialGreen = colorSelector.generateGreen();

      // Create helper objects for date/time and file-writing operations.
      CurrentDateTime dateTime = new CurrentDateTime();
      UserInputWriter writer = new UserInputWriter();

      // Create the menu bar, menu, and all menu items.
      JMenuBar menuBar = new JMenuBar();
      JMenu menu = new JMenu("Main Menu");

      JMenuItem dateTimeItem = new JMenuItem("Show Date and Time");
      JMenuItem userInputItem = new JMenuItem("Save text to file");
      JMenuItem colorSelectItem =
          new JMenuItem("Change Background color: " + colorSelector.toHex(initialGreen));

      // Make the color menu item visibly display the selected green.
      colorSelectItem.setOpaque(true);
      colorSelectItem.setBackground(initialGreen);
      JMenuItem exitItem = new JMenuItem("Exit");

      // Display the current formatted date and time in the text area.
      dateTimeItem.addActionListener(e -> textArea.setText(dateTime.dateTimeOutput()));

      // Save the text area contents, then tell the user whether it succeeded.
      userInputItem.addActionListener(e -> {
        String message = writer.saveToFile(textArea.getText());
        JOptionPane.showMessageDialog(frame, message);
      });

      // Apply the selected green color to the window content panel.
      colorSelectItem.addActionListener(e ->
          frame.getContentPane().setBackground(initialGreen));

      // End the application when the Exit menu item is selected.
      exitItem.addActionListener(e -> System.exit(0));

      // Assemble the menu and attach it to the frame.
      menu.add(dateTimeItem);
      menu.add(userInputItem);
      menu.add(colorSelectItem);
      menu.add(exitItem);
      menuBar.add(Box.createHorizontalGlue());
      menuBar.add(menu);
      menuBar.add(Box.createHorizontalGlue());
      frame.setJMenuBar(menuBar);

      // Show the completed window.
      frame.setVisible(true);
    });
  }
}