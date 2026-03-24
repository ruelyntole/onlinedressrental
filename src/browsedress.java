
import config.config;
import config.session;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author admin
 */
public class browsedress extends javax.swing.JFrame {

    /**
     * Creates new form browsedress
     */
    public browsedress() {
        initComponents();
        
        
   dressContainerPanel.setLayout(new java.awt.FlowLayout(
    FlowLayout.LEFT, 10, 10 // left-align, 10px horizontal & vertical gap
));

        loadDresses(); 
          session sess = session.getInstance();
          
          welcome.setText("Welcome " + sess.getUserName() + "!");
        
    }

   private void loadDresses() {
    dressContainerPanel.removeAll(); // clear old items

    try {
        config db = new config();
        ResultSet rs = db.getData("SELECT * FROM dress_tbl");

        while (rs.next()) {

            JPanel card = new JPanel();
            card.setPreferredSize(new Dimension(150, 240)); // slightly taller to fit button
            card.setBackground(Color.WHITE);
            card.setBorder(BorderFactory.createLineBorder(Color.PINK));
            card.setLayout(new java.awt.BorderLayout());

            // ⭐ IMAGE
            String imagePath = rs.getString("dress_image");
            JLabel imageLabel = new JLabel();
            imageLabel.setPreferredSize(new Dimension(150, 120));

            if (imagePath != null && !imagePath.isEmpty()) {
                ImageIcon icon = new ImageIcon(imagePath);
                Image img = icon.getImage().getScaledInstance(
                        150, 120, java.awt.Image.SCALE_SMOOTH
                );
                imageLabel.setIcon(new ImageIcon(img));
            }

            // ⭐ INFO PANEL
           // 2. INFO & ACTION PANEL
            JPanel infoPanel = new JPanel();
            infoPanel.setBackground(Color.WHITE);
            infoPanel.setLayout(new java.awt.GridLayout(4, 1)); // 4 rows: Name, Price, Status, Button

            String dName = rs.getString("dress_name");
            String dPrice = rs.getString("dress_price");
            String dStatus = rs.getString("dress_status"); // Get the status from DB
            String dId = rs.getString("dress_id");

            JLabel nameLabel = new JLabel(dName, JLabel.CENTER);
            JLabel priceLabel = new JLabel("₱ " + dPrice, JLabel.CENTER);
            
            // STATUS LABEL (Color coded)
            JLabel statusLabel = new JLabel(dStatus, JLabel.CENTER);
            statusLabel.setFont(new java.awt.Font("Tahoma", 1, 10));
            
            // ACTION BUTTON
            javax.swing.JButton rentButton = new javax.swing.JButton();
            rentButton.setForeground(Color.WHITE);

            // LOGIC: Check if Available or Rented
            if ("Available".equalsIgnoreCase(dStatus)) {
                statusLabel.setForeground(new Color(0, 153, 51)); // Green for Available
                rentButton.setText("Mark as Rented");
                rentButton.setBackground(new Color(255, 102, 153)); // Pink
                rentButton.setEnabled(true);
            } else {
                statusLabel.setForeground(Color.RED); // Red for Rented
                rentButton.setText("Not Available");
                rentButton.setBackground(Color.GRAY);
                rentButton.setEnabled(false); // Disable button if already rented
            };


            // Action Listener
            double dPriceVal = rs.getDouble("dress_price");
            rentButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    rentprocess rent = new rentprocess(dId, dName, dPriceVal);
                    rent.setVisible(true);
                    browsedress.this.dispose();
                }
            });


            infoPanel.add(nameLabel);
            infoPanel.add(priceLabel);
            infoPanel.add(statusLabel);
            infoPanel.add(rentButton);

            card.add(imageLabel, java.awt.BorderLayout.CENTER);
            card.add(infoPanel, java.awt.BorderLayout.SOUTH);

            dressContainerPanel.add(card);
        }

        dressContainerPanel.revalidate();
        dressContainerPanel.repaint();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error loading dresses: " + e.getMessage());
    }

}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel13 = new javax.swing.JPanel();
        welcome = new javax.swing.JLabel();
        jPanel14 = new javax.swing.JPanel();
        logout = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        home = new javax.swing.JPanel();
        dashboard = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        myrent = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        browse = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        myprofile = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        dressContainerPanel = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBackground(new java.awt.Color(255, 204, 255));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/DressRent__6_-removebg-preview.png"))); // NOI18N
        jPanel3.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(-160, 0, 220, 190));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 51, 153));
        jLabel2.setText("Online Dress Rental  |  Staff Dashboard");
        jPanel3.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 20, -1, 20));

        jPanel13.setBackground(new java.awt.Color(255, 102, 153));
        jPanel13.setMaximumSize(new java.awt.Dimension(32762, 32767));
        jPanel3.add(jPanel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 50, 770, -1));

        welcome.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        welcome.setText("Welcome");
        jPanel3.add(welcome, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 20, -1, -1));

        jPanel2.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 760, 60));

        jPanel14.setBackground(new java.awt.Color(255, 204, 255));
        jPanel14.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        logout.setBackground(new java.awt.Color(255, 153, 255));
        logout.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                logoutMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                logoutMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                logoutMouseExited(evt);
            }
        });
        logout.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 13)); // NOI18N
        jLabel7.setText("Logout");
        logout.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 10, -1, -1));

        jLabel20.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/logout-removebg-preview (1).png"))); // NOI18N
        logout.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        jPanel14.add(logout, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 360, 170, 40));

        home.setBackground(new java.awt.Color(255, 153, 255));
        home.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                homeMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                homeMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                homeMouseExited(evt);
            }
        });
        home.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        dashboard.setFont(new java.awt.Font("Tahoma", 1, 13)); // NOI18N
        dashboard.setText("Dashboard");
        dashboard.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                dashboardMouseClicked(evt);
            }
        });
        home.add(dashboard, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 10, -1, -1));

        jLabel19.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/home-removebg-preview.png"))); // NOI18N
        home.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        jPanel14.add(home, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 170, 40));

        myrent.setBackground(new java.awt.Color(255, 153, 255));
        myrent.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                myrentMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                myrentMouseExited(evt);
            }
        });
        myrent.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 13)); // NOI18N
        jLabel4.setText("My Rentals");
        myrent.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(44, 13, -1, -1));

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/dressRent-removebg-preview.png"))); // NOI18N
        myrent.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 0, 40, 40));

        jPanel14.add(myrent, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 150, 170, 40));

        browse.setBackground(new java.awt.Color(255, 255, 255));
        browse.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                browseMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                browseMouseExited(evt);
            }
        });
        browse.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 13)); // NOI18N
        jLabel3.setText("Browse Dresses");
        browse.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 10, -1, -1));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/manangedress-removebg-preview.png"))); // NOI18N
        browse.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        jPanel14.add(browse, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 190, 40));

        myprofile.setBackground(new java.awt.Color(255, 153, 255));
        myprofile.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                myprofileMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                myprofileMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                myprofileMouseExited(evt);
            }
        });
        myprofile.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 13)); // NOI18N
        jLabel5.setText("My Profile");
        myprofile.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(43, 13, -1, -1));

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/profileicon-removebg-preview.png"))); // NOI18N
        myprofile.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 50, -1));

        jPanel14.add(myprofile, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 210, 170, 40));

        jPanel2.add(jPanel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 200, 420));

        dressContainerPanel.setBackground(new java.awt.Color(255, 255, 255));
        dressContainerPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel2.add(dressContainerPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 60, 560, 420));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 760, 480));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void logoutMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logoutMouseClicked
        landingpage land = new landingpage();
        land.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_logoutMouseClicked

    private void logoutMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logoutMouseEntered
        logout.setBackground(new Color (255,255,255));
    }//GEN-LAST:event_logoutMouseEntered

    private void logoutMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logoutMouseExited
        logout.setBackground(new Color (255,153,255));
    }//GEN-LAST:event_logoutMouseExited

    private void dashboardMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dashboardMouseClicked
        JOptionPane.showMessageDialog(this, "Dresses clicked!");
    }//GEN-LAST:event_dashboardMouseClicked

    private void homeMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_homeMouseEntered
        home.setBackground(new Color (255,255,255));
    }//GEN-LAST:event_homeMouseEntered

    private void homeMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_homeMouseExited
        home.setBackground(new Color (255,153,255));
    }//GEN-LAST:event_homeMouseExited

    private void myrentMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_myrentMouseEntered
        myrent.setBackground(new Color (255,255,255));
    }//GEN-LAST:event_myrentMouseEntered

    private void myrentMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_myrentMouseExited
        myrent.setBackground(new Color (255,153,255));
    }//GEN-LAST:event_myrentMouseExited

    private void browseMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_browseMouseEntered
      
    }//GEN-LAST:event_browseMouseEntered

    private void browseMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_browseMouseExited
        
    }//GEN-LAST:event_browseMouseExited

    private void myprofileMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_myprofileMouseClicked
        userprofile prof = new userprofile();
        prof.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_myprofileMouseClicked

    private void myprofileMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_myprofileMouseEntered
        myprofile.setBackground(new Color (255,255,255));
    }//GEN-LAST:event_myprofileMouseEntered

    private void myprofileMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_myprofileMouseExited
        myprofile.setBackground(new Color (255,153,255));
    }//GEN-LAST:event_myprofileMouseExited

    private void homeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_homeMouseClicked
         userdashboard dash = new userdashboard();
       dash.setVisible(true);
       this.dispose();
    }//GEN-LAST:event_homeMouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(browsedress.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(browsedress.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(browsedress.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(browsedress.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                           if (session.getInstance().getUserId() == 0) {
   JOptionPane.showMessageDialog(null, "Please log in first!");
    login login = new login();
    login.setVisible(true);
} else {
    // User logged in → show dashboard
    browsedress dash = new browsedress();
    dash.setVisible(true);
}

            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel browse;
    private javax.swing.JLabel dashboard;
    private javax.swing.JPanel dressContainerPanel;
    private javax.swing.JPanel home;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel logout;
    private javax.swing.JPanel myprofile;
    private javax.swing.JPanel myrent;
    private javax.swing.JLabel welcome;
    // End of variables declaration//GEN-END:variables
}
