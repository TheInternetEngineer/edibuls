package edibul;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.GroupLayout;
import javax.swing.ImageIcon;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JTabbedPane;
import javax.swing.border.SoftBevelBorder;
import javax.swing.border.BevelBorder;
import java.awt.FlowLayout;
import java.awt.Image;

import javax.swing.JScrollPane;
import java.awt.Color;
import javax.swing.JButton;
import java.awt.ComponentOrientation;
import java.awt.Component;
import java.awt.SystemColor;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.JLabel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Font;
import javax.swing.SwingConstants;

public class Class_manger extends JFrame {

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		
		
		 try {
	            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
	                if ("Nimbus".equals(info.getName())) {
	                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
	                    break;
	                }
	            }
	        } catch (ClassNotFoundException ex) {
	            java.util.logging.Logger.getLogger(Class_manger.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
	        } catch (InstantiationException ex) {
	            java.util.logging.Logger.getLogger(Class_manger.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
	        } catch (IllegalAccessException ex) {
	            java.util.logging.Logger.getLogger(Class_manger.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
	        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
	            java.util.logging.Logger.getLogger(Class_manger.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
	        }
		
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Class_manger frame = new Class_manger();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});		
	}

	/**
	 * Create the frame.
	 */
	
	
	public Class_manger() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 666, 357);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(0, 0, 0, 0));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
		tabbedPane.setBackground(new Color(255, 215, 0));
		contentPane.add(tabbedPane, BorderLayout.CENTER);
		
		JPanel panel = new JPanel();
		panel.setBackground(Color.WHITE);
		panel.setBorder(new EmptyBorder(0, 0, 0, 0));
		tabbedPane.addTab("Saisir", null, panel, null);
		
		JPanel SasirInfo = new JPanel();
		SasirInfo.setBackground(new Color(128, 128, 128));
		
		JPanel PanSubjects = new JPanel();
		PanSubjects.setBackground(new Color(250, 250, 210));
		
		JPanel panStubents = new JPanel();
		panStubents.setBackground(new Color(253, 245, 230));
		GroupLayout gl_panel = new GroupLayout(panel);
		gl_panel.setHorizontalGroup(
			gl_panel.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel.createSequentialGroup()
					.addComponent(SasirInfo, GroupLayout.PREFERRED_SIZE, 129, GroupLayout.PREFERRED_SIZE)
					.addGap(47)
					.addComponent(PanSubjects, GroupLayout.PREFERRED_SIZE, 214, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(panStubents, GroupLayout.PREFERRED_SIZE, 214, GroupLayout.PREFERRED_SIZE)
					.addContainerGap(40, Short.MAX_VALUE))
		);
		gl_panel.setVerticalGroup(
			gl_panel.createParallelGroup(Alignment.LEADING)
				.addComponent(SasirInfo, GroupLayout.DEFAULT_SIZE, 268, Short.MAX_VALUE)
				.addGroup(gl_panel.createSequentialGroup()
					.addGap(37)
					.addGroup(gl_panel.createParallelGroup(Alignment.LEADING)
						.addComponent(panStubents, GroupLayout.PREFERRED_SIZE, 51, GroupLayout.PREFERRED_SIZE)
						.addComponent(PanSubjects, GroupLayout.PREFERRED_SIZE, 51, GroupLayout.PREFERRED_SIZE)))
		);
		
		JPanel panel_12 = new JPanel();
		panel_12.setForeground(new Color(0, 0, 0));
		panel_12.setBackground(new Color(128, 128, 128));
		
		JLabel label_4 = new JLabel("");
		Image imgmainsy2 = new ImageIcon(this.getClass().getResource("/tip.png")).getImage();
		label_4.setIcon(new ImageIcon(imgmainsy2));
		
		JLabel label_7 = new JLabel("");
		Image imgmagtt = new ImageIcon(this.getClass().getResource("/icon2.png")).getImage();
		label_7.setIcon(new ImageIcon(imgmagtt));
		GroupLayout gl_SasirInfo = new GroupLayout(SasirInfo);
		gl_SasirInfo.setHorizontalGroup(
			gl_SasirInfo.createParallelGroup(Alignment.TRAILING)
				.addGroup(gl_SasirInfo.createSequentialGroup()
					.addContainerGap()
					.addComponent(label_4, GroupLayout.PREFERRED_SIZE, 16, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
					.addGroup(gl_SasirInfo.createParallelGroup(Alignment.LEADING)
						.addComponent(label_7, GroupLayout.PREFERRED_SIZE, 49, GroupLayout.PREFERRED_SIZE)
						.addComponent(panel_12, GroupLayout.PREFERRED_SIZE, 98, GroupLayout.PREFERRED_SIZE))
					.addContainerGap())
		);
		gl_SasirInfo.setVerticalGroup(
			gl_SasirInfo.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_SasirInfo.createSequentialGroup()
					.addContainerGap()
					.addComponent(label_7, GroupLayout.PREFERRED_SIZE, 42, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(gl_SasirInfo.createParallelGroup(Alignment.LEADING)
						.addComponent(label_4, GroupLayout.PREFERRED_SIZE, 27, GroupLayout.PREFERRED_SIZE)
						.addComponent(panel_12, GroupLayout.PREFERRED_SIZE, 101, GroupLayout.PREFERRED_SIZE))
					.addContainerGap(113, Short.MAX_VALUE))
		);
		
		JLabel lblNewLabel_6 = new JLabel("<html>Click on the button leading to the document you want to edit to edit the corresponding file.</html>");
		lblNewLabel_6.setFont(new Font("SansSerif", Font.PLAIN, 11));
		lblNewLabel_6.setForeground(new Color(255, 255, 255));
		GroupLayout gl_panel_12 = new GroupLayout(panel_12);
		gl_panel_12.setHorizontalGroup(
			gl_panel_12.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel_6, Alignment.TRAILING, GroupLayout.DEFAULT_SIZE, 98, Short.MAX_VALUE)
		);
		gl_panel_12.setVerticalGroup(
			gl_panel_12.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_12.createSequentialGroup()
					.addComponent(lblNewLabel_6, GroupLayout.DEFAULT_SIZE, 95, Short.MAX_VALUE)
					.addContainerGap())
		);
		panel_12.setLayout(gl_panel_12);
		SasirInfo.setLayout(gl_SasirInfo);
		panStubents.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_41 = new JButton("New button");
		Image img5 = new ImageIcon(this.getClass().getResource("/excel1.png")).getImage();
		btnNewButton_41.setIcon(new ImageIcon(img5));
		btnNewButton_41.setOpaque(false);
		btnNewButton_41.setBorderPainted(false);
		btnNewButton_41.setContentAreaFilled(false);
		panStubents.add(btnNewButton_41, BorderLayout.CENTER);
		PanSubjects.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_40 = new JButton("New button");
		Image img4 = new ImageIcon(this.getClass().getResource("/excel1.png")).getImage();
		btnNewButton_40.setIcon(new ImageIcon(img4));
		btnNewButton_40.setOpaque(false);
		btnNewButton_40.setBorderPainted(false);
		btnNewButton_40.setContentAreaFilled(false);
		PanSubjects.add(btnNewButton_40, BorderLayout.CENTER);
		panel.setLayout(gl_panel);
		
		JPanel panel_5 = new JPanel();
		panel_5.setBackground(Color.WHITE);
		tabbedPane.addTab("Photos", null, panel_5, null);
		
		JPanel panel_18 = new JPanel();
		panel_18.setBackground(Color.GRAY);
		
		JLabel label_6 = new JLabel("");
		Image imgma1 = new ImageIcon(this.getClass().getResource("/tip.png")).getImage();
		label_6.setIcon(new ImageIcon(imgma1));
		
		JPanel panel_19 = new JPanel();
		panel_19.setBackground(Color.GRAY);
		
		JLabel lblclickOnThe = new JLabel("<html>Click on the button leading to the document you want to edit to edit the corresponding file.</html>");
		lblclickOnThe.setForeground(Color.WHITE);
		lblclickOnThe.setFont(new Font("SansSerif", Font.PLAIN, 11));
		GroupLayout gl_panel_19 = new GroupLayout(panel_19);
		gl_panel_19.setHorizontalGroup(
			gl_panel_19.createParallelGroup(Alignment.LEADING)
				.addGap(0, 98, Short.MAX_VALUE)
				.addComponent(lblclickOnThe, Alignment.TRAILING, GroupLayout.DEFAULT_SIZE, 98, Short.MAX_VALUE)
		);
		gl_panel_19.setVerticalGroup(
			gl_panel_19.createParallelGroup(Alignment.LEADING)
				.addGap(0, 101, Short.MAX_VALUE)
				.addGroup(gl_panel_19.createSequentialGroup()
					.addComponent(lblclickOnThe, GroupLayout.DEFAULT_SIZE, 95, Short.MAX_VALUE)
					.addContainerGap())
		);
		panel_19.setLayout(gl_panel_19);
		
		JPanel panel_20 = new JPanel();
		panel_20.setBackground(new Color(128, 128, 128));
		GroupLayout gl_panel_18 = new GroupLayout(panel_18);
		gl_panel_18.setHorizontalGroup(
			gl_panel_18.createParallelGroup(Alignment.TRAILING)
				.addGroup(gl_panel_18.createSequentialGroup()
					.addContainerGap()
					.addComponent(label_6, GroupLayout.PREFERRED_SIZE, 16, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
					.addGroup(gl_panel_18.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_panel_18.createSequentialGroup()
							.addComponent(panel_20, GroupLayout.PREFERRED_SIZE, 48, GroupLayout.PREFERRED_SIZE)
							.addContainerGap())
						.addGroup(Alignment.TRAILING, gl_panel_18.createSequentialGroup()
							.addComponent(panel_19, GroupLayout.PREFERRED_SIZE, 98, GroupLayout.PREFERRED_SIZE)
							.addContainerGap())))
		);
		gl_panel_18.setVerticalGroup(
			gl_panel_18.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_18.createSequentialGroup()
					.addContainerGap()
					.addComponent(panel_20, GroupLayout.PREFERRED_SIZE, 42, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(gl_panel_18.createParallelGroup(Alignment.LEADING)
						.addComponent(label_6, GroupLayout.PREFERRED_SIZE, 27, GroupLayout.PREFERRED_SIZE)
						.addComponent(panel_19, GroupLayout.PREFERRED_SIZE, 101, GroupLayout.PREFERRED_SIZE))
					.addContainerGap(113, Short.MAX_VALUE))
		);
		
		JLabel lblNewLabel_8 = new JLabel("");
		Image imgmags = new ImageIcon(this.getClass().getResource("/icon2.png")).getImage();
		lblNewLabel_8.setIcon(new ImageIcon(imgmags));
		GroupLayout gl_panel_20 = new GroupLayout(panel_20);
		gl_panel_20.setHorizontalGroup(
			gl_panel_20.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_20.createSequentialGroup()
					.addComponent(lblNewLabel_8, GroupLayout.PREFERRED_SIZE, 49, Short.MAX_VALUE)
					.addContainerGap())
		);
		gl_panel_20.setVerticalGroup(
			gl_panel_20.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel_8, GroupLayout.DEFAULT_SIZE, 42, Short.MAX_VALUE)
		);
		panel_20.setLayout(gl_panel_20);
		panel_18.setLayout(gl_panel_18);
		GroupLayout gl_panel_5 = new GroupLayout(panel_5);
		gl_panel_5.setHorizontalGroup(
			gl_panel_5.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_5.createSequentialGroup()
					.addComponent(panel_18, GroupLayout.PREFERRED_SIZE, 129, GroupLayout.PREFERRED_SIZE)
					.addContainerGap(521, Short.MAX_VALUE))
		);
		gl_panel_5.setVerticalGroup(
			gl_panel_5.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_5.createSequentialGroup()
					.addComponent(panel_18, GroupLayout.PREFERRED_SIZE, 268, GroupLayout.PREFERRED_SIZE)
					.addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
		);
		panel_5.setLayout(gl_panel_5);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBackground(Color.WHITE);
		panel_1.setBorder(new EmptyBorder(0, 0, 0, 0));
		tabbedPane.addTab("Imprimer", null, panel_1, null);
		
		JPanel panel_9 = new JPanel();
		panel_9.setBackground(new Color(128, 128, 128));
		
		JPanel panStuList = new JPanel();
		panStuList.setBackground(new Color(255, 215, 0));
		
		JPanel panTranscript = new JPanel();
		panTranscript.setBackground(new Color(255, 228, 196));
		
		JPanel panDiscipline = new JPanel();
		panDiscipline.setBackground(new Color(255, 228, 225));
		
		JPanel panAges = new JPanel();
		panAges.setBackground(new Color(255, 255, 0));
		GroupLayout gl_panel_1 = new GroupLayout(panel_1);
		gl_panel_1.setHorizontalGroup(
			gl_panel_1.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_1.createSequentialGroup()
					.addComponent(panel_9, GroupLayout.PREFERRED_SIZE, 129, GroupLayout.PREFERRED_SIZE)
					.addGap(44)
					.addGroup(gl_panel_1.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_panel_1.createSequentialGroup()
							.addComponent(panStuList, GroupLayout.PREFERRED_SIZE, 214, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.UNRELATED)
							.addComponent(panTranscript, GroupLayout.PREFERRED_SIZE, 214, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_panel_1.createSequentialGroup()
							.addComponent(panDiscipline, GroupLayout.PREFERRED_SIZE, 214, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.UNRELATED)
							.addComponent(panAges, GroupLayout.PREFERRED_SIZE, 214, GroupLayout.PREFERRED_SIZE)))
					.addContainerGap(37, Short.MAX_VALUE))
		);
		gl_panel_1.setVerticalGroup(
			gl_panel_1.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_1.createSequentialGroup()
					.addGroup(gl_panel_1.createParallelGroup(Alignment.LEADING)
						.addComponent(panel_9, GroupLayout.DEFAULT_SIZE, 268, Short.MAX_VALUE)
						.addGroup(gl_panel_1.createSequentialGroup()
							.addGap(35)
							.addGroup(gl_panel_1.createParallelGroup(Alignment.LEADING)
								.addComponent(panTranscript, GroupLayout.PREFERRED_SIZE, 51, GroupLayout.PREFERRED_SIZE)
								.addComponent(panStuList, GroupLayout.PREFERRED_SIZE, 51, GroupLayout.PREFERRED_SIZE))
							.addPreferredGap(ComponentPlacement.UNRELATED)
							.addGroup(gl_panel_1.createParallelGroup(Alignment.LEADING)
								.addComponent(panAges, GroupLayout.PREFERRED_SIZE, 51, GroupLayout.PREFERRED_SIZE)
								.addComponent(panDiscipline, GroupLayout.PREFERRED_SIZE, 51, GroupLayout.PREFERRED_SIZE))))
					.addGap(0))
		);
		
		JPanel panel_13 = new JPanel();
		panel_13.setBackground(new Color(128, 128, 128));
		
		JLabel label_5 = new JLabel("");
		Image imgmainsy3 = new ImageIcon(this.getClass().getResource("/tip.png")).getImage();
		label_5.setIcon(new ImageIcon(imgmainsy3));
		
		JLabel label_8 = new JLabel("");
		Image imgmagii = new ImageIcon(this.getClass().getResource("/icon2.png")).getImage();
		label_8.setIcon(new ImageIcon(imgmagii));
		GroupLayout gl_panel_9 = new GroupLayout(panel_9);
		gl_panel_9.setHorizontalGroup(
			gl_panel_9.createParallelGroup(Alignment.TRAILING)
				.addGroup(gl_panel_9.createSequentialGroup()
					.addContainerGap()
					.addComponent(label_5, GroupLayout.PREFERRED_SIZE, 16, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
					.addGroup(gl_panel_9.createParallelGroup(Alignment.LEADING)
						.addComponent(label_8, GroupLayout.PREFERRED_SIZE, 49, GroupLayout.PREFERRED_SIZE)
						.addComponent(panel_13, GroupLayout.PREFERRED_SIZE, 98, GroupLayout.PREFERRED_SIZE))
					.addContainerGap())
		);
		gl_panel_9.setVerticalGroup(
			gl_panel_9.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_9.createSequentialGroup()
					.addContainerGap()
					.addComponent(label_8, GroupLayout.PREFERRED_SIZE, 42, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(gl_panel_9.createParallelGroup(Alignment.LEADING)
						.addComponent(label_5, GroupLayout.PREFERRED_SIZE, 27, GroupLayout.PREFERRED_SIZE)
						.addComponent(panel_13, GroupLayout.PREFERRED_SIZE, 101, GroupLayout.PREFERRED_SIZE))
					.addContainerGap(113, Short.MAX_VALUE))
		);
		
		JLabel lblNewLabel_7 = new JLabel("<html>Click on the button leading to the document you want to edit to edit the corresponding file.</html>");
		lblNewLabel_7.setForeground(new Color(255, 255, 255));
		lblNewLabel_7.setFont(new Font("SansSerif", Font.PLAIN, 11));
		GroupLayout gl_panel_13 = new GroupLayout(panel_13);
		gl_panel_13.setHorizontalGroup(
			gl_panel_13.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel_7, Alignment.TRAILING, GroupLayout.DEFAULT_SIZE, 98, Short.MAX_VALUE)
		);
		gl_panel_13.setVerticalGroup(
			gl_panel_13.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_13.createSequentialGroup()
					.addComponent(lblNewLabel_7, GroupLayout.DEFAULT_SIZE, 95, Short.MAX_VALUE)
					.addContainerGap())
		);
		panel_13.setLayout(gl_panel_13);
		panel_9.setLayout(gl_panel_9);
		panAges.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_45 = new JButton("New button");
		Image img = new ImageIcon(this.getClass().getResource("/excel1.png")).getImage();
		btnNewButton_45.setIcon(new ImageIcon(img));
		btnNewButton_45.setOpaque(false);
		btnNewButton_45.setBorderPainted(false);
		btnNewButton_45.setContentAreaFilled(false);
		panAges.add(btnNewButton_45, BorderLayout.CENTER);
		panDiscipline.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_44 = new JButton("New button");
		Image img1 = new ImageIcon(this.getClass().getResource("/excel1.png")).getImage();
		btnNewButton_44.setIcon(new ImageIcon(img1));
		btnNewButton_44.setOpaque(false);
		btnNewButton_44.setBorderPainted(false);
		btnNewButton_44.setContentAreaFilled(false);
		panDiscipline.add(btnNewButton_44, BorderLayout.CENTER);
		panTranscript.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_43 = new JButton("New button");
		Image img2 = new ImageIcon(this.getClass().getResource("/excel1.png")).getImage();
		btnNewButton_43.setIcon(new ImageIcon(img2));
		btnNewButton_43.setOpaque(false);
		btnNewButton_43.setBorderPainted(false);
		btnNewButton_43.setContentAreaFilled(false);
		panTranscript.add(btnNewButton_43, BorderLayout.CENTER);
		panStuList.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_42 = new JButton("New button");
		Image img3 = new ImageIcon(this.getClass().getResource("/excel1.png")).getImage();
		btnNewButton_42.setIcon(new ImageIcon(img3));
		btnNewButton_42.setOpaque(false);
		btnNewButton_42.setBorderPainted(false);
		btnNewButton_42.setContentAreaFilled(false);
		panStuList.add(btnNewButton_42, BorderLayout.CENTER);
		panel_1.setLayout(gl_panel_1);
		
		
		JPanel panel_2 = new JPanel();
		panel_2.setBackground(Color.WHITE);
		panel_2.setBorder(new EmptyBorder(0, 0, 0, 0));
		tabbedPane.addTab("Saisir Les Notes", null, panel_2, null);
		
		JPanel panel_14 = new JPanel();
		panel_14.setBackground(new Color(128, 128, 128));
		
		JPanel panNotesType = new JPanel();
		panNotesType.setBackground(new Color(238, 232, 170));
		
		JPanel panAbsenceType = new JPanel();
		panAbsenceType.setBackground(new Color(240, 248, 255));
		GroupLayout gl_panel_2 = new GroupLayout(panel_2);
		gl_panel_2.setHorizontalGroup(
			gl_panel_2.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_2.createSequentialGroup()
					.addComponent(panel_14, GroupLayout.PREFERRED_SIZE, 129, GroupLayout.PREFERRED_SIZE)
					.addGap(44)
					.addComponent(panNotesType, GroupLayout.PREFERRED_SIZE, 214, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(panAbsenceType, GroupLayout.PREFERRED_SIZE, 214, GroupLayout.PREFERRED_SIZE)
					.addContainerGap(43, Short.MAX_VALUE))
		);
		gl_panel_2.setVerticalGroup(
			gl_panel_2.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_2.createSequentialGroup()
					.addGroup(gl_panel_2.createParallelGroup(Alignment.LEADING)
						.addComponent(panel_14, GroupLayout.DEFAULT_SIZE, 268, Short.MAX_VALUE)
						.addGroup(gl_panel_2.createSequentialGroup()
							.addGap(42)
							.addGroup(gl_panel_2.createParallelGroup(Alignment.LEADING)
								.addComponent(panAbsenceType, GroupLayout.PREFERRED_SIZE, 51, GroupLayout.PREFERRED_SIZE)
								.addComponent(panNotesType, GroupLayout.PREFERRED_SIZE, 51, GroupLayout.PREFERRED_SIZE))))
					.addGap(0))
		);
		
		JPanel panel_11 = new JPanel();
		panel_11.setBackground(new Color(128, 128, 128));
		
		JLabel label_3 = new JLabel("");
		Image imgmainsy1 = new ImageIcon(this.getClass().getResource("/tip.png")).getImage();
		label_3.setIcon(new ImageIcon(imgmainsy1));
		
		JLabel label_9 = new JLabel("");
		Image imgmaguu = new ImageIcon(this.getClass().getResource("/icon2.png")).getImage();
		label_9.setIcon(new ImageIcon(imgmaguu));
		
		GroupLayout gl_panel_14 = new GroupLayout(panel_14);
		gl_panel_14.setHorizontalGroup(
			gl_panel_14.createParallelGroup(Alignment.LEADING)
				.addGroup(Alignment.TRAILING, gl_panel_14.createSequentialGroup()
					.addContainerGap()
					.addComponent(label_3, GroupLayout.PREFERRED_SIZE, 16, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
					.addGroup(gl_panel_14.createParallelGroup(Alignment.LEADING)
						.addComponent(label_9, GroupLayout.PREFERRED_SIZE, 49, GroupLayout.PREFERRED_SIZE)
						.addComponent(panel_11, GroupLayout.PREFERRED_SIZE, 98, GroupLayout.PREFERRED_SIZE))
					.addContainerGap())
		);
		gl_panel_14.setVerticalGroup(
			gl_panel_14.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_14.createSequentialGroup()
					.addContainerGap()
					.addComponent(label_9, GroupLayout.PREFERRED_SIZE, 42, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(gl_panel_14.createParallelGroup(Alignment.LEADING)
						.addComponent(panel_11, GroupLayout.PREFERRED_SIZE, 101, GroupLayout.PREFERRED_SIZE)
						.addComponent(label_3, GroupLayout.PREFERRED_SIZE, 27, GroupLayout.PREFERRED_SIZE))
					.addContainerGap(113, Short.MAX_VALUE))
		);
		
		JLabel lblNewLabel_4 = new JLabel("<html>Click on the button leading to the document you want to edit to edit the corresponding file.</html>");
		lblNewLabel_4.setFont(new Font("SansSerif", Font.PLAIN, 11));
		lblNewLabel_4.setForeground(new Color(255, 255, 255));
		GroupLayout gl_panel_11 = new GroupLayout(panel_11);
		gl_panel_11.setHorizontalGroup(
			gl_panel_11.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel_4, GroupLayout.DEFAULT_SIZE, 98, Short.MAX_VALUE)
		);
		gl_panel_11.setVerticalGroup(
			gl_panel_11.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_11.createSequentialGroup()
					.addComponent(lblNewLabel_4, GroupLayout.DEFAULT_SIZE, 95, Short.MAX_VALUE)
					.addContainerGap())
		);
		panel_11.setLayout(gl_panel_11);
		panel_14.setLayout(gl_panel_14);
		panAbsenceType.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_39 = new JButton("New button");
		btnNewButton_39.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
			}
		});
		Image img7 = new ImageIcon(this.getClass().getResource("/excel1.png")).getImage();
		btnNewButton_39.setIcon(new ImageIcon(img7));
		btnNewButton_39.setOpaque(false);
		btnNewButton_39.setBorderPainted(false);
		btnNewButton_39.setContentAreaFilled(false);
		panAbsenceType.add(btnNewButton_39, BorderLayout.CENTER);
		panNotesType.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_38 = new JButton("New button");
		Image img6 = new ImageIcon(this.getClass().getResource("/excel1.png")).getImage();
		btnNewButton_38.setIcon(new ImageIcon(img6));
		btnNewButton_38.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
			}
		});
		btnNewButton_38.setOpaque(false);
		btnNewButton_38.setBorderPainted(false);
		btnNewButton_38.setContentAreaFilled(false);
		panNotesType.add(btnNewButton_38, BorderLayout.CENTER);
		panel_2.setLayout(gl_panel_2);
		
		JPanel panel_6 = new JPanel();
		panel_6.setBackground(Color.WHITE);
		tabbedPane.addTab("Consulter Les notes", null, panel_6, null);
		
		JPanel panel_15 = new JPanel();
		panel_15.setBackground(new Color(128, 128, 128));
		
		JPanel panNoteSeq1 = new JPanel();
		panNoteSeq1.setBackground(new Color(230, 230, 250));
		
		JPanel panNoteSeq2 = new JPanel();
		panNoteSeq2.setBackground(new Color(233, 150, 122));
		
		JPanel panNoteSeq3 = new JPanel();
		panNoteSeq3.setBackground(new Color(250, 235, 215));
		
		JPanel panNoteSeq4 = new JPanel();
		panNoteSeq4.setBackground(new Color(250, 240, 230));
		
		JPanel panNoteSeq5 = new JPanel();
		panNoteSeq5.setBackground(new Color(255, 192, 203));
		
		JPanel panNoteSeq6 = new JPanel();
		panNoteSeq6.setBackground(new Color(255, 215, 0));
		GroupLayout gl_panel_6 = new GroupLayout(panel_6);
		gl_panel_6.setHorizontalGroup(
			gl_panel_6.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_6.createSequentialGroup()
					.addComponent(panel_15, GroupLayout.PREFERRED_SIZE, 129, GroupLayout.PREFERRED_SIZE)
					.addGap(39)
					.addGroup(gl_panel_6.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_panel_6.createSequentialGroup()
							.addComponent(panNoteSeq1, GroupLayout.PREFERRED_SIZE, 214, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.UNRELATED)
							.addComponent(panNoteSeq2, GroupLayout.PREFERRED_SIZE, 214, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_panel_6.createSequentialGroup()
							.addComponent(panNoteSeq3, GroupLayout.PREFERRED_SIZE, 214, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.UNRELATED)
							.addComponent(panNoteSeq4, GroupLayout.PREFERRED_SIZE, 214, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_panel_6.createSequentialGroup()
							.addComponent(panNoteSeq5, GroupLayout.PREFERRED_SIZE, 214, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.UNRELATED)
							.addComponent(panNoteSeq6, GroupLayout.PREFERRED_SIZE, 214, GroupLayout.PREFERRED_SIZE)))
					.addContainerGap(42, Short.MAX_VALUE))
		);
		gl_panel_6.setVerticalGroup(
			gl_panel_6.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_6.createSequentialGroup()
					.addGroup(gl_panel_6.createParallelGroup(Alignment.LEADING)
						.addComponent(panel_15, GroupLayout.DEFAULT_SIZE, 268, Short.MAX_VALUE)
						.addGroup(gl_panel_6.createSequentialGroup()
							.addGap(31)
							.addGroup(gl_panel_6.createParallelGroup(Alignment.LEADING)
								.addComponent(panNoteSeq2, GroupLayout.PREFERRED_SIZE, 51, GroupLayout.PREFERRED_SIZE)
								.addComponent(panNoteSeq1, GroupLayout.PREFERRED_SIZE, 51, GroupLayout.PREFERRED_SIZE))
							.addPreferredGap(ComponentPlacement.UNRELATED)
							.addGroup(gl_panel_6.createParallelGroup(Alignment.LEADING)
								.addComponent(panNoteSeq4, GroupLayout.PREFERRED_SIZE, 51, GroupLayout.PREFERRED_SIZE)
								.addComponent(panNoteSeq3, GroupLayout.PREFERRED_SIZE, 51, GroupLayout.PREFERRED_SIZE))
							.addPreferredGap(ComponentPlacement.UNRELATED)
							.addGroup(gl_panel_6.createParallelGroup(Alignment.LEADING)
								.addComponent(panNoteSeq6, GroupLayout.PREFERRED_SIZE, 51, GroupLayout.PREFERRED_SIZE)
								.addComponent(panNoteSeq5, GroupLayout.PREFERRED_SIZE, 51, GroupLayout.PREFERRED_SIZE))))
					.addGap(0))
		);
		
		JPanel panel_10 = new JPanel();
		panel_10.setBackground(new Color(128, 128, 128));
		
		JLabel label_2 = new JLabel("");
		Image imgmainsm13 = new ImageIcon(this.getClass().getResource("/tip.png")).getImage();
		label_2.setIcon(new ImageIcon(imgmainsm13));
		
		JLabel label_10 = new JLabel("");
		Image imgmagrr = new ImageIcon(this.getClass().getResource("/icon2.png")).getImage();
		label_10.setIcon(new ImageIcon(imgmagrr));
		GroupLayout gl_panel_15 = new GroupLayout(panel_15);
		gl_panel_15.setHorizontalGroup(
			gl_panel_15.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_15.createSequentialGroup()
					.addContainerGap()
					.addComponent(label_2, GroupLayout.PREFERRED_SIZE, 16, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(gl_panel_15.createParallelGroup(Alignment.LEADING)
						.addComponent(label_10, GroupLayout.PREFERRED_SIZE, 49, GroupLayout.PREFERRED_SIZE)
						.addComponent(panel_10, GroupLayout.PREFERRED_SIZE, 98, GroupLayout.PREFERRED_SIZE))
					.addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
		);
		gl_panel_15.setVerticalGroup(
			gl_panel_15.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_15.createSequentialGroup()
					.addContainerGap()
					.addComponent(label_10, GroupLayout.PREFERRED_SIZE, 42, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(gl_panel_15.createParallelGroup(Alignment.LEADING)
						.addComponent(panel_10, GroupLayout.PREFERRED_SIZE, 101, GroupLayout.PREFERRED_SIZE)
						.addComponent(label_2, GroupLayout.PREFERRED_SIZE, 27, GroupLayout.PREFERRED_SIZE))
					.addContainerGap(113, Short.MAX_VALUE))
		);
		
		JLabel lblNewLabel_3 = new JLabel("<html>Click on the button leading to the document you want to edit to edit the corresponding file.</html>");
		lblNewLabel_3.setFont(new Font("SansSerif", Font.PLAIN, 11));
		lblNewLabel_3.setForeground(new Color(255, 255, 255));
		GroupLayout gl_panel_10 = new GroupLayout(panel_10);
		gl_panel_10.setHorizontalGroup(
			gl_panel_10.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel_3, Alignment.TRAILING, GroupLayout.DEFAULT_SIZE, 98, Short.MAX_VALUE)
		);
		gl_panel_10.setVerticalGroup(
			gl_panel_10.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_10.createSequentialGroup()
					.addComponent(lblNewLabel_3, GroupLayout.DEFAULT_SIZE, 95, Short.MAX_VALUE)
					.addContainerGap())
		);
		panel_10.setLayout(gl_panel_10);
		panel_15.setLayout(gl_panel_15);
		panNoteSeq6.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_29 = new JButton("New button");
		Image img14 = new ImageIcon(this.getClass().getResource("/excel1.png")).getImage();
		btnNewButton_29.setIcon(new ImageIcon(img14));
		btnNewButton_29.setOpaque(false);
		btnNewButton_29.setBorderPainted(false);
		btnNewButton_29.setContentAreaFilled(false);
		panNoteSeq6.add(btnNewButton_29, BorderLayout.CENTER);
		panNoteSeq5.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_28 = new JButton("New button");
		Image img10 = new ImageIcon(this.getClass().getResource("/excel1.png")).getImage();
		btnNewButton_28.setIcon(new ImageIcon(img10));
		btnNewButton_28.setOpaque(false);
		btnNewButton_28.setBorderPainted(false);
		btnNewButton_28.setContentAreaFilled(false);
		panNoteSeq5.add(btnNewButton_28, BorderLayout.CENTER);
		panNoteSeq4.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_27 = new JButton("New button");
		Image img12 = new ImageIcon(this.getClass().getResource("/excel1.png")).getImage();
		btnNewButton_27.setIcon(new ImageIcon(img12));
		btnNewButton_27.setOpaque(false);
		btnNewButton_27.setBorderPainted(false);
		btnNewButton_27.setContentAreaFilled(false);
		panNoteSeq4.add(btnNewButton_27, BorderLayout.CENTER);
		panNoteSeq3.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_26 = new JButton("New button");
		Image img11 = new ImageIcon(this.getClass().getResource("/excel1.png")).getImage();
		btnNewButton_26.setIcon(new ImageIcon(img11));
		btnNewButton_26.setOpaque(false);
		btnNewButton_26.setBorderPainted(false);
		btnNewButton_26.setContentAreaFilled(false);
		panNoteSeq3.add(btnNewButton_26, BorderLayout.CENTER);
		panNoteSeq2.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_25 = new JButton("New button");
		Image img9 = new ImageIcon(this.getClass().getResource("/excel1.png")).getImage();
		btnNewButton_25.setIcon(new ImageIcon(img9));
		btnNewButton_25.setOpaque(false);
		btnNewButton_25.setBorderPainted(false);
		btnNewButton_25.setContentAreaFilled(false);
		panNoteSeq2.add(btnNewButton_25, BorderLayout.CENTER);
		panNoteSeq1.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_24 = new JButton("New button");
		btnNewButton_24.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
			}
		});
		Image img8 = new ImageIcon(this.getClass().getResource("/excel1.png")).getImage();
		btnNewButton_24.setIcon(new ImageIcon(img8));
		btnNewButton_24.setOpaque(false);
		btnNewButton_24.setBorderPainted(false);
		btnNewButton_24.setContentAreaFilled(false);
		panNoteSeq1.add(btnNewButton_24, BorderLayout.CENTER);
		panel_6.setLayout(gl_panel_6);
		
		JPanel panel_3 = new JPanel();
		panel_3.setBorder(new EmptyBorder(0, 0, 0, 0));
		panel_3.setBackground(Color.WHITE);
		tabbedPane.addTab("Imprimer les Pvs", null, panel_3, null);
		
		JPanel panel_16 = new JPanel();
		panel_16.setBackground(new Color(128, 128, 128));
		
		JPanel panPVSeq1 = new JPanel();
		panPVSeq1.setBackground(new Color(240, 255, 255));
		
		JPanel panPVSeq3 = new JPanel();
		panPVSeq3.setBackground(new Color(255, 235, 205));
		
		JPanel panPVSeq5 = new JPanel();
		panPVSeq5.setBackground(new Color(255, 240, 245));
		
		JPanel panPVSeq7 = new JPanel();
		panPVSeq7.setBackground(new Color(238, 232, 170));
		
		JPanel panPVSeq9 = new JPanel();
		panPVSeq9.setBackground(new Color(245, 245, 245));
		
		JPanel panPVSeq11 = new JPanel();
		panPVSeq11.setBackground(new Color(250, 240, 230));
		
		JPanel panPVSeq2 = new JPanel();
		panPVSeq2.setBackground(new Color(255, 222, 173));
		
		JPanel panPVSeq4 = new JPanel();
		panPVSeq4.setBackground(new Color(253, 245, 230));
		
		JPanel panPVSeq6 = new JPanel();
		panPVSeq6.setBackground(new Color(255, 250, 205));
		
		JPanel panPVSeq8 = new JPanel();
		panPVSeq8.setBackground(new Color(245, 255, 250));
		
		JPanel panPVSeq10 = new JPanel();
		panPVSeq10.setBackground(new Color(255, 192, 203));
		
		JPanel panPVSeq12 = new JPanel();
		panPVSeq12.setBackground(new Color(240, 248, 255));
		
		JPanel panPV = new JPanel();
		panPV.setBackground(new Color(240, 128, 128));
		
		JPanel panRectoPV = new JPanel();
		panRectoPV.setBackground(new Color(240, 230, 140));
		
		JPanel panRectoPVSeq1 = new JPanel();
		panRectoPVSeq1.setBackground(new Color(230, 230, 250));
		
		JPanel panRectoPVSeq2 = new JPanel();
		panRectoPVSeq2.setBackground(new Color(222, 184, 135));
		
		JPanel panRectoPVSeq3 = new JPanel();
		panRectoPVSeq3.setBackground(new Color(135, 206, 235));
		
		JPanel panRectoPVSeq4 = new JPanel();
		panRectoPVSeq4.setBackground(new Color(245, 222, 179));
		
		JPanel panRectoPVSeq5 = new JPanel();
		panRectoPVSeq5.setBackground(new Color(238, 232, 170));
		
		JPanel panRectoPVSeq6 = new JPanel();
		panRectoPVSeq6.setBackground(new Color(255, 250, 205));
		
		JPanel panRectoPVSeq7 = new JPanel();
		panRectoPVSeq7.setBackground(new Color(230, 230, 250));
		
		JPanel panRectoPVSeq8 = new JPanel();
		panRectoPVSeq8.setBackground(new Color(211, 211, 211));
		
		JPanel panRectoPVSeq9 = new JPanel();
		panRectoPVSeq9.setBackground(new Color(250, 240, 230));
		
		JPanel panRectoPVSeq10 = new JPanel();
		panRectoPVSeq10.setBackground(new Color(255, 228, 196));
		
		JPanel panRectoPVSeq11 = new JPanel();
		panRectoPVSeq11.setBackground(new Color(255, 228, 225));
		
		JPanel panRectoPVSeq12 = new JPanel();
		panRectoPVSeq12.setBackground(new Color(233, 150, 122));
		GroupLayout gl_panel_3 = new GroupLayout(panel_3);
		gl_panel_3.setHorizontalGroup(
			gl_panel_3.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_3.createSequentialGroup()
					.addComponent(panel_16, GroupLayout.PREFERRED_SIZE, 129, GroupLayout.PREFERRED_SIZE)
					.addGap(6)
					.addGroup(gl_panel_3.createParallelGroup(Alignment.LEADING)
						.addComponent(panPV, GroupLayout.PREFERRED_SIZE, 196, GroupLayout.PREFERRED_SIZE)
						.addGroup(gl_panel_3.createSequentialGroup()
							.addComponent(panPVSeq1, GroupLayout.PREFERRED_SIZE, 95, GroupLayout.PREFERRED_SIZE)
							.addGap(6)
							.addComponent(panPVSeq2, GroupLayout.PREFERRED_SIZE, 95, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_panel_3.createSequentialGroup()
							.addComponent(panPVSeq3, GroupLayout.PREFERRED_SIZE, 95, GroupLayout.PREFERRED_SIZE)
							.addGap(6)
							.addComponent(panPVSeq4, GroupLayout.PREFERRED_SIZE, 95, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_panel_3.createSequentialGroup()
							.addComponent(panPVSeq5, GroupLayout.PREFERRED_SIZE, 95, GroupLayout.PREFERRED_SIZE)
							.addGap(6)
							.addComponent(panPVSeq6, GroupLayout.PREFERRED_SIZE, 95, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_panel_3.createSequentialGroup()
							.addComponent(panPVSeq7, GroupLayout.PREFERRED_SIZE, 95, GroupLayout.PREFERRED_SIZE)
							.addGap(6)
							.addComponent(panPVSeq8, GroupLayout.PREFERRED_SIZE, 95, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_panel_3.createSequentialGroup()
							.addComponent(panPVSeq9, GroupLayout.PREFERRED_SIZE, 95, GroupLayout.PREFERRED_SIZE)
							.addGap(6)
							.addComponent(panPVSeq10, GroupLayout.PREFERRED_SIZE, 95, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_panel_3.createSequentialGroup()
							.addComponent(panPVSeq11, GroupLayout.PREFERRED_SIZE, 95, GroupLayout.PREFERRED_SIZE)
							.addGap(6)
							.addComponent(panPVSeq12, GroupLayout.PREFERRED_SIZE, 95, GroupLayout.PREFERRED_SIZE)))
					.addGap(12)
					.addGroup(gl_panel_3.createParallelGroup(Alignment.LEADING)
						.addComponent(panRectoPV, GroupLayout.PREFERRED_SIZE, 293, GroupLayout.PREFERRED_SIZE)
						.addGroup(gl_panel_3.createSequentialGroup()
							.addComponent(panRectoPVSeq1, GroupLayout.PREFERRED_SIZE, 141, GroupLayout.PREFERRED_SIZE)
							.addGap(12)
							.addComponent(panRectoPVSeq2, GroupLayout.PREFERRED_SIZE, 141, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_panel_3.createSequentialGroup()
							.addComponent(panRectoPVSeq3, GroupLayout.PREFERRED_SIZE, 141, GroupLayout.PREFERRED_SIZE)
							.addGap(12)
							.addComponent(panRectoPVSeq4, GroupLayout.PREFERRED_SIZE, 141, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_panel_3.createSequentialGroup()
							.addComponent(panRectoPVSeq5, GroupLayout.PREFERRED_SIZE, 141, GroupLayout.PREFERRED_SIZE)
							.addGap(12)
							.addComponent(panRectoPVSeq6, GroupLayout.PREFERRED_SIZE, 141, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_panel_3.createSequentialGroup()
							.addComponent(panRectoPVSeq7, GroupLayout.PREFERRED_SIZE, 141, GroupLayout.PREFERRED_SIZE)
							.addGap(12)
							.addComponent(panRectoPVSeq8, GroupLayout.PREFERRED_SIZE, 141, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_panel_3.createSequentialGroup()
							.addComponent(panRectoPVSeq9, GroupLayout.PREFERRED_SIZE, 141, GroupLayout.PREFERRED_SIZE)
							.addGap(12)
							.addComponent(panRectoPVSeq10, GroupLayout.PREFERRED_SIZE, 141, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_panel_3.createSequentialGroup()
							.addComponent(panRectoPVSeq11, GroupLayout.PREFERRED_SIZE, 141, GroupLayout.PREFERRED_SIZE)
							.addGap(12)
							.addComponent(panRectoPVSeq12, GroupLayout.PREFERRED_SIZE, 141, GroupLayout.PREFERRED_SIZE))))
		);
		gl_panel_3.setVerticalGroup(
			gl_panel_3.createParallelGroup(Alignment.LEADING)
				.addComponent(panel_16, GroupLayout.DEFAULT_SIZE, 268, Short.MAX_VALUE)
				.addGroup(gl_panel_3.createSequentialGroup()
					.addGap(6)
					.addComponent(panPV, GroupLayout.PREFERRED_SIZE, 32, GroupLayout.PREFERRED_SIZE)
					.addGap(6)
					.addGroup(gl_panel_3.createParallelGroup(Alignment.LEADING)
						.addComponent(panPVSeq1, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE)
						.addComponent(panPVSeq2, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE))
					.addGap(6)
					.addGroup(gl_panel_3.createParallelGroup(Alignment.LEADING)
						.addComponent(panPVSeq3, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE)
						.addComponent(panPVSeq4, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE))
					.addGap(6)
					.addGroup(gl_panel_3.createParallelGroup(Alignment.LEADING)
						.addComponent(panPVSeq5, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE)
						.addComponent(panPVSeq6, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE))
					.addGap(6)
					.addGroup(gl_panel_3.createParallelGroup(Alignment.LEADING)
						.addComponent(panPVSeq7, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE)
						.addComponent(panPVSeq8, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE))
					.addGap(6)
					.addGroup(gl_panel_3.createParallelGroup(Alignment.LEADING)
						.addComponent(panPVSeq9, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE)
						.addComponent(panPVSeq10, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE))
					.addGap(6)
					.addGroup(gl_panel_3.createParallelGroup(Alignment.LEADING)
						.addComponent(panPVSeq11, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE)
						.addComponent(panPVSeq12, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE)))
				.addGroup(gl_panel_3.createSequentialGroup()
					.addGap(6)
					.addComponent(panRectoPV, GroupLayout.PREFERRED_SIZE, 32, GroupLayout.PREFERRED_SIZE)
					.addGap(6)
					.addGroup(gl_panel_3.createParallelGroup(Alignment.LEADING)
						.addComponent(panRectoPVSeq1, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE)
						.addComponent(panRectoPVSeq2, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE))
					.addGap(6)
					.addGroup(gl_panel_3.createParallelGroup(Alignment.LEADING)
						.addComponent(panRectoPVSeq3, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE)
						.addComponent(panRectoPVSeq4, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE))
					.addGap(6)
					.addGroup(gl_panel_3.createParallelGroup(Alignment.LEADING)
						.addComponent(panRectoPVSeq5, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE)
						.addComponent(panRectoPVSeq6, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE))
					.addGap(6)
					.addGroup(gl_panel_3.createParallelGroup(Alignment.LEADING)
						.addComponent(panRectoPVSeq7, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE)
						.addComponent(panRectoPVSeq8, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE))
					.addGap(6)
					.addGroup(gl_panel_3.createParallelGroup(Alignment.LEADING)
						.addComponent(panRectoPVSeq9, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE)
						.addComponent(panRectoPVSeq10, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE))
					.addGap(6)
					.addGroup(gl_panel_3.createParallelGroup(Alignment.LEADING)
						.addComponent(panRectoPVSeq11, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE)
						.addComponent(panRectoPVSeq12, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE)))
		);
		
		JLabel lblNewLabel_1 = new JLabel("Recto Proc\u00E8s-Verbal");
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
		GroupLayout gl_panRectoPV = new GroupLayout(panRectoPV);
		gl_panRectoPV.setHorizontalGroup(
			gl_panRectoPV.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel_1, GroupLayout.DEFAULT_SIZE, 293, Short.MAX_VALUE)
		);
		gl_panRectoPV.setVerticalGroup(
			gl_panRectoPV.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel_1, GroupLayout.DEFAULT_SIZE, 32, Short.MAX_VALUE)
		);
		panRectoPV.setLayout(gl_panRectoPV);
		
		JLabel lblNewLabel = new JLabel("Proc\u00E8s-Verbal");
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		GroupLayout gl_panPV = new GroupLayout(panPV);
		gl_panPV.setHorizontalGroup(
			gl_panPV.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel, GroupLayout.DEFAULT_SIZE, 196, Short.MAX_VALUE)
		);
		gl_panPV.setVerticalGroup(
			gl_panPV.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel, GroupLayout.DEFAULT_SIZE, 32, Short.MAX_VALUE)
		);
		panPV.setLayout(gl_panPV);
		
		JPanel panel_8 = new JPanel();
		panel_8.setBackground(new Color(128, 128, 128));
		
		JLabel label_1 = new JLabel("");
		Image imgmainsm12 = new ImageIcon(this.getClass().getResource("/tip.png")).getImage();
		label_1.setIcon(new ImageIcon(imgmainsm12));
		
		JLabel label_11 = new JLabel("");
		Image imgmagll = new ImageIcon(this.getClass().getResource("/icon2.png")).getImage();
		label_11.setIcon(new ImageIcon(imgmagll));
		GroupLayout gl_panel_16 = new GroupLayout(panel_16);
		gl_panel_16.setHorizontalGroup(
			gl_panel_16.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_16.createSequentialGroup()
					.addContainerGap()
					.addComponent(label_1, GroupLayout.PREFERRED_SIZE, 16, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(gl_panel_16.createParallelGroup(Alignment.LEADING)
						.addComponent(label_11, GroupLayout.PREFERRED_SIZE, 49, GroupLayout.PREFERRED_SIZE)
						.addComponent(panel_8, GroupLayout.PREFERRED_SIZE, 98, GroupLayout.PREFERRED_SIZE))
					.addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
		);
		gl_panel_16.setVerticalGroup(
			gl_panel_16.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_16.createSequentialGroup()
					.addContainerGap()
					.addComponent(label_11, GroupLayout.PREFERRED_SIZE, 42, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(gl_panel_16.createParallelGroup(Alignment.LEADING)
						.addComponent(panel_8, GroupLayout.PREFERRED_SIZE, 101, GroupLayout.PREFERRED_SIZE)
						.addComponent(label_1, GroupLayout.PREFERRED_SIZE, 27, GroupLayout.PREFERRED_SIZE))
					.addContainerGap(113, Short.MAX_VALUE))
		);
		
		JLabel lblNewLabel_2 = new JLabel("<html>Click on the button leading to the document you want to edit to edit the corresponding file.</html>");
		lblNewLabel_2.setFont(new Font("SansSerif", Font.PLAIN, 11));
		lblNewLabel_2.setForeground(new Color(255, 255, 255));
		GroupLayout gl_panel_8 = new GroupLayout(panel_8);
		gl_panel_8.setHorizontalGroup(
			gl_panel_8.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_8.createSequentialGroup()
					.addComponent(lblNewLabel_2, GroupLayout.DEFAULT_SIZE, 92, Short.MAX_VALUE)
					.addContainerGap())
		);
		gl_panel_8.setVerticalGroup(
			gl_panel_8.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_8.createSequentialGroup()
					.addComponent(lblNewLabel_2, GroupLayout.DEFAULT_SIZE, 95, Short.MAX_VALUE)
					.addContainerGap())
		);
		panel_8.setLayout(gl_panel_8);
		panel_16.setLayout(gl_panel_16);
		panRectoPVSeq12.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_23 = new JButton("New button");
		btnNewButton_23.setFont(new Font("SansSerif", Font.PLAIN, 11));
		Image imgs23 = new ImageIcon(this.getClass().getResource("/Excel-icon.png")).getImage();
		btnNewButton_23.setIcon(new ImageIcon(imgs23));
		btnNewButton_23.setOpaque(false);
		btnNewButton_23.setBorderPainted(false);
		btnNewButton_23.setContentAreaFilled(false);
		panRectoPVSeq12.add(btnNewButton_23, BorderLayout.CENTER);
		panRectoPVSeq11.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_17 = new JButton("New button");
		btnNewButton_17.setFont(new Font("SansSerif", Font.PLAIN, 11));
		Image imgs22 = new ImageIcon(this.getClass().getResource("/Excel-icon.png")).getImage();
		btnNewButton_17.setIcon(new ImageIcon(imgs22));
		btnNewButton_17.setOpaque(false);
		btnNewButton_17.setBorderPainted(false);
		btnNewButton_17.setContentAreaFilled(false);
		panRectoPVSeq11.add(btnNewButton_17, BorderLayout.CENTER);
		panRectoPVSeq10.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_22 = new JButton("New button");
		btnNewButton_22.setFont(new Font("SansSerif", Font.PLAIN, 11));
		Image imgs21 = new ImageIcon(this.getClass().getResource("/Excel-icon.png")).getImage();
		btnNewButton_22.setIcon(new ImageIcon(imgs21));
		btnNewButton_22.setOpaque(false);
		btnNewButton_22.setBorderPainted(false);
		btnNewButton_22.setContentAreaFilled(false);
		panRectoPVSeq10.add(btnNewButton_22, BorderLayout.CENTER);
		panRectoPVSeq9.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_16 = new JButton("New button");
		btnNewButton_16.setFont(new Font("SansSerif", Font.PLAIN, 11));
		Image imgs20 = new ImageIcon(this.getClass().getResource("/Excel-icon.png")).getImage();
		btnNewButton_16.setIcon(new ImageIcon(imgs20));
		btnNewButton_16.setOpaque(false);
		btnNewButton_16.setBorderPainted(false);
		btnNewButton_16.setContentAreaFilled(false);
		panRectoPVSeq9.add(btnNewButton_16, BorderLayout.CENTER);
		panRectoPVSeq8.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_21 = new JButton("New button");
		btnNewButton_21.setFont(new Font("SansSerif", Font.PLAIN, 11));
		Image imgs19 = new ImageIcon(this.getClass().getResource("/Excel-icon.png")).getImage();
		btnNewButton_21.setIcon(new ImageIcon(imgs19));
		btnNewButton_21.setOpaque(false);
		btnNewButton_21.setBorderPainted(false);
		btnNewButton_21.setContentAreaFilled(false);
		panRectoPVSeq8.add(btnNewButton_21, BorderLayout.CENTER);
		panRectoPVSeq7.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_15 = new JButton("New button");
		btnNewButton_15.setFont(new Font("SansSerif", Font.PLAIN, 11));
		Image imgs18 = new ImageIcon(this.getClass().getResource("/Excel-icon.png")).getImage();
		btnNewButton_15.setIcon(new ImageIcon(imgs18));
		btnNewButton_15.setOpaque(false);
		btnNewButton_15.setBorderPainted(false);
		btnNewButton_15.setContentAreaFilled(false);
		panRectoPVSeq7.add(btnNewButton_15, BorderLayout.CENTER);		
		panRectoPVSeq6.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_20 = new JButton("New button");
		btnNewButton_20.setFont(new Font("SansSerif", Font.PLAIN, 11));
		Image imgs17 = new ImageIcon(this.getClass().getResource("/Excel-icon.png")).getImage();
		btnNewButton_20.setIcon(new ImageIcon(imgs17));
		btnNewButton_20.setOpaque(false);
		btnNewButton_20.setBorderPainted(false);
		btnNewButton_20.setContentAreaFilled(false);
		panRectoPVSeq6.add(btnNewButton_20, BorderLayout.CENTER);	
		panRectoPVSeq5.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_14 = new JButton("New button");
		btnNewButton_14.setFont(new Font("SansSerif", Font.PLAIN, 11));
		Image imgs16 = new ImageIcon(this.getClass().getResource("/Excel-icon.png")).getImage();
		btnNewButton_14.setIcon(new ImageIcon(imgs16));
		btnNewButton_14.setOpaque(false);
		btnNewButton_14.setBorderPainted(false);
		btnNewButton_14.setContentAreaFilled(false);
		panRectoPVSeq5.add(btnNewButton_14, BorderLayout.CENTER);		
		panRectoPVSeq3.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_13 = new JButton("New button");
		btnNewButton_13.setFont(new Font("SansSerif", Font.PLAIN, 11));
		Image imgs15 = new ImageIcon(this.getClass().getResource("/Excel-icon.png")).getImage();
		btnNewButton_13.setIcon(new ImageIcon(imgs15));
		btnNewButton_13.setOpaque(false);
		btnNewButton_13.setBorderPainted(false);
		btnNewButton_13.setContentAreaFilled(false);
		panRectoPVSeq3.add(btnNewButton_13, BorderLayout.CENTER);		
		panRectoPVSeq4.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_19 = new JButton("New button");
		btnNewButton_19.setFont(new Font("SansSerif", Font.PLAIN, 11));
		Image imgs14 = new ImageIcon(this.getClass().getResource("/Excel-icon.png")).getImage();
		btnNewButton_19.setIcon(new ImageIcon(imgs14));
		btnNewButton_19.setOpaque(false);
		btnNewButton_19.setBorderPainted(false);
		btnNewButton_19.setContentAreaFilled(false);
		panRectoPVSeq4.add(btnNewButton_19, BorderLayout.CENTER);
		panRectoPVSeq2.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_18 = new JButton("New button");
		btnNewButton_18.setFont(new Font("SansSerif", Font.PLAIN, 11));
		Image imgs13 = new ImageIcon(this.getClass().getResource("/Excel-icon.png")).getImage();
		btnNewButton_18.setIcon(new ImageIcon(imgs13));
		btnNewButton_18.setOpaque(false);
		btnNewButton_18.setBorderPainted(false);
		btnNewButton_18.setContentAreaFilled(false);
		panRectoPVSeq2.add(btnNewButton_18, BorderLayout.CENTER);
		panRectoPVSeq1.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_12 = new JButton("New button");
		btnNewButton_12.setFont(new Font("SansSerif", Font.PLAIN, 11));
		Image imgs12 = new ImageIcon(this.getClass().getResource("/Excel-icon.png")).getImage();
		btnNewButton_12.setIcon(new ImageIcon(imgs12));
		btnNewButton_12.setOpaque(false);
		btnNewButton_12.setBorderPainted(false);
		btnNewButton_12.setContentAreaFilled(false);
		panRectoPVSeq1.add(btnNewButton_12, BorderLayout.CENTER);		
		panPVSeq12.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_11 = new JButton("New button");
		btnNewButton_11.setFont(new Font("SansSerif", Font.PLAIN, 11));
		Image imgs11 = new ImageIcon(this.getClass().getResource("/Excel-icon.png")).getImage();
		btnNewButton_11.setIcon(new ImageIcon(imgs11));
		btnNewButton_11.setOpaque(false);
		btnNewButton_11.setBorderPainted(false);
		btnNewButton_11.setContentAreaFilled(false);
		panPVSeq12.add(btnNewButton_11, BorderLayout.CENTER);		
		panPVSeq11.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_10 = new JButton("New button");
		btnNewButton_10.setFont(new Font("SansSerif", Font.PLAIN, 11));
		Image imgs10 = new ImageIcon(this.getClass().getResource("/Excel-icon.png")).getImage();
		btnNewButton_10.setIcon(new ImageIcon(imgs10));
		btnNewButton_10.setOpaque(false);
		btnNewButton_10.setBorderPainted(false);
		btnNewButton_10.setContentAreaFilled(false);
		panPVSeq11.add(btnNewButton_10, BorderLayout.CENTER);
		panPVSeq10.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_9 = new JButton("New button");
		btnNewButton_9.setFont(new Font("SansSerif", Font.PLAIN, 11));
		Image imgs9 = new ImageIcon(this.getClass().getResource("/Excel-icon.png")).getImage();
		btnNewButton_9.setIcon(new ImageIcon(imgs9));
		btnNewButton_9.setOpaque(false);
		btnNewButton_9.setBorderPainted(false);
		btnNewButton_9.setContentAreaFilled(false);
		panPVSeq10.add(btnNewButton_9, BorderLayout.CENTER);
		panPVSeq9.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_8 = new JButton("New button");
		btnNewButton_8.setFont(new Font("SansSerif", Font.PLAIN, 11));
		Image imgs8 = new ImageIcon(this.getClass().getResource("/Excel-icon.png")).getImage();
		btnNewButton_8.setIcon(new ImageIcon(imgs8));
		btnNewButton_8.setOpaque(false);
		btnNewButton_8.setBorderPainted(false);
		btnNewButton_8.setContentAreaFilled(false);
		panPVSeq9.add(btnNewButton_8, BorderLayout.CENTER);
		panPVSeq8.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_7 = new JButton("New button");
		btnNewButton_7.setFont(new Font("SansSerif", Font.PLAIN, 11));
		Image imgs7 = new ImageIcon(this.getClass().getResource("/Excel-icon.png")).getImage();
		btnNewButton_7.setIcon(new ImageIcon(imgs7));
		btnNewButton_7.setOpaque(false);
		btnNewButton_7.setBorderPainted(false);
		btnNewButton_7.setContentAreaFilled(false);
		panPVSeq8.add(btnNewButton_7, BorderLayout.CENTER);
		panPVSeq7.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_6 = new JButton("New button");
		btnNewButton_6.setFont(new Font("SansSerif", Font.PLAIN, 11));
		Image imgs6 = new ImageIcon(this.getClass().getResource("/Excel-icon.png")).getImage();
		btnNewButton_6.setIcon(new ImageIcon(imgs6));
		btnNewButton_6.setOpaque(false);
		btnNewButton_6.setBorderPainted(false);
		btnNewButton_6.setContentAreaFilled(false);
		panPVSeq7.add(btnNewButton_6, BorderLayout.CENTER);
		panPVSeq6.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_5 = new JButton("New button");
		btnNewButton_5.setFont(new Font("SansSerif", Font.PLAIN, 11));
		Image imgs5 = new ImageIcon(this.getClass().getResource("/Excel-icon.png")).getImage();
		btnNewButton_5.setIcon(new ImageIcon(imgs5));
		btnNewButton_5.setOpaque(false);
		btnNewButton_5.setBorderPainted(false);
		btnNewButton_5.setContentAreaFilled(false);
		panPVSeq6.add(btnNewButton_5, BorderLayout.CENTER);
		panPVSeq5.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_4 = new JButton("New button");
		btnNewButton_4.setFont(new Font("SansSerif", Font.PLAIN, 11));
		Image imgs4 = new ImageIcon(this.getClass().getResource("/Excel-icon.png")).getImage();
		btnNewButton_4.setIcon(new ImageIcon(imgs4));
		btnNewButton_4.setOpaque(false);
		btnNewButton_4.setBorderPainted(false);
		btnNewButton_4.setContentAreaFilled(false);
		panPVSeq5.add(btnNewButton_4, BorderLayout.CENTER);
		panPVSeq4.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_3 = new JButton("New button");
		btnNewButton_3.setFont(new Font("SansSerif", Font.PLAIN, 11));
		Image imgs3 = new ImageIcon(this.getClass().getResource("/Excel-icon.png")).getImage();
		btnNewButton_3.setIcon(new ImageIcon(imgs3));
		btnNewButton_3.setOpaque(false);
		btnNewButton_3.setBorderPainted(false);
		btnNewButton_3.setContentAreaFilled(false);
		panPVSeq4.add(btnNewButton_3, BorderLayout.CENTER);
		panPVSeq2.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_1 = new JButton("New button");
		btnNewButton_1.setFont(new Font("SansSerif", Font.PLAIN, 11));
		Image imgs2 = new ImageIcon(this.getClass().getResource("/Excel-icon.png")).getImage();
		btnNewButton_1.setIcon(new ImageIcon(imgs2));
		btnNewButton_1.setOpaque(false);
		btnNewButton_1.setBorderPainted(false);
		btnNewButton_1.setContentAreaFilled(false);
		panPVSeq2.add(btnNewButton_1, BorderLayout.CENTER);
		panPVSeq3.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_2 = new JButton("New button");
		btnNewButton_2.setFont(new Font("SansSerif", Font.PLAIN, 11));
		Image imgs1 = new ImageIcon(this.getClass().getResource("/Excel-icon.png")).getImage();
		btnNewButton_2.setIcon(new ImageIcon(imgs1));
		btnNewButton_2.setOpaque(false);
		btnNewButton_2.setBorderPainted(false);
		btnNewButton_2.setContentAreaFilled(false);
		panPVSeq3.add(btnNewButton_2, BorderLayout.CENTER);
		panPVSeq1.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton = new JButton("New button");
		btnNewButton.setFont(new Font("SansSerif", Font.PLAIN, 11));
		Image imgs = new ImageIcon(this.getClass().getResource("/Excel-icon.png")).getImage();
		btnNewButton.setIcon(new ImageIcon(imgs));
		btnNewButton.setOpaque(false);
		btnNewButton.setBorderPainted(false);
		btnNewButton.setContentAreaFilled(false);
		panPVSeq1.add(btnNewButton, BorderLayout.CENTER);
		panel_3.setLayout(gl_panel_3);
		
		JPanel panel_4 = new JPanel();
		panel_4.setBackground(Color.WHITE);
		panel_4.setBorder(new EmptyBorder(0, 0, 0, 0));
		tabbedPane.addTab("Imprimer les Buletins", null, panel_4, null);
		
		JPanel panel_17 = new JPanel();
		panel_17.setBackground(new Color(128, 128, 128));
		
		JPanel panel_52 = new JPanel();
		panel_52.setBackground(new Color(250, 240, 230));
		
		JPanel panel_53 = new JPanel();
		panel_53.setBackground(new Color(255, 228, 225));
		
		JPanel panel_54 = new JPanel();
		panel_54.setBackground(new Color(255, 248, 220));
		
		JPanel panel_55 = new JPanel();
		panel_55.setBackground(new Color(255, 250, 250));
		
		JPanel panel_56 = new JPanel();
		panel_56.setBackground(new Color(240, 255, 240));
		
		JPanel panel_57 = new JPanel();
		panel_57.setBackground(new Color(250, 235, 215));
		
		JPanel panel_58 = new JPanel();
		panel_58.setBackground(new Color(245, 245, 220));
		
		JPanel panel_59 = new JPanel();
		
		JPanel panel_60 = new JPanel();
		panel_60.setBackground(new Color(255, 255, 224));
		
		JPanel panel_61 = new JPanel();
		panel_61.setBackground(new Color(250, 250, 210));
		GroupLayout gl_panel_4 = new GroupLayout(panel_4);
		gl_panel_4.setHorizontalGroup(
			gl_panel_4.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_4.createSequentialGroup()
					.addComponent(panel_17, GroupLayout.PREFERRED_SIZE, 129, GroupLayout.PREFERRED_SIZE)
					.addGap(37)
					.addGroup(gl_panel_4.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_panel_4.createSequentialGroup()
							.addComponent(panel_52, GroupLayout.PREFERRED_SIZE, 217, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.UNRELATED)
							.addComponent(panel_53, GroupLayout.PREFERRED_SIZE, 217, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_panel_4.createSequentialGroup()
							.addComponent(panel_54, GroupLayout.PREFERRED_SIZE, 217, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.UNRELATED)
							.addComponent(panel_55, GroupLayout.PREFERRED_SIZE, 217, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_panel_4.createSequentialGroup()
							.addComponent(panel_56, GroupLayout.PREFERRED_SIZE, 217, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.UNRELATED)
							.addComponent(panel_57, GroupLayout.PREFERRED_SIZE, 217, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_panel_4.createSequentialGroup()
							.addComponent(panel_58, GroupLayout.PREFERRED_SIZE, 217, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.UNRELATED)
							.addComponent(panel_59, GroupLayout.PREFERRED_SIZE, 217, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_panel_4.createSequentialGroup()
							.addComponent(panel_60, GroupLayout.PREFERRED_SIZE, 217, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.UNRELATED)
							.addComponent(panel_61, GroupLayout.PREFERRED_SIZE, 217, GroupLayout.PREFERRED_SIZE)))
					.addContainerGap(38, Short.MAX_VALUE))
		);
		gl_panel_4.setVerticalGroup(
			gl_panel_4.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_4.createSequentialGroup()
					.addGroup(gl_panel_4.createParallelGroup(Alignment.LEADING)
						.addComponent(panel_17, GroupLayout.DEFAULT_SIZE, 268, Short.MAX_VALUE)
						.addGroup(gl_panel_4.createSequentialGroup()
							.addGap(33)
							.addGroup(gl_panel_4.createParallelGroup(Alignment.LEADING)
								.addComponent(panel_53, GroupLayout.PREFERRED_SIZE, 37, GroupLayout.PREFERRED_SIZE)
								.addComponent(panel_52, GroupLayout.PREFERRED_SIZE, 37, GroupLayout.PREFERRED_SIZE))
							.addPreferredGap(ComponentPlacement.RELATED)
							.addGroup(gl_panel_4.createParallelGroup(Alignment.LEADING)
								.addComponent(panel_55, GroupLayout.PREFERRED_SIZE, 37, GroupLayout.PREFERRED_SIZE)
								.addComponent(panel_54, GroupLayout.PREFERRED_SIZE, 37, GroupLayout.PREFERRED_SIZE))
							.addPreferredGap(ComponentPlacement.RELATED)
							.addGroup(gl_panel_4.createParallelGroup(Alignment.LEADING)
								.addComponent(panel_57, GroupLayout.PREFERRED_SIZE, 37, GroupLayout.PREFERRED_SIZE)
								.addComponent(panel_56, GroupLayout.PREFERRED_SIZE, 37, GroupLayout.PREFERRED_SIZE))
							.addPreferredGap(ComponentPlacement.RELATED)
							.addGroup(gl_panel_4.createParallelGroup(Alignment.LEADING)
								.addComponent(panel_59, GroupLayout.PREFERRED_SIZE, 37, GroupLayout.PREFERRED_SIZE)
								.addComponent(panel_58, GroupLayout.PREFERRED_SIZE, 37, GroupLayout.PREFERRED_SIZE))
							.addPreferredGap(ComponentPlacement.RELATED)
							.addGroup(gl_panel_4.createParallelGroup(Alignment.LEADING)
								.addComponent(panel_61, GroupLayout.PREFERRED_SIZE, 37, GroupLayout.PREFERRED_SIZE)
								.addComponent(panel_60, GroupLayout.PREFERRED_SIZE, 37, GroupLayout.PREFERRED_SIZE))))
					.addGap(0))
		);
		
		JPanel panel_7 = new JPanel();
		panel_7.setBackground(new Color(128, 128, 128));
		
		JLabel label = new JLabel("");
		Image imgmainsm11 = new ImageIcon(this.getClass().getResource("/tip.png")).getImage();
		label.setIcon(new ImageIcon(imgmainsm11));
		
		JLabel label_12 = new JLabel("");
		Image imgmagrt = new ImageIcon(this.getClass().getResource("/icon2.png")).getImage();
		label_12.setIcon(new ImageIcon(imgmagrt));
		GroupLayout gl_panel_17 = new GroupLayout(panel_17);
		gl_panel_17.setHorizontalGroup(
			gl_panel_17.createParallelGroup(Alignment.TRAILING)
				.addGroup(gl_panel_17.createSequentialGroup()
					.addContainerGap()
					.addComponent(label, GroupLayout.PREFERRED_SIZE, 16, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
					.addGroup(gl_panel_17.createParallelGroup(Alignment.LEADING)
						.addComponent(label_12, GroupLayout.PREFERRED_SIZE, 49, GroupLayout.PREFERRED_SIZE)
						.addComponent(panel_7, GroupLayout.PREFERRED_SIZE, 98, GroupLayout.PREFERRED_SIZE))
					.addContainerGap())
		);
		gl_panel_17.setVerticalGroup(
			gl_panel_17.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_17.createSequentialGroup()
					.addContainerGap()
					.addComponent(label_12, GroupLayout.PREFERRED_SIZE, 42, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(gl_panel_17.createParallelGroup(Alignment.LEADING)
						.addComponent(label, GroupLayout.PREFERRED_SIZE, 27, GroupLayout.PREFERRED_SIZE)
						.addComponent(panel_7, GroupLayout.PREFERRED_SIZE, 101, GroupLayout.PREFERRED_SIZE))
					.addContainerGap(113, Short.MAX_VALUE))
		);
		
		JLabel lblNewLabel_5 = new JLabel("<html>Click on the button leading to the document you want to edit to edit the corresponding file.</html>");
		lblNewLabel_5.setForeground(new Color(255, 255, 255));
		lblNewLabel_5.setFont(new Font("SansSerif", Font.PLAIN, 11));
		GroupLayout gl_panel_7 = new GroupLayout(panel_7);
		gl_panel_7.setHorizontalGroup(
			gl_panel_7.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel_5, Alignment.TRAILING, GroupLayout.DEFAULT_SIZE, 98, Short.MAX_VALUE)
		);
		gl_panel_7.setVerticalGroup(
			gl_panel_7.createParallelGroup(Alignment.LEADING)
				.addGroup(Alignment.TRAILING, gl_panel_7.createSequentialGroup()
					.addComponent(lblNewLabel_5, GroupLayout.DEFAULT_SIZE, 96, Short.MAX_VALUE)
					.addContainerGap())
		);
		panel_7.setLayout(gl_panel_7);
		panel_17.setLayout(gl_panel_17);
		panel_61.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_47 = new JButton("New button");
		Image imgsm9 = new ImageIcon(this.getClass().getResource("/Excel-icon.png")).getImage();
		btnNewButton_47.setIcon(new ImageIcon(imgsm9));
		btnNewButton_47.setOpaque(false);
		btnNewButton_47.setBorderPainted(false);
		btnNewButton_47.setContentAreaFilled(false);
		panel_61.add(btnNewButton_47, BorderLayout.CENTER);
		panel_60.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_46 = new JButton("New button");
		Image imgsm8 = new ImageIcon(this.getClass().getResource("/Excel-icon.png")).getImage();
		btnNewButton_46.setIcon(new ImageIcon(imgsm8));
		btnNewButton_46.setOpaque(false);
		btnNewButton_46.setBorderPainted(false);
		btnNewButton_46.setContentAreaFilled(false);
		panel_60.add(btnNewButton_46, BorderLayout.CENTER);
		panel_59.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_37 = new JButton("New button");
		Image imgsm7 = new ImageIcon(this.getClass().getResource("/Excel-icon.png")).getImage();
		btnNewButton_37.setIcon(new ImageIcon(imgsm7));
		btnNewButton_37.setOpaque(false);
		btnNewButton_37.setBorderPainted(false);
		btnNewButton_37.setContentAreaFilled(false);
		panel_59.add(btnNewButton_37, BorderLayout.CENTER);
		panel_58.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_36 = new JButton("New button");
		Image imgsm6 = new ImageIcon(this.getClass().getResource("/Excel-icon.png")).getImage();
		btnNewButton_36.setIcon(new ImageIcon(imgsm6));
		btnNewButton_36.setOpaque(false);
		btnNewButton_36.setBorderPainted(false);
		btnNewButton_36.setContentAreaFilled(false);
		panel_58.add(btnNewButton_36, BorderLayout.CENTER);
		panel_57.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_35 = new JButton("New button");
		Image imgsm5 = new ImageIcon(this.getClass().getResource("/Excel-icon.png")).getImage();
		btnNewButton_35.setIcon(new ImageIcon(imgsm5));
		btnNewButton_35.setOpaque(false);
		btnNewButton_35.setBorderPainted(false);
		btnNewButton_35.setContentAreaFilled(false);
		panel_57.add(btnNewButton_35, BorderLayout.CENTER);
		panel_56.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_34 = new JButton("New button");
		Image imgsm4 = new ImageIcon(this.getClass().getResource("/Excel-icon.png")).getImage();
		btnNewButton_34.setIcon(new ImageIcon(imgsm4));
		btnNewButton_34.setOpaque(false);
		btnNewButton_34.setBorderPainted(false);
		btnNewButton_34.setContentAreaFilled(false);
		panel_56.add(btnNewButton_34, BorderLayout.CENTER);
		panel_55.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_33 = new JButton("New button");
		Image imgsm3 = new ImageIcon(this.getClass().getResource("/Excel-icon.png")).getImage();
		btnNewButton_33.setIcon(new ImageIcon(imgsm3));
		btnNewButton_33.setOpaque(false);
		btnNewButton_33.setBorderPainted(false);
		btnNewButton_33.setContentAreaFilled(false);
		panel_55.add(btnNewButton_33, BorderLayout.CENTER);
		panel_54.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_32 = new JButton("New button");
		Image imgsm2 = new ImageIcon(this.getClass().getResource("/Excel-icon.png")).getImage();
		btnNewButton_32.setIcon(new ImageIcon(imgsm2));
		btnNewButton_32.setOpaque(false);
		btnNewButton_32.setBorderPainted(false);
		btnNewButton_32.setContentAreaFilled(false);
		panel_54.add(btnNewButton_32, BorderLayout.CENTER);
		panel_53.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_31 = new JButton("New button");
		Image imgsm1 = new ImageIcon(this.getClass().getResource("/Excel-icon.png")).getImage();
		btnNewButton_31.setIcon(new ImageIcon(imgsm1));
		btnNewButton_31.setOpaque(false);
		btnNewButton_31.setBorderPainted(false);
		btnNewButton_31.setContentAreaFilled(false);
		panel_53.add(btnNewButton_31, BorderLayout.CENTER);
		panel_52.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_30 = new JButton("New button");
		Image imgsm = new ImageIcon(this.getClass().getResource("/Excel-icon.png")).getImage();
		btnNewButton_30.setIcon(new ImageIcon(imgsm));
		btnNewButton_30.setOpaque(false);
		btnNewButton_30.setBorderPainted(false);
		btnNewButton_30.setContentAreaFilled(false);
		panel_52.add(btnNewButton_30, BorderLayout.CENTER);
		panel_4.setLayout(gl_panel_4);
	}
}
