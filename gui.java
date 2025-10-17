import javax.swing.*;

public class gui {
    public static void main(String[] args) {
        // Always run Swing code on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            // Create frame
            JFrame frame = new JFrame("My First GUI");
            frame.setSize(300, 150);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(null); // absolute positioning

            // Text field
            JTextField textField = new JTextField();
            textField.setBounds(20, 20, 150, 25);

            // Button
            JButton button = new JButton("Click Me");
            button.setBounds(180, 20, 90, 25);

            // Label
            JLabel label = new JLabel("Hello!");
            label.setBounds(20, 60, 250, 25);

            // Action: update label on button click
            button.addActionListener(_ -> {
                String name = textField.getText().trim();
                if (name.isEmpty()) {
                    label.setText("Please enter your name!");
                } else {
                    label.setText("Hello, " + name + "!");
                }
            });

            // Add components
            frame.add(textField);
            frame.add(button);
            frame.add(label);

            // Make frame visible (after adding components)
            frame.setVisible(true);
        });
    }
}
