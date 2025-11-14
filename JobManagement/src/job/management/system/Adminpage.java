package job.management.system;

import java.awt.Color;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class Adminpage extends JFrame implements ActionListener{
      public JButton view,delete,back,adds;
    public Adminpage()  {
       
      ImageIcon i1=new ImageIcon(getClass().getResource("/icons/admin3.jpg"));
       Image i2=i1.getImage().getScaledInstance(800, 700, Image.SCALE_SMOOTH);
        JLabel image=new JLabel(new ImageIcon(i2));
         image.setBounds(0,0,800,700);
         add(image);

         view=new JButton("View Students");
        view.setSize(200,40);
         view.setBackground(Color.BLACK);
         view.setForeground(Color.WHITE);
         view.addActionListener(this);
         view.setBounds(270,250,200,40);
         image.add(view);

          delete=new JButton("Remove Students");
        delete.setSize(200,40);
         delete.setBackground(Color.BLACK);
         delete.addActionListener(this);
         delete.setForeground(Color.WHITE);
         delete.setBounds(270,340,200,40);
         image.add(delete);

         
          adds=new JButton("ADD Students");
        adds.setSize(200,40);
         adds.setBackground(Color.BLACK);
         adds.setForeground(Color.WHITE);
         adds.addActionListener(this);
         adds.setBounds(270,430,200,40);
         image.add(adds);
         
          setTitle("AdminPage");
         setSize(800, 700);
        setLayout(null);
        setTitle("Application Form");
        setLocation(230, 40);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
 @Override
      public void actionPerformed(ActionEvent e){
           if(e.getSource()==view){
               
            setVisible(false);
              new ViewStudents();
               
           }

           if(e.getSource()==delete){
            setVisible(false);
              new DeleteStudents();
           }

           if(e.getSource()==adds){
               setVisible(false);
               new FrontPage();
           }
      }

    public static void main(String[] args) {
      
    }
}
