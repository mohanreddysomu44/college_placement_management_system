package job.management.system;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ViewStudents extends JFrame implements ActionListener {

    public JTable table;
    public JButton sort,back;
    public JTextField search;

    public ViewStudents() {
        setTitle("Applied Students");
        setSize(800, 750);
        setLocation(230, 10);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ImageIcon i1 = new ImageIcon(getClass().getResource("/icons/Form.png"));
        Image i2 = i1.getImage().getScaledInstance(800, 750, Image.SCALE_SMOOTH);
        JLabel image = new JLabel(new ImageIcon(i2));
        image.setBounds(0, 0, 800, 750);
        image.setLayout(null);
        add(image);

        JLabel heading = new JLabel("Applied Students List");
        heading.setBounds(220, 0, 1200, 100);
        heading.setFont(new Font("Serif", Font.BOLD, 32));
        heading.setForeground(new Color(003366));
        image.add(heading);

        JLabel lsearch = new JLabel("Sort :");
        lsearch.setSize(80, 30);
        lsearch.setBounds(50, 100, 80, 30);
        lsearch.setFont(new Font("Serif", Font.BOLD, 16));
        lsearch.setForeground(Color.BLUE);
        image.add(lsearch);

        search = new JTextField();
        search.setSize(190, 30);
        search.setBounds(100, 100, 190, 30);
        image.add(search);

        sort = new JButton("SORT");
        sort.setSize(90, 30);
        sort.setBounds(310, 100, 90, 30);
        sort.setBackground(Color.BLACK);
        sort.setForeground(Color.white);
        sort.addActionListener(this);
        image.add(sort);

         back = new JButton("BACK");
        back.setSize(90, 30);
        back.setBounds(430, 100, 90, 30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.white);
        back.addActionListener(this);
        image.add(back);

        table = new JTable();
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(50, 160, 700, 500);
        image.add(scrollPane);

        loadTable("id");
        setVisible(true);
    }

    public void loadTable(String orderByColumn) {
        try {
            ConnectionManager c = new ConnectionManager();
            Connection con = c.conn;
            String query = "SELECT id, fullname, job_type, company FROM application ORDER BY " + orderByColumn + " ASC";
            PreparedStatement pst = con.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            DefaultTableModel model = new DefaultTableModel();
            model.addColumn("ID");
            model.addColumn("Full Name");
            model.addColumn("Job_Type");
            model.addColumn("Company");

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("id"),
                    rs.getString("fullname"),
                    rs.getString("job_type"),
                    rs.getString("company")
                });
            }

            table.setModel(model);
            table.setFont(new Font("Arial", Font.PLAIN, 14));
            table.setRowHeight(30);
            table.setForeground(Color.BLACK);
            table.setBackground(new Color(240, 248, 255));
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading data: " + e.getMessage());
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == sort) {
            String value = search.getText().trim().toLowerCase();
            if (value.equals("id") || value.equals("fullname") || value.equals("job_type") || value.equals("company")) {
                loadTable(value);
            } else {
                JOptionPane.showMessageDialog(this, "Invalid column name. Use: id, fullname, job_type, or company.");
            }
        }
        if(e.getSource()==back){
              setVisible(false);
              new Adminpage();
        }
    }

    public static void main(String[] args) {
        new ViewStudents();
    }
}