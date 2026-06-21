import javax.swing.*;

class SimpleGUI {
    public static void main(String[] args) {

        // Create window
        JFrame frame = new JFrame("My First GUI");
        frame.setSize(350, 180);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        // Text field
        JTextField textField = new JTextField();
        textField.setBounds(20, 20, 180, 30);

        // Button
        JButton button = new JButton("Greet");
        button.setBounds(210, 20, 100, 30);

        // Label
        JLabel label = new JLabel("Enter your name above.");
        label.setBounds(20, 70, 300, 30);

        // Button action
        button.addActionListener(e -> {
            String name = textField.getText();

            if (name.isEmpty()) {
                label.setText("Please enter a name.");
            } else {
                label.setText("Hello, " + name + "!");
            }
        });

        // Add components to frame
        frame.add(textField);
        frame.add(button);
        frame.add(label);

        // Show window
        frame.setVisible(true);
    }
}