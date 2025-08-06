package bank.managment.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Signup2 extends JFrame implements ActionListener {
    JComboBox comboBox, comboBox2, comboBox3, comboBox4, comboBox5;
    JRadioButton r1, r2, e1, e2;
    JTextField textPan, textAadhaar;
    JButton next;
    String formno;

    public Signup2(String formno) {
        super("APPLICATION FORM");

        this.formno = formno;

        JLabel label = new JLabel("Welcome to Page 2!");
        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setBounds(1, 1, 300, 30);
        add(label);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(150, 5, 100, 100);
        add(image);

        JLabel l1 = new JLabel("Page 2 :-");
        l1.setFont(new Font("Arial", Font.BOLD, 22));
        l1.setBounds(350, 60, 600, 40);
        add(l1);

        JLabel l2 = new JLabel("Additional Details");
        l2.setFont(new Font("Arial", Font.BOLD, 22));
        l2.setBounds(300, 90, 600, 40);
        add(l2);

        JLabel l3 = new JLabel("Religion:");
        l3.setFont(new Font("Arial", Font.BOLD, 22));
        l3.setBounds(100, 120, 600, 40);
        add(l3);

        String religion[] = {"Hindu", "Muslim", "Sikh", "Christian", "Other"};
        comboBox = new JComboBox(religion);
        comboBox.setBounds(220, 130, 320, 30);
        add(comboBox);

        JLabel l4 = new JLabel("Category:");
        l4.setFont(new Font("Arial", Font.BOLD, 22));
        l4.setBounds(100, 170, 600, 40);
        add(l4);

        String category[] = {"General", "OBC", "SC", "ST", "Other"};
        comboBox2 = new JComboBox(category);
        comboBox2.setBounds(220, 180, 320, 30);
        add(comboBox2);

        JLabel l5 = new JLabel("Income:");
        l5.setFont(new Font("Arial", Font.BOLD, 22));
        l5.setBounds(100, 230, 600, 40);
        add(l5);

        String income[] = {"Null", "<1,50,000", "<2,50,000", "<5,00,000", "Upto 10,00,000"};
        comboBox3 = new JComboBox(income);
        comboBox3.setBounds(220, 240, 320, 30);
        add(comboBox3);

        JLabel l6 = new JLabel("Educational:");
        l6.setFont(new Font("Arial", Font.BOLD, 20));
        l6.setBounds(100, 280, 800, 40);
        add(l6);

        String educational[] = {"Not-Graduate", "Graduate", "Post-Graduate", "Doctorate", "Other"};
        comboBox4 = new JComboBox(educational);
        comboBox4.setBounds(220, 290, 340, 30);
        add(comboBox4);

        JLabel l7 = new JLabel("Occupation:");
        l7.setFont(new Font("Arial", Font.BOLD, 20));
        l7.setBounds(100, 330, 800, 40);
        add(l7);

        String occupation[] = {"Salaried", "Self-Employed", "Business", "Student", "Retired", "Other"};
        comboBox5 = new JComboBox(occupation);
        comboBox5.setBounds(220, 340, 340, 30);
        add(comboBox5);

        JLabel l8 = new JLabel("PAN No.:");
        l8.setFont(new Font("Arial", Font.BOLD, 20));
        l8.setBounds(100, 380, 800, 40);
        add(l8);

        textPan = new JTextField();
        textPan.setBounds(220, 390, 350, 30);
        add(textPan);

        JLabel l9 = new JLabel("Aadhaar No.:");
        l9.setFont(new Font("Arial", Font.BOLD, 20));
        l9.setBounds(100, 430, 800, 40);
        add(l9);

        textAadhaar = new JTextField();
        textAadhaar.setBounds(230, 440, 350, 30);
        add(textAadhaar);

        JLabel l10 = new JLabel("Senior Citizen:");
        l10.setFont(new Font("Arial", Font.BOLD, 20));
        l10.setBounds(100, 480, 800, 40);
        add(l10);

        r1 = new JRadioButton("Yes");
        r1.setBounds(250, 490, 80, 30);
        add(r1);

        r2 = new JRadioButton("No");
        r2.setBounds(400, 490, 50, 30);
        add(r2);

        ButtonGroup citizen = new ButtonGroup();
        citizen.add(r1);
        citizen.add(r2);

        JLabel l11 = new JLabel("Existing Account:");
        l11.setFont(new Font("Arial", Font.BOLD, 20));
        l11.setBounds(100, 530, 800, 40);
        add(l11);

        e1 = new JRadioButton("Yes");
        e1.setBounds(280, 540, 80, 30);
        add(e1);

        e2 = new JRadioButton("No");
        e2.setBounds(400, 540, 50, 30);
        add(e2);

        ButtonGroup accounts = new ButtonGroup();
        accounts.add(e1);
        accounts.add(e2);

        JLabel l12 = new JLabel("Form No. :");
        l12.setFont(new Font("Arial", Font.BOLD, 14));
        l12.setBounds(700, 10, 180, 30);
        add(l12);

        JLabel l13 = new JLabel(formno);
        l13.setFont(new Font("Arial", Font.BOLD, 14));
        l13.setBounds(800, 10, 100, 30);
        add(l13);

        next = new JButton("Next");
        next.setBounds(570, 600, 100, 30);
        next.setBackground(Color.GRAY);
        next.addActionListener(this);
        add(next);

        setLayout(null);
        setSize(850, 750);
        setLocation(400, 80);
        getContentPane().setBackground(new Color(206, 179, 70));
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String rel = (String) comboBox.getSelectedItem();
        String cate = (String) comboBox2.getSelectedItem();
        String inc = (String) comboBox3.getSelectedItem();
        String edu = (String) comboBox4.getSelectedItem();
        String occ = (String) comboBox5.getSelectedItem();
        String pan = textPan.getText();
        String adhar = textAadhaar.getText();

        String scitizen = r1.isSelected() ? "Yes" : "No";
        String eAccount = e1.isSelected() ? "Yes" : "No";

        try {
            if (textPan.getText().equals("") || textAadhaar.getText().equals("")) {
                JOptionPane.showMessageDialog(null, "Fill all the fields");
            } else {
                Con co1 = new Con();
                String q = "insert into signup2 (form_no, religion, category, income, education, occupation, pan_no, adhaar_no, seniorcitizen, existing_account) " +
                        "values('"+ formno +"','"+ rel +"','"+ cate +"','"+ inc +"','"+ edu +"','"+ occ +"','"+ pan +"','" + adhar +"','"+ scitizen +"','"+ eAccount +"')";
                co1.statement.executeUpdate(q);

                new Signup3(formno);
                setVisible(false);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Database Error: " + ex.getMessage());

        }
    }

    public static void main(String[] args) {
        new Signup2("1234");
    }
}
