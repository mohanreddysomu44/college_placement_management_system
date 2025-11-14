package job.management.system;

import java.awt.*;
import javax.swing.*;

public class FrontPage extends JFrame {

    FrontPage() {
        setTitle("Explore Career Opportunities");
        setSize(1170, 750); // Increased height to fit Schneider Electric
        setLocation(80, 50);
        setLayout(null);
        getContentPane().setBackground(new Color(245, 245, 245)); // Light gray

        // Heading
        JLabel heading = new JLabel("Where Talent Meets Opportunity");
        heading.setBounds(350, 20, 1200, 100);
        heading.setFont(new Font("Serif", Font.BOLD, 32));
        heading.setForeground(new Color(46, 58, 89)); // Dark Slate Gray
        add(heading);

        // Left Column Companies
        addLogoWithText("/icons/google.png", 40, 100,
            "Software Engineer – Google\nLocation: Bengaluru, Hyderabad\nSkills: Java, Python, Cloud", 500);

        addLogoWithText("/icons/microsoft.png", 40, 200,
            "Backend Developer – Microsoft\nLocation: Hyderabad, Noida\nSkills: .NET, Azure, C#", 500);

        addLogoWithText("/icons/oracle.png", 40, 300,
            "Database Engineer – Oracle\nLocation: Bengaluru\nSkills: SQL, PL/SQL, Oracle DB", 500);

        addLogoWithText("/icons/facebook.png", 40, 400,
            "Frontend Developer – Facebook\nLocation: Mumbai\nSkills: React, JavaScript, UI/UX", 500);

        addLogoWithText("/icons/tcs.png", 40, 500,
            "Full Stack Developer – TCS\nLocation: Pune, Chennai\nSkills: Java, Spring, Angular", 500);

        // Right Column Companies
        addLogoWithText("/icons/infosis.png", 700, 100,
            "Software Engineer – Infosys\nLocation: Bengaluru, Hyderabad\nSkills: Java, Python, Cloud", 400);

        addLogoWithText("/icons/wipro.png", 700, 200,
            "Backend Developer – Wipro\nLocation: Hyderabad, Noida\nSkills: .NET, Azure, C#", 400);

        addLogoWithText("/icons/cap.png", 700, 300,
            "Database Engineer – Capgemini\nLocation: Bengaluru\nSkills: SQL, PL/SQL, Oracle DB", 400);

        addLogoWithText("/icons/tech.png", 700, 400,
            "Frontend Developer – Tech Mahindra\nLocation: Mumbai\nSkills: React, JavaScript, UI/UX", 400);


        addLogoWithText("/icons/sky.png", 700, 500,
            "Embedded Systems Engineer – Schneider Electric\nLocation: Hyderabad, Bengaluru\nSkills: C/C++, IoT, Embedded Linux", 400);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    // Helper method to add logo, job description, and clickable "Apply Now"
    private void addLogoWithText(String iconPath, int x, int y, String jobText, int textWidth) {

        String[] parts = jobText.split("–");
String jobType = parts[0].trim();
String companyName = parts[1].trim().split("\n")[0];

        // Logo
        ImageIcon icon = new ImageIcon(getClass().getResource(iconPath));
        Image scaled = icon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
        JLabel logo = new JLabel(new ImageIcon(scaled));
        logo.setBounds(x, y, 80, 80);
        add(logo);

        // Job Description
        JTextArea text = new JTextArea(jobText);
        text.setBounds(x + 100, y + 10, textWidth, 60);
        text.setFont(new Font("SansSerif", Font.PLAIN, 15));
        text.setForeground(new Color(65, 105, 225)); // Royal Blue
        text.setBackground(new Color(245, 245, 245));
        text.setEditable(false);
        text.setLineWrap(true);
        text.setWrapStyleWord(true);
        add(text);

     
        JLabel applyLabel = new JLabel("<html><u>Apply Now</u></html>");
        applyLabel.setBounds(x + 100, y + 75, 100, 20);
        applyLabel.setForeground(new Color(0, 102, 204)); // Bright clickable blue
        applyLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        applyLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        applyLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                JOptionPane.showMessageDialog(null, "Redirecting to application page...");
                 System.out.println(jobType+" "+companyName);
               setVisible(false);

               try {
                Thread.sleep(1000);
                  new Login(jobType, companyName);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            }
        });
        add(applyLabel);
    }

    public static void main(String[] args) {
        new FrontPage();
    }
}