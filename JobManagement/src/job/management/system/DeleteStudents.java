package job.management.system;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class DeleteStudents extends JFrame implements ActionListener{

    JTextField email;
    JTextField name;
    JButton back,remove;

    public DeleteStudents() {


        ImageIcon i1=new ImageIcon(getClass().getResource("/icons/study.png"));
        Image i2=i1.getImage().getScaledInstance(800, 750, Image.SCALE_SMOOTH);
        JLabel image=new JLabel(new ImageIcon(i2));
        image.setBounds(0,0,800,750);
        add(image);


        JLabel heading=new JLabel("Remove Placed Students");
        heading.setBounds(220, 10, 1200, 100);
        heading.setFont(new Font("Serif", Font.BOLD, 32));
        heading.setForeground(new Color(003366));
        image.add(heading);

        
        JLabel lname=new JLabel("Name:");
        lname.setBounds(20,180,60,20);
        lname.setFont(new Font("Serif",Font.BOLD,16));
        image.add(lname);
        name=new JTextField();
        name.setBounds(80,180,260,30);
        image.add(name);

           JLabel lemail=new JLabel("Email:");
        lemail.setBounds(20,250,60,20);
        lemail.setFont(new Font("Serif",Font.BOLD,16));
        image.add(lemail);
        email=new JTextField();
        email.setBounds(80,250,260,30);
        image.add(email);

        remove=new JButton("Remove");
        remove.setBounds(100,320,180,30);
        remove.setForeground(Color.WHITE);
        remove.setBackground(Color.RED);
        remove.addActionListener(this);
        image.add(remove);

         back=new JButton("Back");
        back.setBounds(100,390,180,30);
        back.setForeground(Color.WHITE);
        back.setBackground(Color.BLACK);
        back.addActionListener(this);
        image.add(back);


       setTitle("Delete Placed Students");
        setSize(800, 750);
        setLocation(230, 10);
        setBackground(Color.white);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

   @Override
   public void actionPerformed(ActionEvent e){
        if(e.getSource()==remove){
            try {
                
            String fname=name.getText();
            String femail=email.getText();

            ConnectionManager c=new ConnectionManager();
            Connection con=c.conn;

            String query="DELETE FROM application WHERE email=?";

            PreparedStatement pst=con.prepareStatement(query);
            pst.setString(1, femail);
            int res=pst.executeUpdate();

            if(res>0){
                 JOptionPane.showMessageDialog(null, "Student Deleted");
            }else{
                  JOptionPane.showMessageDialog(null, "Something went wrong");
            }
            
            
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        if(e.getSource()==back){

            setVisible(false);
            new Adminpage();
        }
   }
  
   public static void main(String[] args) {
    

   }
}
