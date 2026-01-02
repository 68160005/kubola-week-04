import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Lab04_4 {
    public static void main(String[] args){
    JFrame f = new JFrame();
    f.setTitle("Hello Program: Metchanut Sonnikon 68160005 n02");
    f.setSize(500, 300);
    f.setLayout(new FlowLayout());

    JTextField midbox = new JTextField(5);
    JTextField finbox = new JTextField(5);
    JTextField hwbox = new JTextField(5);
    JButton b1 = new JButton("Grade");
    JLabel label1 = new JLabel();

    b1.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            String str1 = midbox.getText().toString();
            String str2 = midbox.getText().toString();
            String str3 = midbox.getText().toString();
            double mid = Double.parseDouble(str1);
            double fin = Double.parseDouble(str2);
            double hw = Double.parseDouble(str3);
            double total = mid + fin + hw;
            char grade;
            if (total >= 80)
                grade = 'A';
            else if (total >= 70)
                grade = 'B';
            else if (total >= 60)
                grade = 'C';
            else if (total >= 50)
                grade = 'D';
            else grade = 'F';

            label1.setText(" " + grade);

        }
    });
    f.add(midbox);
    f.add(finbox);
    f.add(hwbox);
    f.add(b1);
    f.add(label1);
    f.setVisible(true);
    }
}


