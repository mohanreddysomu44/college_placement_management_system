package job.management.system;

import java.awt.Color;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class Login extends JFrame implements ActionListener{

      JTextField temail;
      JPasswordField tpassword;
      JButton login,back;
      String jobType,company;
  
    Login(String jobType,String company){

             this.jobType=jobType;
             this.company=company;
             
            JLabel useremail=new JLabel("UserEmail:");
            useremail.setBounds(40,20,100,30);
            add(useremail);

            temail=new JTextField();
            temail.setBounds(150,20,150,30);
            add(temail);


            JLabel password=new JLabel("Password:");
            password.setBounds(40,70,100,30);
            add(password);

            tpassword=new JPasswordField();
            tpassword.setBounds(150,70,150,30);
            add(tpassword);

            login=new JButton("LOGIN");
            login.setBounds(150,140,150,30);
            login.setBackground(Color.BLACK);
            login.setForeground(Color.WHITE);
            login.addActionListener(this);
            add(login);

            back=new JButton("BACK");
            back.setBounds(150,180,150,30);
            back.setBackground(Color.BLACK);
            back.setForeground(Color.WHITE);
            back.addActionListener(this);
            add(back);

           ImageIcon i1=new ImageIcon(getClass().getResource("/icons/Login2.jpg"));
           Image i2=i1.getImage().getScaledInstance(600, 350, Image.SCALE_SMOOTH);
           JLabel image=new JLabel(new ImageIcon(i2));
           image.setBounds(350, 10, 630, 350);
           add(image);

             ImageIcon i11=new ImageIcon(getClass().getResource("/icons/Login1.jpg"));
           Image i22=i11.getImage().getScaledInstance(630, 350, Image.SCALE_SMOOTH);
           JLabel image1=new JLabel(new ImageIcon(i22));
           image1.setBounds(0,0, 630, 350);
           add(image1);
        

          
            setTitle("Login");
            setSize(630, 350);
            setLocation(320,140);
            setLayout(null);
            setVisible(true);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    @Override
    public void actionPerformed(ActionEvent e){
           if(e.getSource()==login){
                try {
                  String email=temail.getText();
                  String password=new String(tpassword.getPassword());

                  if(email.equals("mohanreddy@gmail.com") && password.equals("123")){

                    setVisible(false);
                      new Adminpage();
                      return;
                  }

                  ConnectionManager c=new ConnectionManager();

                  Connection con=c.conn;

                  String query="SELECT * FROM login WHERE email=? AND password=?";

                  PreparedStatement pst=con.prepareStatement(query);

                  pst.setString(1,email);
                  pst.setString(2,password);

                  ResultSet resultset=pst.executeQuery();

                  if(resultset.next()){
                    JOptionPane.showMessageDialog(null, "Login Successfull");
                     setVisible(false);

                     try {
                       Thread.sleep(1000);
                     new ApplicationForm(jobType,company);

                     } catch (Exception err) {
                      err.printStackTrace();
                     }

                     
                  }else{
                    JOptionPane.showMessageDialog(null,"Invalid email or password");
                  }

                } catch (Exception es) {
                   es.printStackTrace();
                }
           }

           if(e.getSource()==back){
                setVisible(false);
                try {
                  Thread.sleep(1000);
                  new FrontPage();
                } catch (Exception ex) {
                  ex.printStackTrace();
                }
           }
    }

  public static void main(String[] args) {
    
        
  }
}
