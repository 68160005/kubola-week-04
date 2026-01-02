import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Lab04_3 {
    public static void main(String[] args){
        JFrame f = new JFrame();
        f.setTitle("Hello Program: Metchanut Sonnikon 68160005 n02");
        f.setSize(500, 300);
        //f.setLayout(new FlowLayout());

        JPanel p1 = new JPanel();
        p1.setBackground(new Color(222, 153, 151));

        JPanel p2 = new JPanel();
        p2.setBackground(new Color(129, 255, 25));

        JLabel label1 = new JLabel();
        label1.setText("Enter name: ");
        p1.add(label1);

        JTextField nameBox = new JTextField(5);
        p1.add(nameBox);

        JLabel label2 = new JLabel();

        JButton b1 = new JButton();
        b1.setText("Send");
        b1.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = nameBox.getText();
                label2.setText("Hello " + name);
                //JOptionPane.showMessageDialog(null, "Hello " + name);

            }
        });
        f.add(b1);
        f.add(label2);

        f.add(p1,BorderLayout.CENTER);
        f.add(p2,BorderLayout.SOUTH);
        f.setVisible(true);
    }
}
