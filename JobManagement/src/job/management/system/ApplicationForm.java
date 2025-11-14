package job.management.system;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

public class ApplicationForm extends JFrame implements ActionListener {

    JTextField name, email, phno, graduation, Field;
    JComboBox<String> daybox, monthbox, yearbox;
    JRadioButton male, female, other;
    JButton back, submit;
    ButtonGroup allg;
    String jobType, company;

    public ApplicationForm(String jobType, String company) {
        this.jobType = jobType;
        this.company = company;
        Font inputFont = new Font("SansSerif", Font.PLAIN, 14);

        ImageIcon i1 = new ImageIcon(getClass().getResource("/icons/Form.png"));
        Image i2 = i1.getImage().getScaledInstance(1100, 700, Image.SCALE_SMOOTH);
        JLabel i3 = new JLabel(new ImageIcon(i2));
        i3.setBounds(0, 0, 900, 700);
        add(i3);


           JLabel heading = new JLabel("Application Form");
        heading.setBounds(220, 10, 1200, 100);
        heading.setFont(new Font("Serif", Font.BOLD, 32));
        heading.setForeground(new Color(003366));
        i3.add(heading);

        JLabel lname = new JLabel("Full Name :");
        lname.setBounds(120, 100, 120, 30);
        i3.add(lname);
        name = new JTextField();
        name.setFont(inputFont);
        name.setBounds(210, 100, 250, 30);
        i3.add(name);

        JLabel lemail = new JLabel("Email :");
        lemail.setBounds(120, 150, 120, 30);
        i3.add(lemail);
        email = new JTextField();
        email.setFont(inputFont);
        email.setBounds(210, 150, 250, 30);
        i3.add(email);

        JLabel lphone = new JLabel("Phone no :");
        lphone.setBounds(120, 200, 120, 30);
        i3.add(lphone);
        phno = new JTextField();
        phno.setFont(inputFont);
        phno.setBounds(210, 200, 250, 30);
        i3.add(phno);

        JLabel ldob = new JLabel("Date of Birth :");
        ldob.setBounds(120, 250, 120, 30);
        i3.add(ldob);

        String days[] = new String[31];
        for (int i = 0; i < 31; i++) {
            days[i] = String.valueOf(i + 1);
        }
        String months[] = {"Jan", "Feb", "Mar", "Apr", "May", "June", "July", "Aug", "Sep", "Oct", "Nov", "Dec"};
        String years[] = new String[70];
        for (int i = 0; i < 70; i++) {
            years[i] = String.valueOf(2025 - i);
        }

        daybox = new JComboBox<>(days);
        monthbox = new JComboBox<>(months);
        yearbox = new JComboBox<>(years);

        daybox.setBounds(210, 250, 60, 30);
        monthbox.setBounds(280, 250, 80, 30);
        yearbox.setBounds(370, 250, 80, 30);

        i3.add(daybox);
        i3.add(monthbox);
        i3.add(yearbox);

        JLabel lfield = new JLabel("Field of Study :");
        lfield.setBounds(120, 300, 120, 30);
        i3.add(lfield);
        Field = new JTextField();
        Field.setFont(inputFont);
        Field.setBounds(210, 300, 250, 30);
        i3.add(Field);

        JLabel lgender = new JLabel("Gender :");
        lgender.setBounds(120, 350, 120, 30);
        i3.add(lgender);

        male = new JRadioButton("Male");
        female = new JRadioButton("Female");
        other = new JRadioButton("Other");

        allg = new ButtonGroup();
        allg.add(male);
        allg.add(female);
        allg.add(other);

        male.setBounds(210, 350, 80, 30);
        female.setBounds(300, 350, 100, 30);
        other.setBounds(410, 350, 100, 30);

        i3.add(male);
        i3.add(female);
        i3.add(other);

        JLabel lgrad = new JLabel("Graduation :");
        lgrad.setBounds(120, 400, 120, 30);
        i3.add(lgrad);
        graduation = new JTextField();
        graduation.setFont(inputFont);
        graduation.setBounds(210, 400, 250, 30);
        i3.add(graduation);

        back = new JButton("BACK");
        back.setSize(100, 30);
        back.setBackground(new Color(0x4169E1));
        back.setForeground(Color.WHITE);
        back.setBounds(180, 480, 100, 30);
        back.addActionListener(this);
        i3.add(back);

        submit = new JButton("SUBMIT");
        submit.setSize(100, 30);
        submit.setBackground(new Color(0x4169E1));
        submit.setForeground(Color.WHITE);
        submit.setBounds(320, 480, 100, 30);
        submit.addActionListener(this);
        i3.add(submit);

        setSize(800, 700);
        setLayout(null);
        setTitle("Application Form");
        setLocation(230, 40);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submit) {
            try {
                String fullname = name.getText();
                String fullemail = email.getText();
                String fullphno = phno.getText();
                String dday = (String) daybox.getSelectedItem();
                String dmonth = String.format("%02d", monthbox.getSelectedIndex() + 1);
                String dyear = (String) yearbox.getSelectedItem();
                String dob = dyear + "-" + dmonth + "-" + String.format("%02d", Integer.parseInt(dday));
                String fullfield = Field.getText();
                String fullgender = male.isSelected() ? "male" : female.isSelected() ? "female" : "other";
                String fullgraduation = graduation.getText();

                ConnectionManager c = new ConnectionManager();
                Connection con = c.conn;

                String query = "INSERT INTO application (fullname, email, phno, dob, field_of_study, gender, graduation, job_type, company) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

                PreparedStatement pst = con.prepareStatement(query);
                pst.setString(1, fullname);
                pst.setString(2, fullemail);
                pst.setString(3, fullphno);
                pst.setString(4, dob);
                pst.setString(5, fullfield);
                pst.setString(6, fullgender);
                pst.setString(7, fullgraduation);
                pst.setString(8, jobType);
                pst.setString(9, company);

                int res = pst.executeUpdate();

                if (res > 0) {
                    JOptionPane.showMessageDialog(null, "Details added in database successfully");
                    setVisible(false);
                    
                } else {
                    JOptionPane.showMessageDialog(null, "Something went wrong");
                }

            } catch (Exception er) {
                er.printStackTrace();
            }
        }

        if (e.getSource() == back) {
            setVisible(false);
            try {
              Thread.sleep(1000);
            new FrontPage();

            } catch (Exception err) {
              err.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        new ApplicationForm("Software Engineer", "TechCorp");
    }
}