package job.management.system;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class One extends JFrame implements ActionListener {
     JButton student,admin;
    public One() {
        ImageIcon i1=new ImageIcon(getClass().getResource("/icons/fffront.gif"));
        Image i2=i1.getImage().getScaledInstance(1170, 650, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,1170,650);
        add(image);
      
        student=new JButton("STUDENT");
        student.setSize(100,20);
        student.setForeground(Color.white);
     student.setFont(new Font("Serif",Font.BOLD,16));
        student.setBackground(Color.BLUE);
      student.setBounds(300, 500, 120, 30); 
      student.addActionListener(this);
        image.add(student);

        admin=new JButton("ADMIN");
        admin.setSize(100,20);
        admin.setForeground(Color.white);
        admin.setFont(new Font("Serif",Font.BOLD,16));
        admin.setBackground(Color.BLUE);
        admin.addActionListener(this);
      admin.setBounds(730, 500, 120, 30); 
        image.add(admin);
 
        setSize(1170,650);
        setLocation(80,50);
        setLayout(null);
         
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


    }
    @Override
    public void actionPerformed(ActionEvent e){

        if(e.getSource()==student){

            setVisible(false);
            new FrontPage();
        }
        if(e.getSource()==admin){
          setVisible(false);
          new Login(null,null);
        }
    }

    public static void main(String[] args) {
        new One();
    }
}