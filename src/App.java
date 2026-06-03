import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class App {
    public static void main(String[] args) throws Exception {
        JFrame frame = new JFrame("Simple Form");
		frame.setSize(300,400);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setLayout(new GridLayout(4, 2, 10, 10));
		JLabel nameLabel = new JLabel("Name:");
    	JTextField nameField = new JTextField();
    	JLabel emailLabel = new JLabel("Email:");
    	JTextField emailField = new JTextField();
    	JButton submitButton = new JButton("Submit");
    	JButton resetButton = new JButton("Reset");

        frame.add(nameLabel);
        frame.add(nameField);
        frame.add(emailLabel);
        frame.add(emailField);
        frame.add(submitButton);
        frame.add(resetButton);
        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText();
                String email = emailField.getText();
                request client = new request();
                try {
                    String response = client.enviarDados(name, email);
                    JOptionPane.showMessageDialog(frame, "Resposta do servidor:\n" + response);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, "Erro ao enviar: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        frame.setVisible(true);
    }
    

}

