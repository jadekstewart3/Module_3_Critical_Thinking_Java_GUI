import java.awt.BorderLayout;
import javax.swing.BorderFactory;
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

public class Menu {
  public static void main(String[] args){
  SwingUtilities.invokeLater(() -> {
  // set up the main window
  JFrame frame = new JFrame("Main Menu");
  frame.setSize(600, 400);
  frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

  JPanel mainPanel = new JPanel(new BorderLayout());
  mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
  frame.setContentPane(mainPanel);

  // the text box, wrapped in a scroll pane
  JTextArea textArea = new JTextArea(5, 30);
  frame.add(new JScrollPane(textArea), BorderLayout.CENTER);
  
  //generate first green hue and store in a variable
  ColorSelector colorSelector = new ColorSelector();
  Color initialGreen = colorSelector.generateGreen();
  
  //create datetime object
  CurrentDateTime dateTime = new CurrentDateTime();

  UserInputWriter writer = new UserInputWriter();


  // the menu bar, one menu, and its items
  JMenuBar menuBar = new JMenuBar();
  JMenu menu = new JMenu("Main Menu");
  
  JMenuItem dateTimeItem = new JMenuItem("Show Date and Time");
  JMenuItem userInputItem = new JMenuItem("Save text to file");
  JMenuItem colorSelectItem = new JMenuItem("Change Background color" +  colorSelector.toHex(initialGreen));
  colorSelectItem.setOpaque(true);
  colorSelectItem.setBackground(initialGreen);
  JMenuItem exitItem = new JMenuItem("Exit");
  
  //what each menu item does
  dateTimeItem.addActionListener(e -> textArea.setText(dateTime.dateTimeOutput()));

  userInputItem.addActionListener(e -> {
    String message = writer.saveToFile(textArea.getText());
  JOptionPane.showMessageDialog(frame, message);
  });

  colorSelectItem.addActionListener(e -> frame.getContentPane().setBackground(initialGreen));

  exitItem.addActionListener(e -> System.exit(0));

  menu.add(dateTimeItem);
  menu.add(userInputItem);
  menu.add(colorSelectItem);
  menu.add(exitItem);
  menuBar.add(menu);
  frame.setJMenuBar(menuBar);

  frame.setVisible(true);
    });
  }
}