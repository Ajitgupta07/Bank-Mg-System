package bank.managment.system;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class Signup extends JFrame implements ActionListener {

    JRadioButton r1, r2, m1, m2, m3;
    JTextField textName, textFname, textEmail, textAdd, textCity, textPin, textState;
    JLabel label1, label2, label3;
    JDateChooser dateChooser;
    Random ran = new Random();

    long first4 = (ran.nextLong() % 9000L) + 1000L;
    String first = "" + Math.abs(first4);

    Signup() {
        super("APPLICATION FORM");

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(25, 10, 100, 100);
        add(image);

        label1 = new JLabel("APPLICATION NO. " + first);
        label1.setForeground(Color.BLACK);
        label1.setFont(new Font("Arial", Font.BOLD, 38));
        label1.setBounds(250, 10, 450, 40);
        add(label1);

        label2 = new JLabel("PAGE 1");
        label2.setFont(new Font("Arial", Font.BOLD, 28));
        label2.setForeground(Color.BLACK);
        label2.setBounds(330, 70, 600, 30);
        add(label2);

        label3 = new JLabel("PERSONAL DETAILS");
        label3.setFont(new Font("Arial", Font.BOLD, 28));
        label3.setForeground(Color.BLACK);
        label3.setBounds(290, 100, 600, 30);
        add(label3);

        JLabel labelName = new JLabel("Name:");
        labelName.setFont(new Font("Arial", Font.BOLD, 20));
        labelName.setBounds(100, 190, 100, 30);
        add(labelName);

        textName = new JTextField();
        textName.setFont(new Font("Arial", Font.BOLD, 14));
        textName.setBounds(200, 190, 400, 30);
        add(textName);

        JLabel labelfName = new JLabel("F Name:");
        labelfName.setFont(new Font("Arial", Font.BOLD, 20));
        labelfName.setBounds(100, 230, 200, 30);
        add(labelfName);

        textFname = new JTextField();
        textFname.setFont(new Font("Arial", Font.BOLD, 14));
        textFname.setBounds(200, 230, 400, 30);
        add(textFname);

        JLabel DOB = new JLabel("DATE OF BIRTH:");
        DOB.setFont(new Font("Arial", Font.BOLD, 20));
        DOB.setBounds(100, 270, 200, 30);
        add(DOB);

        dateChooser = new JDateChooser();
        dateChooser.setForeground(new Color(105, 105, 105));
        dateChooser.setBounds(300, 270, 300, 30);
        add(dateChooser);

        JLabel labelG = new JLabel("GENDER:");
        labelG.setFont(new Font("Arial", Font.BOLD, 20));
        labelG.setBounds(100, 310, 200, 30);
        add(labelG);

        r1 = new JRadioButton("Male");
        r1.setFont(new Font("Arial", Font.BOLD, 20));
        r1.setBackground(new Color(222, 225, 228));
        r1.setBounds(300, 310, 80, 30);
        add(r1);

        r2 = new JRadioButton("Female");
        r2.setFont(new Font("Arial", Font.BOLD, 20));
        r2.setBackground(new Color(222, 225, 228));
        r2.setBounds(450, 310, 100, 30);
        add(r2);

        // Gender group
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(r1);
        genderGroup.add(r2);

        JLabel labelEmail = new JLabel("Email Address:");
        labelEmail.setFont(new Font("Arial", Font.BOLD, 20));
        labelEmail.setBounds(100, 350, 200, 30);
        add(labelEmail);

        textEmail = new JTextField();
        textEmail.setFont(new Font("Arial", Font.BOLD, 14));
        textEmail.setBounds(250, 350, 400, 30);
        add(textEmail);

        JLabel labelMs = new JLabel("Marital Status:");
        labelMs.setFont(new Font("Arial", Font.BOLD, 20));
        labelMs.setBounds(100, 390, 200, 30);
        add(labelMs);

        m1 = new JRadioButton("Married");
        m1.setFont(new Font("Arial", Font.BOLD, 20));
        m1.setBackground(new Color(222, 225, 228));
        m1.setBounds(300, 390, 120, 30);
        add(m1);

        m2 = new JRadioButton("Unmarried");
        m2.setFont(new Font("Arial", Font.BOLD, 20));
        m2.setBackground(new Color(222, 225, 228));
        m2.setBounds(450, 390, 140, 30);
        add(m2);

        m3 = new JRadioButton("Other");
        m3.setFont(new Font("Arial", Font.BOLD, 20));
        m3.setBackground(new Color(222, 225, 228));
        m3.setBounds(610, 390, 80, 30);
        add(m3);

        // Marital group
        ButtonGroup maritalGroup = new ButtonGroup();
        maritalGroup.add(m1);
        maritalGroup.add(m2);
        maritalGroup.add(m3);

        JLabel labelAdd = new JLabel("Address:");
        labelAdd.setFont(new Font("Arial", Font.BOLD, 20));
        labelAdd.setBounds(100, 430, 200, 30);
        add(labelAdd);

        textAdd = new JTextField();
        textAdd.setFont(new Font("Arial", Font.BOLD, 14));
        textAdd.setBounds(250, 430, 400, 30);
        add(textAdd);

        JLabel labelCity = new JLabel("City:");
        labelCity.setFont(new Font("Arial", Font.BOLD, 20));
        labelCity.setBounds(100, 470, 200, 30);
        add(labelCity);

        textCity = new JTextField();
        textCity.setFont(new Font("Arial", Font.BOLD, 14));
        textCity.setBounds(250, 470, 400, 30);
        add(textCity);

        JLabel labelPin = new JLabel("PIN NO.:");
        labelPin.setFont(new Font("Arial", Font.BOLD, 20));
        labelPin.setBounds(100, 510, 200, 30);
        add(labelPin);

        textPin = new JTextField();
        textPin.setFont(new Font("Arial", Font.BOLD, 14));
        textPin.setBounds(250, 510, 200, 30);
        add(textPin);

        JLabel labelState = new JLabel("STATE:");
        labelState.setFont(new Font("Arial", Font.BOLD, 20));
        labelState.setBounds(100, 550, 200, 30);
        add(labelState);

        textState = new JTextField();
        textState.setFont(new Font("Arial", Font.BOLD, 14));
        textState.setBounds(250, 550, 200, 30);
        add(textState);

        JButton next = new JButton("Next");
        next.setFont(new Font("Arial", Font.BOLD, 18));
        next.setBounds(350, 620, 100, 30);
        next.addActionListener(this);
        add(next);

        getContentPane().setBackground(new Color(222, 255, 228));
        setLayout(null);
        setSize(850, 800);
        setLocation(360, 40);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String formno = first;
        String name = textName.getText();
        String fname = textFname.getText();
        String dob = ((JTextField) dateChooser.getDateEditor().getUiComponent()).getText();

        String gender = null;
        if (r1.isSelected()) {
            gender = "Male";
        } else if (r2.isSelected()) {
            gender = "Female";
        }

        String email = textEmail.getText();
        String marital = null;
        if (m1.isSelected()) {
            marital = "Married";
        } else if (m2.isSelected()) {
            marital = "Unmarried";
        } else if (m3.isSelected()) {
            marital = "Other";
        }

        String address = textAdd.getText();
        String city = textCity.getText();
        String pincode = textPin.getText();
        String state = textState.getText();

        try {
            if (name.equals("")) {
                JOptionPane.showMessageDialog(null, "Fill all the fields");
            } else {
                Con con1 = new Con();
                String q = "INSERT INTO signup VALUES('" + formno + "','" + name + "','" + fname + "','" + dob + "','" + gender + "','" + email + "','" + marital + "','" + address + "','" + city + "','" + pincode + "','" + state + "')";
                con1.statement.executeUpdate(q);

                // Move to next page
                new Signup2(formno);
                setVisible(false);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Signup();
    }
}
