package edibul;

import java.awt.EventQueue;
import java.awt.FlowLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import javax.swing.JToolBar;
import java.awt.SystemColor;
import java.awt.Toolkit;

import javax.swing.JButton;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.Box;
import javax.swing.JLayeredPane;
import javax.swing.UIManager;
import javax.swing.ImageIcon;
import java.awt.Component;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.JList;
import javax.swing.border.BevelBorder;
import javax.swing.AbstractListModel;
import javax.swing.JScrollBar;
import javax.swing.JTextField;
import javax.swing.JDialog;
import javax.swing.BoxLayout;
import javax.swing.JRadioButton;
import javax.swing.SpringLayout;
import net.miginfocom.swing.MigLayout;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.GridBagConstraints;
import javax.swing.JTextArea;
import javax.swing.JEditorPane;
import javax.swing.JFormattedTextField;
import javax.swing.JTextPane;

public class Edibul {

	private JFrame frmEdibul;
	private JPanel cards;
	private JPanel card1;
	private JPanel card2;
	private JPanel card3;
	private JPanel card4;
	private JPanel card5;
	private JPanel LowCards;
	private JPanel Lcard1;
	private JPanel Lcard2;
	private JPanel Lcard3;
	private JPanel Lcard4;
	private JPanel Lcard5;
	private JScrollBar scrollBar;
	private JDialog NewClass;
	
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Edibul window = new Edibul();
					window.frmEdibul.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Edibul() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmEdibul = new JFrame();
		frmEdibul.setTitle("Edibul");
		frmEdibul.setBounds(100, 100, 717, 376);
		frmEdibul.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		
		JPanel panel = new JPanel();
		panel.setBorder(new EmptyBorder(0, 0, 0, 0));
		panel.setBackground(new Color(128, 128, 128));
		panel.setLayout(null);
		
		/**...........................................................Main Buttons.....................................................................**/
		
		JButton btnNewButton_1 = new JButton(" User Profile");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				
				    cards.removeAll();
				    cards.add(card3);
				    cards.repaint();
				    cards.revalidate();
				    
				    LowCards.removeAll();
				    LowCards.add(Lcard3);
				    LowCards.repaint();
				    LowCards.revalidate();
			}
		});
		btnNewButton_1.setHorizontalAlignment(SwingConstants.LEADING);
		btnNewButton_1.setFont(new Font("Tahoma", Font.PLAIN, 13));
		Image imgmain = new ImageIcon(this.getClass().getResource("/user1.png")).getImage();
		btnNewButton_1.setIcon(new ImageIcon(imgmain));
		btnNewButton_1.setForeground(new Color(255, 255, 255));
		btnNewButton_1.setBounds(10, 75, 104, 23);
		btnNewButton_1.setContentAreaFilled(false);
		btnNewButton_1.setBorderPainted(false);
		btnNewButton_1.setOpaque(false);
		panel.add(btnNewButton_1);
		
		JLabel lblWelcomeToEdibul = new JLabel("Welcome to EdiBul");
		lblWelcomeToEdibul.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblWelcomeToEdibul.setForeground(new Color(255, 255, 255));
		lblWelcomeToEdibul.setHorizontalAlignment(SwingConstants.CENTER);
		lblWelcomeToEdibul.setBounds(10, 14, 119, 14);
		panel.add(lblWelcomeToEdibul);
		
		JButton btnClasses = new JButton(" Classes");
		btnClasses.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				
					cards.removeAll();
					cards.add(card2);
					cards.repaint();
					cards.revalidate();
					
					LowCards.removeAll();
					LowCards.add(Lcard2);
					LowCards.repaint();
					LowCards.revalidate();
				
			}
		});
		btnClasses.setHorizontalAlignment(SwingConstants.LEADING);
		btnClasses.setFont(new Font("Tahoma", Font.PLAIN, 13));
		Image imgmain1 = new ImageIcon(this.getClass().getResource("/black.png")).getImage();
		btnClasses.setIcon(new ImageIcon(imgmain1));		
		btnClasses.setForeground(new Color(255, 255, 255));
		btnClasses.setBounds(10, 100, 104, 25);	
		btnClasses.setContentAreaFilled(false);
		btnClasses.setBorderPainted(false);
		btnClasses.setOpaque(false);
		panel.add(btnClasses);
		
		JButton btnGuide = new JButton(" Guide");
		btnGuide.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				
				cards.removeAll();
			    cards.add(card4);
			    cards.repaint();
			    cards.revalidate();
			    
			    LowCards.removeAll();
			    LowCards.add(Lcard4);
			    LowCards.repaint();
			    LowCards.revalidate();
			}
		});
		btnGuide.setFont(new Font("Tahoma", Font.PLAIN, 13));
		Image imgmain2 = new ImageIcon(this.getClass().getResource("/book-guide-icon.png")).getImage();
		btnGuide.setIcon(new ImageIcon(imgmain2));		
		btnGuide.setHorizontalAlignment(SwingConstants.LEADING);
		btnGuide.setForeground(new Color(255, 255, 255));
		btnGuide.setBounds(10, 125, 104, 23);
		btnGuide.setContentAreaFilled(false);
		btnGuide.setBorderPainted(false);
		btnGuide.setOpaque(false);
		panel.add(btnGuide);
		
		JButton btnAide = new JButton(" About");
		btnAide.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				
				cards.removeAll();
			    cards.add(card5);
			    cards.repaint();
			    cards.revalidate();
			    
			    LowCards.removeAll();
			    LowCards.add(Lcard5);
			    LowCards.repaint();
			    LowCards.revalidate();
			}
		});
		Image imgmain3 = new ImageIcon(this.getClass().getResource("/about.png")).getImage();
		btnAide.setIcon(new ImageIcon(imgmain3));
		btnAide.setHorizontalAlignment(SwingConstants.LEADING);
		btnAide.setForeground(new Color(255, 255, 255));
		btnAide.setFont(new Font("Tahoma", Font.PLAIN, 13));
		btnAide.setBounds(10, 150, 104, 23);
		btnAide.setContentAreaFilled(false);
		btnAide.setBorderPainted(false);
		btnAide.setOpaque(false);
		panel.add(btnAide);
		
		JButton btnBack = new JButton(" Menu Principal");
		btnBack.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
					cards.removeAll();
					cards.add(card1);
					cards.repaint();
					cards.revalidate();
					
					LowCards.removeAll();
					LowCards.add(Lcard1);
					LowCards.repaint();
					LowCards.revalidate();
				
			}
		});
		Image imgmain4 = new ImageIcon(this.getClass().getResource("/home-icon.png")).getImage();
		btnBack.setIcon(new ImageIcon(imgmain4));
        btnBack.setHorizontalAlignment(SwingConstants.LEADING);
		btnBack.setForeground(new Color(255, 255, 255));
		btnBack.setFont(new Font("Tahoma", Font.PLAIN, 13));
		btnBack.setBounds(10, 50, 104, 23);
		btnBack.setContentAreaFilled(false);
		btnBack.setBorderPainted(false);
		btnBack.setOpaque(false);
		panel.add(btnBack);
		
		/**...........................................................Main Buttons.....................................................................**/
		
		/**.......................................................Upper carts for Main Buttons.........................................................**/
		cards = new JPanel();
		cards.setLayout(new CardLayout(0, 0));
		
		card1 = new JPanel();
		card1.setBorder(new EmptyBorder(0, 0, 0, 0));
		card1.setBackground(SystemColor.text);
		cards.add(card1, "name_35972374379492");
		card1.setLayout(null);
		
		JPanel PanMain1 = new JPanel();
		PanMain1.setBackground(new Color(222, 184, 135));
		PanMain1.setBounds(71, 34, 203, 48);
		card1.add(PanMain1);
		PanMain1.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_8 = new JButton("<html><b>Quick tour</b><br>Have a quick tour to explore the possibilities you have with Edibul</br></html>");
		btnNewButton_8.setContentAreaFilled(false);
		btnNewButton_8.setBorderPainted(false);
		btnNewButton_8.setOpaque(false);
		btnNewButton_8.setVerticalAlignment(SwingConstants.TOP);
		btnNewButton_8.setFont(new Font("SansSerif", Font.PLAIN, 11));
		PanMain1.add(btnNewButton_8, BorderLayout.CENTER);
		
		JPanel PanMain2 = new JPanel();
		PanMain2.setBackground(new Color(255, 228, 181));
		PanMain2.setBounds(284, 34, 203, 48);
		card1.add(PanMain2);
		PanMain2.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_10 = new JButton("<html><b>Whats New?</b><br>Discover the new products from Edibul</br></html>");
		btnNewButton_10.setBorderPainted(false);
		btnNewButton_10.setContentAreaFilled(false);
		btnNewButton_10.setOpaque(false);
		btnNewButton_10.setVerticalAlignment(SwingConstants.TOP);
		btnNewButton_10.setFont(new Font("SansSerif", Font.PLAIN, 11));
		PanMain2.add(btnNewButton_10, BorderLayout.CENTER);
		
		JPanel PanMain3 = new JPanel();
		PanMain3.setBackground(new Color(102, 205, 170));
		PanMain3.setBounds(71, 93, 203, 48);
		card1.add(PanMain3);
		PanMain3.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_9 = new JButton("<html><b>Create an Edibul account</b><br>Create an edibul account and enjoy the added avdantages </br></html>");
		btnNewButton_9.setOpaque(false);
		btnNewButton_9.setBorderPainted(false);
		btnNewButton_9.setContentAreaFilled(false);
		btnNewButton_9.setVerticalAlignment(SwingConstants.TOP);
		btnNewButton_9.setFont(new Font("SansSerif", Font.PLAIN, 11));
		PanMain3.add(btnNewButton_9, BorderLayout.CENTER);
		
		JPanel PanMain4 = new JPanel();
		PanMain4.setBackground(new Color(255, 250, 205));
		PanMain4.setBounds(284, 93, 203, 48);
		card1.add(PanMain4);
		PanMain4.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_11 = new JButton("<html><b>Edibul Community</b><br>Join the edibul users community!</br></html>");
		btnNewButton_11.setContentAreaFilled(false);
		btnNewButton_11.setOpaque(false);
		btnNewButton_11.setBorderPainted(false);
		btnNewButton_11.setHorizontalAlignment(SwingConstants.LEADING);
		btnNewButton_11.setFont(new Font("SansSerif", Font.PLAIN, 11));
		btnNewButton_11.setVerticalAlignment(SwingConstants.TOP);
		PanMain4.add(btnNewButton_11, BorderLayout.CENTER);
		
		JPanel panel_5 = new JPanel();
		panel_5.setBackground(new Color(255, 255, 255));
		panel_5.setBounds(10, 34, 51, 48);
		card1.add(panel_5);
		panel_5.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton = new JButton("");
		Image imgmains2 = new ImageIcon(this.getClass().getResource("/facebook2.png")).getImage();
		btnNewButton.setIcon(new ImageIcon(imgmains2));
		btnNewButton.setOpaque(false);
		btnNewButton.setBorderPainted(false);
		btnNewButton.setContentAreaFilled(false);
		panel_5.add(btnNewButton, BorderLayout.CENTER);
		
		JPanel panel_6 = new JPanel();
		panel_6.setBackground(new Color(255, 255, 255));
		panel_6.setBounds(497, 34, 51, 48);
		card1.add(panel_6);
		panel_6.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_2 = new JButton("");
		Image imgmains1 = new ImageIcon(this.getClass().getResource("/youtube1.png")).getImage();
		btnNewButton_2.setIcon(new ImageIcon(imgmains1));
		btnNewButton_2.setOpaque(false);
		btnNewButton_2.setBorderPainted(false);
		btnNewButton_2.setContentAreaFilled(false);
		panel_6.add(btnNewButton_2, BorderLayout.CENTER);
		
		JPanel panel_7 = new JPanel();
		panel_7.setBackground(new Color(255, 255, 255));
		panel_7.setBounds(10, 93, 51, 48);
		card1.add(panel_7);
		panel_7.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_3 = new JButton("");
		Image imgmains3 = new ImageIcon(this.getClass().getResource("/whatsapp.png")).getImage();
		btnNewButton_3.setIcon(new ImageIcon(imgmains3));
		btnNewButton_3.setOpaque(false);
		btnNewButton_3.setBorderPainted(false);
		btnNewButton_3.setContentAreaFilled(false);
		panel_7.add(btnNewButton_3, BorderLayout.CENTER);
		
		JPanel panel_8 = new JPanel();
		panel_8.setBackground(new Color(255, 255, 255));
		panel_8.setBounds(497, 93, 51, 48);
		card1.add(panel_8);
		panel_8.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_4 = new JButton("");
		Image imgmains4 = new ImageIcon(this.getClass().getResource("/yahoo1.png")).getImage();
		btnNewButton_4.setIcon(new ImageIcon(imgmains4));
		btnNewButton_4.setOpaque(false);
		btnNewButton_4.setBorderPainted(false);
		btnNewButton_4.setContentAreaFilled(false);
		panel_8.add(btnNewButton_4, BorderLayout.CENTER);
		
		card2 = new JPanel();
		card2.setBorder(new EmptyBorder(0, 0, 0, 0));
		card2.setBackground(SystemColor.inactiveCaptionBorder);
		cards.add(card2, "name_35972403530839");
		
		JList list = new JList();
		list.setFont(new Font("SansSerif", Font.PLAIN, 11));
		list.setBackground(SystemColor.text);
		list.setModel(new AbstractListModel() {
			String[] values = new String[] {"children ", "crush ", "Family", "poeple", "mind ", ""};
			public int getSize() {
				return values.length;
			}
			public Object getElementAt(int index) {
				return values[index];
			}
		});
		list.setBorder(new BevelBorder(BevelBorder.LOWERED, null, null, null, null));
		
		scrollBar = new JScrollBar();
		
		JPanel panel_4 = new JPanel();
		panel_4.setBorder(new EmptyBorder(0, 0, 0, 0));
		panel_4.setBackground(SystemColor.textInactiveText);
		
		JLabel lblClasses = new JLabel("Classes");
		lblClasses.setForeground(Color.WHITE);
		lblClasses.setFont(new Font("Tahoma", Font.PLAIN, 13));
		GroupLayout gl_panel_4 = new GroupLayout(panel_4);
		gl_panel_4.setHorizontalGroup(
			gl_panel_4.createParallelGroup(Alignment.LEADING)
				.addGap(0, 561, Short.MAX_VALUE)
				.addGroup(gl_panel_4.createSequentialGroup()
					.addContainerGap()
					
					.addComponent(lblClasses, GroupLayout.PREFERRED_SIZE, 143, GroupLayout.PREFERRED_SIZE)
					.addGap(0)
					.addContainerGap(408, Short.MAX_VALUE))
		);
		gl_panel_4.setVerticalGroup(
			gl_panel_4.createParallelGroup(Alignment.LEADING)
				.addGap(0, 34, Short.MAX_VALUE)
				.addGroup(gl_panel_4.createSequentialGroup()
					.addContainerGap()
					.addComponent(lblClasses, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
					.addContainerGap())
		);
		panel_4.setLayout(gl_panel_4);
		
		JPanel PanBtnAddClass = new JPanel();
		PanBtnAddClass.setBackground(new Color(46, 139, 87));
		
		JPanel PanClassNum = new JPanel();
		PanClassNum.setBackground(new Color(139, 69, 19));
		GroupLayout gl_card2 = new GroupLayout(card2);
		gl_card2.setHorizontalGroup(
			gl_card2.createParallelGroup(Alignment.TRAILING)
				.addComponent(panel_4, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
				.addGroup(gl_card2.createSequentialGroup()
					.addGroup(gl_card2.createParallelGroup(Alignment.LEADING)
						.addGroup(Alignment.TRAILING, gl_card2.createSequentialGroup()
							.addGap(134)
							.addComponent(PanClassNum, GroupLayout.PREFERRED_SIZE, 122, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.RELATED, 33, Short.MAX_VALUE)
							.addComponent(PanBtnAddClass, GroupLayout.PREFERRED_SIZE, 124, GroupLayout.PREFERRED_SIZE)
							.addGap(132))
						.addGroup(gl_card2.createSequentialGroup()
							.addGap(34)
							.addComponent(list, GroupLayout.DEFAULT_SIZE, 488, Short.MAX_VALUE)
							.addGap(6)
							.addComponent(scrollBar, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)))
					.addGap(16))
		);
		gl_card2.setVerticalGroup(
			gl_card2.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_card2.createSequentialGroup()
					.addComponent(panel_4, GroupLayout.PREFERRED_SIZE, 34, GroupLayout.PREFERRED_SIZE)
					.addGap(13)
					.addGroup(gl_card2.createParallelGroup(Alignment.LEADING)
						.addComponent(list, GroupLayout.PREFERRED_SIZE, 83, Short.MAX_VALUE)
						.addComponent(scrollBar, GroupLayout.PREFERRED_SIZE, 83, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(gl_card2.createParallelGroup(Alignment.TRAILING)
						.addComponent(PanClassNum, GroupLayout.DEFAULT_SIZE, 23, Short.MAX_VALUE)
						.addComponent(PanBtnAddClass, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
					.addGap(20))
		);
		PanClassNum.setLayout(new BorderLayout(0, 0));
		PanClassNum.setBounds(300, 250, 50, 20);
		
		JButton btnClassNumber = new JButton("  Class Number");
		btnClassNumber.setFont(new Font("SansSerif", Font.PLAIN, 12));
		Image imgmains6 = new ImageIcon(this.getClass().getResource("/letterN.png")).getImage();
		btnClassNumber.setIcon(new ImageIcon(imgmains6));
		btnClassNumber.setBorderPainted(false);
		btnClassNumber.setOpaque(false);
		btnClassNumber.setContentAreaFilled(false);
		btnClassNumber.setForeground(new Color(255, 255, 255));
		PanClassNum.add(btnClassNumber, BorderLayout.CENTER);
		PanBtnAddClass.setLayout(new BorderLayout(0, 0));
		
		JButton btnAddAClass = new JButton("  Add a class");
		btnAddAClass.setFont(new Font("SansSerif", Font.PLAIN, 12));
		btnAddAClass.setForeground(new Color(255, 255, 255));
		Image imgmains5 = new ImageIcon(this.getClass().getResource("/classadd.png")).getImage();
		btnAddAClass.setIcon(new ImageIcon(imgmains5));
		btnAddAClass.setContentAreaFilled(false);
		btnAddAClass.setBorderPainted(false);
		btnAddAClass.setOpaque(false);
		PanBtnAddClass.add(btnAddAClass);
		btnAddAClass.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				
				NewClass.setVisible(true);
			}
		});
		card2.setLayout(gl_card2);
		
		/**..........................card 3...................................**/
		card3 = new JPanel();
		card3.setBorder(new EmptyBorder(0, 0, 0, 0));
		card3.setBackground(SystemColor.text);
		cards.add(card3, "cart_3");
		
		JPanel PanUProfHead = new JPanel();
		PanUProfHead.setBorder(new EmptyBorder(0, 0, 0, 0));
		PanUProfHead.setBackground(SystemColor.textInactiveText);
		
		JPanel PanUserProf = new JPanel();
		PanUserProf.setBackground(new Color(250, 235, 215));
		
		JPanel PanSchProf = new JPanel();
		PanSchProf.setBackground(new Color(127, 255, 212));
		PanSchProf.setLayout(new BorderLayout(0, 0));
		
		JButton btnSclProf = new JButton("  School Profile");
		btnSclProf.setFont(new Font("SansSerif", Font.PLAIN, 12));
		Image imgmainsr = new ImageIcon(this.getClass().getResource("/school.png")).getImage();
		btnSclProf.setIcon(new ImageIcon(imgmainsr));
		btnSclProf.setBorderPainted(false);
		btnSclProf.setOpaque(false);
		btnSclProf.setContentAreaFilled(false);
		PanSchProf.add(btnSclProf, BorderLayout.CENTER);
		
		
		PanUserProf.setLayout(new BorderLayout(0, 0));
		
		JButton UserProf = new JButton("  User Profile");
		UserProf.setFont(new Font("SansSerif", Font.PLAIN, 12));
		Image imgmainst = new ImageIcon(this.getClass().getResource("/user-suit-icon.png")).getImage();
		UserProf.setIcon(new ImageIcon(imgmainst));
		UserProf.setBorderPainted(false);
		UserProf.setOpaque(false);
		UserProf.setContentAreaFilled(false);
		PanUserProf.add(UserProf, BorderLayout.CENTER);
		
		JLabel lblUsersAnSchool = new JLabel("Users an School profile");
		lblUsersAnSchool.setForeground(new Color(255, 255, 255));
		lblUsersAnSchool.setFont(new Font("Tahoma", Font.PLAIN, 13));
		GroupLayout gl_PanUProfHead = new GroupLayout(PanUProfHead);
		gl_PanUProfHead.setHorizontalGroup(
			gl_PanUProfHead.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_PanUProfHead.createSequentialGroup()
					.addContainerGap()
					.addComponent(lblUsersAnSchool, GroupLayout.PREFERRED_SIZE, 143, GroupLayout.PREFERRED_SIZE)
					.addContainerGap(408, Short.MAX_VALUE))
		);
		gl_PanUProfHead.setVerticalGroup(
			gl_PanUProfHead.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_PanUProfHead.createSequentialGroup()
					.addContainerGap()
					.addComponent(lblUsersAnSchool, GroupLayout.DEFAULT_SIZE, 14, Short.MAX_VALUE)
					.addContainerGap())
		);
		PanUProfHead.setLayout(gl_PanUProfHead);
		GroupLayout gl_card3 = new GroupLayout(card3);
		gl_card3.setHorizontalGroup(
			gl_card3.createParallelGroup(Alignment.LEADING)
				.addComponent(PanUProfHead, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
				.addGroup(gl_card3.createSequentialGroup()
					.addGap(30)
					.addComponent(PanUserProf, GroupLayout.PREFERRED_SIZE, 210, GroupLayout.PREFERRED_SIZE)
					.addGap(18)
					.addComponent(PanSchProf, GroupLayout.PREFERRED_SIZE, 199, GroupLayout.PREFERRED_SIZE))
		);
		gl_card3.setVerticalGroup(
			gl_card3.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_card3.createSequentialGroup()
					.addComponent(PanUProfHead, GroupLayout.PREFERRED_SIZE, 34, GroupLayout.PREFERRED_SIZE)
					.addGap(18)
					.addGroup(gl_card3.createParallelGroup(Alignment.LEADING)
						.addComponent(PanUserProf, GroupLayout.PREFERRED_SIZE, 67, GroupLayout.PREFERRED_SIZE)
						.addComponent(PanSchProf, GroupLayout.PREFERRED_SIZE, 67, GroupLayout.PREFERRED_SIZE)))
		);
		card3.setLayout(gl_card3);
		/**..........................card 3...................................**/
		
		
		card4 = new JPanel();
		card4.setBorder(new EmptyBorder(0, 0, 0, 0));
		card4.setBackground(SystemColor.text);
		cards.add(card4, "cart_4");
		
		JPanel panel_2 = new JPanel();
		panel_2.setBorder(new EmptyBorder(0, 0, 0, 0));
		panel_2.setBackground(SystemColor.textInactiveText);
		
		JLabel lblUserGuides = new JLabel("User Guides");
		lblUserGuides.setForeground(Color.WHITE);
		lblUserGuides.setFont(new Font("Tahoma", Font.PLAIN, 13));
		GroupLayout gl_panel_2 = new GroupLayout(panel_2);
		gl_panel_2.setHorizontalGroup(
			gl_panel_2.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_2.createSequentialGroup()
					.addContainerGap()
					.addComponent(lblUserGuides, GroupLayout.PREFERRED_SIZE, 143, GroupLayout.PREFERRED_SIZE)
					.addContainerGap(408, Short.MAX_VALUE))
		);
		gl_panel_2.setVerticalGroup(
			gl_panel_2.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_2.createSequentialGroup()
					.addContainerGap()
					.addComponent(lblUserGuides, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
					.addContainerGap())
		);
		panel_2.setLayout(gl_panel_2);
		
		JPanel PanUserGuide1 = new JPanel();
		PanUserGuide1.setBackground(new Color(255, 228, 181));
		
		JPanel PanUserGuide2 = new JPanel();
		PanUserGuide2.setBackground(new Color(255, 228, 225));
		
		JPanel PanUserGuide3 = new JPanel();
		PanUserGuide3.setBackground(new Color(255, 239, 213));
		PanUserGuide3.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_7 = new JButton("Call Your Supplier");
		btnNewButton_7.setFont(new Font("SansSerif", Font.PLAIN, 12));
		Image imgmainsm2 = new ImageIcon(this.getClass().getResource("/call.png")).getImage();
		btnNewButton_7.setIcon(new ImageIcon(imgmainsm2));
		btnNewButton_7.setOpaque(false);
		btnNewButton_7.setBorderPainted(false);
		btnNewButton_7.setContentAreaFilled(false);
		PanUserGuide3.add(btnNewButton_7, BorderLayout.CENTER);
		PanUserGuide2.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_6 = new JButton("Mono User Guide\r\n");
		btnNewButton_6.setFont(new Font("SansSerif", Font.PLAIN, 12));
		Image imgmainsm1 = new ImageIcon(this.getClass().getResource("/users2.png")).getImage();
		btnNewButton_6.setIcon(new ImageIcon(imgmainsm1));
		btnNewButton_6.setOpaque(false);
		btnNewButton_6.setBorderPainted(false);
		btnNewButton_6.setContentAreaFilled(false);
		PanUserGuide2.add(btnNewButton_6, BorderLayout.CENTER);
		PanUserGuide1.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton_5 = new JButton("MultiUser Guide   ");
		btnNewButton_5.setFont(new Font("SansSerif", Font.PLAIN, 12));
		PanUserGuide1.add(btnNewButton_5, BorderLayout.CENTER);
		Image imgmainsm = new ImageIcon(this.getClass().getResource("/users1.png")).getImage();
		btnNewButton_5.setIcon(new ImageIcon(imgmainsm));
		btnNewButton_5.setOpaque(false);
		btnNewButton_5.setBorderPainted(false);
		btnNewButton_5.setContentAreaFilled(false);
		btnNewButton_5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
			}
		});
		GroupLayout gl_card4 = new GroupLayout(card4);
		gl_card4.setHorizontalGroup(
			gl_card4.createParallelGroup(Alignment.LEADING)
				.addComponent(panel_2, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
				.addGroup(gl_card4.createSequentialGroup()
					.addGap(46)
					.addComponent(PanUserGuide1, GroupLayout.PREFERRED_SIZE, 225, GroupLayout.PREFERRED_SIZE)
					.addGap(18)
					.addComponent(PanUserGuide2, GroupLayout.PREFERRED_SIZE, 225, GroupLayout.PREFERRED_SIZE))
				.addGroup(gl_card4.createSequentialGroup()
					.addGap(46)
					.addComponent(PanUserGuide3, GroupLayout.PREFERRED_SIZE, 225, GroupLayout.PREFERRED_SIZE))
		);
		gl_card4.setVerticalGroup(
			gl_card4.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_card4.createSequentialGroup()
					.addComponent(panel_2, GroupLayout.PREFERRED_SIZE, 34, GroupLayout.PREFERRED_SIZE)
					.addGap(11)
					.addGroup(gl_card4.createParallelGroup(Alignment.LEADING)
						.addComponent(PanUserGuide1, GroupLayout.PREFERRED_SIZE, 55, GroupLayout.PREFERRED_SIZE)
						.addComponent(PanUserGuide2, GroupLayout.PREFERRED_SIZE, 55, GroupLayout.PREFERRED_SIZE))
					.addGap(6)
					.addComponent(PanUserGuide3, GroupLayout.PREFERRED_SIZE, 55, GroupLayout.PREFERRED_SIZE))
		);
		card4.setLayout(gl_card4);
		
		card5 = new JPanel();
		card5.setBorder(new EmptyBorder(0, 0, 0, 0));
		card5.setBackground(SystemColor.text);
		cards.add(card5, "cart_5");
		
		JPanel panel_3 = new JPanel();
		panel_3.setBorder(new EmptyBorder(0, 0, 0, 0));
		panel_3.setBackground(SystemColor.textInactiveText);
		
		JLabel lblHelp = new JLabel("About Us");
		lblHelp.setForeground(Color.WHITE);
		lblHelp.setFont(new Font("Tahoma", Font.PLAIN, 13));
		GroupLayout gl_panel_3 = new GroupLayout(panel_3);
		gl_panel_3.setHorizontalGroup(
			gl_panel_3.createParallelGroup(Alignment.LEADING)
				.addGap(0, 561, Short.MAX_VALUE)
				.addGroup(gl_panel_3.createSequentialGroup()
					.addContainerGap()
					.addComponent(lblHelp, GroupLayout.PREFERRED_SIZE, 143, GroupLayout.PREFERRED_SIZE)
					.addContainerGap(408, Short.MAX_VALUE))
		);
		gl_panel_3.setVerticalGroup(
			gl_panel_3.createParallelGroup(Alignment.LEADING)
				.addGap(0, 34, Short.MAX_VALUE)
				.addGroup(gl_panel_3.createSequentialGroup()
					.addContainerGap()
					.addComponent(lblHelp, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
					.addContainerGap())
		);
		panel_3.setLayout(gl_panel_3);
		
		JPanel PanLearnMore = new JPanel();
		
		JPanel PanMyEnterprise = new JPanel();
		
		JPanel panel_24 = new JPanel();
		panel_24.setBorder(new EmptyBorder(0, 0, 0, 0));
		panel_24.setBackground(new Color(255, 255, 255));
		GroupLayout gl_card5 = new GroupLayout(card5);
		gl_card5.setHorizontalGroup(
			gl_card5.createParallelGroup(Alignment.LEADING)
				.addComponent(panel_3, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
				.addGroup(gl_card5.createSequentialGroup()
					.addGap(63)
					.addGroup(gl_card5.createParallelGroup(Alignment.TRAILING, false)
						.addComponent(panel_24, Alignment.LEADING, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
						.addGroup(Alignment.LEADING, gl_card5.createSequentialGroup()
							.addComponent(PanLearnMore, GroupLayout.PREFERRED_SIZE, 210, GroupLayout.PREFERRED_SIZE)
							.addGap(18)
							.addComponent(PanMyEnterprise, GroupLayout.PREFERRED_SIZE, 210, GroupLayout.PREFERRED_SIZE)))
					.addGap(505))
		);
		gl_card5.setVerticalGroup(
			gl_card5.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_card5.createSequentialGroup()
					.addComponent(panel_3, GroupLayout.PREFERRED_SIZE, 34, GroupLayout.PREFERRED_SIZE)
					.addGap(18)
					.addComponent(panel_24, GroupLayout.PREFERRED_SIZE, 53, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(gl_card5.createParallelGroup(Alignment.LEADING)
						.addComponent(PanLearnMore, GroupLayout.PREFERRED_SIZE, 41, GroupLayout.PREFERRED_SIZE)
						.addComponent(PanMyEnterprise, GroupLayout.PREFERRED_SIZE, 41, GroupLayout.PREFERRED_SIZE))
					.addContainerGap(21, Short.MAX_VALUE))
		);
		
		JLabel lblNewLabel_16 = new JLabel("<html>Edibul is an excel enabled application developed by the Principal Hako Siraphin for the edition of report cards. To Learn more about us please visit our websites by clicking on the button below;</html>");
		lblNewLabel_16.setFont(new Font("SansSerif", Font.PLAIN, 12));
		GroupLayout gl_panel_24 = new GroupLayout(panel_24);
		gl_panel_24.setHorizontalGroup(
			gl_panel_24.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel_16, GroupLayout.DEFAULT_SIZE, 438, Short.MAX_VALUE)
		);
		gl_panel_24.setVerticalGroup(
			gl_panel_24.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel_16, GroupLayout.DEFAULT_SIZE, 53, Short.MAX_VALUE)
		);
		panel_24.setLayout(gl_panel_24);
		
		JLabel lblMyEnt = new JLabel("new");
		GroupLayout gl_PanMyEnterprise = new GroupLayout(PanMyEnterprise);
		gl_PanMyEnterprise.setHorizontalGroup(
			gl_PanMyEnterprise.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_PanMyEnterprise.createSequentialGroup()
					.addComponent(lblMyEnt, GroupLayout.PREFERRED_SIZE, 40, GroupLayout.PREFERRED_SIZE)
					.addContainerGap(170, Short.MAX_VALUE))
		);
		gl_PanMyEnterprise.setVerticalGroup(
			gl_PanMyEnterprise.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_PanMyEnterprise.createSequentialGroup()
					.addComponent(lblMyEnt, GroupLayout.PREFERRED_SIZE, 41, GroupLayout.PREFERRED_SIZE)
					.addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
		);
		PanMyEnterprise.setLayout(gl_PanMyEnterprise);
		
		JLabel lblLearnMore = new JLabel("new");
		GroupLayout gl_PanLearnMore = new GroupLayout(PanLearnMore);
		gl_PanLearnMore.setHorizontalGroup(
			gl_PanLearnMore.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_PanLearnMore.createSequentialGroup()
					.addComponent(lblLearnMore, GroupLayout.PREFERRED_SIZE, 40, GroupLayout.PREFERRED_SIZE)
					.addContainerGap(170, Short.MAX_VALUE))
		);
		gl_PanLearnMore.setVerticalGroup(
			gl_PanLearnMore.createParallelGroup(Alignment.LEADING)
				.addComponent(lblLearnMore, GroupLayout.DEFAULT_SIZE, 41, Short.MAX_VALUE)
		);
		PanLearnMore.setLayout(gl_PanLearnMore);
		card5.setLayout(gl_card5);
		
		/**.......................................................Upper carts for Main Buttons.........................................................**/
		
		/**.......................................................Lower carts for Main Buttons.........................................................**/
		
		LowCards = new JPanel();
		LowCards.setBorder(new EmptyBorder(0, 0, 0, 0));
		LowCards.setLayout(new CardLayout(0, 0));
		
		Lcard1 = new JPanel();
		Lcard1.setBackground(SystemColor.menu);
		LowCards.add(Lcard1, "name_39824359994712");
		
		JPanel panel_9 = new JPanel();
		
		JPanel panel_10 = new JPanel();
		
		JLabel lblNewLabel = new JLabel("");
		Image imgmainsm3 = new ImageIcon(this.getClass().getResource("/tip.png")).getImage();
		lblNewLabel.setIcon(new ImageIcon(imgmainsm3));
		
		JLabel label_1 = new JLabel("");
		Image imgmainsm4 = new ImageIcon(this.getClass().getResource("/tip.png")).getImage();
		label_1.setIcon(new ImageIcon(imgmainsm4));
		
		JPanel panel_11 = new JPanel();
		
		JLabel label_2 = new JLabel("");
		Image imgmainsm6 = new ImageIcon(this.getClass().getResource("/tip.png")).getImage();
		label_2.setIcon(new ImageIcon(imgmainsm6));
		
		JLabel label_3 = new JLabel("");
		Image imgmainsm7 = new ImageIcon(this.getClass().getResource("/tip.png")).getImage();
		label_3.setIcon(new ImageIcon(imgmainsm7));
		
		JPanel panel_12 = new JPanel();
		
		JLabel lblNewLabel_15 = new JLabel("<html>Email us by clicking on the <b>Yahoo Messengers</b> icon.</html>");
		lblNewLabel_15.setVerticalAlignment(SwingConstants.TOP);
		lblNewLabel_15.setFont(new Font("SansSerif", Font.PLAIN, 11));
		lblNewLabel_15.setForeground(new Color(160, 82, 45));
		GroupLayout gl_panel_12 = new GroupLayout(panel_12);
		gl_panel_12.setHorizontalGroup(
			gl_panel_12.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel_15, GroupLayout.PREFERRED_SIZE, 208, GroupLayout.PREFERRED_SIZE)
		);
		gl_panel_12.setVerticalGroup(
			gl_panel_12.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel_15, GroupLayout.PREFERRED_SIZE, 46, GroupLayout.PREFERRED_SIZE)
		);
		panel_12.setLayout(gl_panel_12);
		
		JLabel lblNewLabel_7 = new JLabel("<html>Click on the <b>Whatsap</b> icon to contact our management team.</html>");
		lblNewLabel_7.setVerticalAlignment(SwingConstants.TOP);
		lblNewLabel_7.setFont(new Font("SansSerif", Font.PLAIN, 11));
		lblNewLabel_7.setForeground(new Color(160, 82, 45));
		GroupLayout gl_panel_11 = new GroupLayout(panel_11);
		gl_panel_11.setHorizontalGroup(
			gl_panel_11.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel_7, GroupLayout.PREFERRED_SIZE, 208, GroupLayout.PREFERRED_SIZE)
		);
		gl_panel_11.setVerticalGroup(
			gl_panel_11.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel_7, GroupLayout.PREFERRED_SIZE, 46, GroupLayout.PREFERRED_SIZE)
		);
		panel_11.setLayout(gl_panel_11);
		
		JLabel lblNewLabel_9 = new JLabel("<html>Click on the <b>Youtube</b> icon to visit our youtube profile page and get some tutorials on th usage of edibul.</html>");
		lblNewLabel_9.setVerticalAlignment(SwingConstants.TOP);
		lblNewLabel_9.setFont(new Font("SansSerif", Font.PLAIN, 11));
		lblNewLabel_9.setForeground(new Color(160, 82, 45));
		GroupLayout gl_panel_10 = new GroupLayout(panel_10);
		gl_panel_10.setHorizontalGroup(
			gl_panel_10.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel_9, GroupLayout.PREFERRED_SIZE, 208, GroupLayout.PREFERRED_SIZE)
		);
		gl_panel_10.setVerticalGroup(
			gl_panel_10.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel_9, GroupLayout.PREFERRED_SIZE, 46, GroupLayout.PREFERRED_SIZE)
		);
		panel_10.setLayout(gl_panel_10);
		
		JLabel lblNewLabel_6 = new JLabel("<html>Click on the <b>Facebook</b> icon to visit our facebook profile.</html>");
		lblNewLabel_6.setVerticalAlignment(SwingConstants.TOP);
		lblNewLabel_6.setFont(new Font("SansSerif", Font.PLAIN, 11));
		lblNewLabel_6.setForeground(new Color(160, 82, 45));
		GroupLayout gl_panel_9 = new GroupLayout(panel_9);
		gl_panel_9.setHorizontalGroup(
			gl_panel_9.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel_6, GroupLayout.PREFERRED_SIZE, 208, GroupLayout.PREFERRED_SIZE)
		);
		gl_panel_9.setVerticalGroup(
			gl_panel_9.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel_6, GroupLayout.PREFERRED_SIZE, 46, GroupLayout.PREFERRED_SIZE)
		);
		panel_9.setLayout(gl_panel_9);
		GroupLayout gl_Lcard1 = new GroupLayout(Lcard1);
		gl_Lcard1.setHorizontalGroup(
			gl_Lcard1.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_Lcard1.createSequentialGroup()
					.addGap(43)
					.addGroup(gl_Lcard1.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_Lcard1.createSequentialGroup()
							.addComponent(lblNewLabel)
							.addGap(14)
							.addComponent(panel_9, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
							.addGap(15)
							.addComponent(label_1)
							.addGap(4)
							.addComponent(panel_10, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_Lcard1.createSequentialGroup()
							.addComponent(label_2)
							.addGap(14)
							.addComponent(panel_11, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
							.addGap(15)
							.addComponent(label_3)
							.addGap(4)
							.addComponent(panel_12, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))))
		);
		gl_Lcard1.setVerticalGroup(
			gl_Lcard1.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_Lcard1.createSequentialGroup()
					.addGap(21)
					.addGroup(gl_Lcard1.createParallelGroup(Alignment.LEADING)
						.addComponent(lblNewLabel, GroupLayout.PREFERRED_SIZE, 27, GroupLayout.PREFERRED_SIZE)
						.addComponent(panel_9, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(label_1, GroupLayout.PREFERRED_SIZE, 27, GroupLayout.PREFERRED_SIZE)
						.addComponent(panel_10, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addGap(6)
					.addGroup(gl_Lcard1.createParallelGroup(Alignment.LEADING)
						.addComponent(label_2, GroupLayout.PREFERRED_SIZE, 27, GroupLayout.PREFERRED_SIZE)
						.addComponent(panel_11, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(label_3, GroupLayout.PREFERRED_SIZE, 27, GroupLayout.PREFERRED_SIZE)
						.addComponent(panel_12, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)))
		);
		Lcard1.setLayout(gl_Lcard1);
		
		Lcard2 = new JPanel();
		Lcard2.setBackground(SystemColor.menu);
		LowCards.add(Lcard2, "name_39824380000804");
		
		JPanel panel_13 = new JPanel();
		
		JPanel panel_14 = new JPanel();
		
		JPanel panel_15 = new JPanel();
		
		JPanel panel_16 = new JPanel();
		
		JLabel label = new JLabel("");
		Image imgmainsj1 = new ImageIcon(this.getClass().getResource("/tip.png")).getImage();
		label.setIcon(new ImageIcon(imgmainsj1));
		
		JLabel label_4 = new JLabel("");
		Image imgmainsj2 = new ImageIcon(this.getClass().getResource("/tip.png")).getImage();
		label_4.setIcon(new ImageIcon(imgmainsj2));
		
		JLabel label_5 = new JLabel("");
		Image imgmainsj3 = new ImageIcon(this.getClass().getResource("/tip.png")).getImage();
		label_5.setIcon(new ImageIcon(imgmainsj3));
		
		JLabel label_6 = new JLabel("");
		Image imgmainsj4 = new ImageIcon(this.getClass().getResource("/tip.png")).getImage();
		label_6.setIcon(new ImageIcon(imgmainsj4));
		GroupLayout gl_Lcard2 = new GroupLayout(Lcard2);
		gl_Lcard2.setHorizontalGroup(
			gl_Lcard2.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_Lcard2.createSequentialGroup()
					.addGap(43)
					.addGroup(gl_Lcard2.createParallelGroup(Alignment.TRAILING)
						.addComponent(label, GroupLayout.PREFERRED_SIZE, 16, GroupLayout.PREFERRED_SIZE)
						.addComponent(label_5, GroupLayout.PREFERRED_SIZE, 16, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGap(14)
					.addGroup(gl_Lcard2.createParallelGroup(Alignment.LEADING)
						.addComponent(panel_13, GroupLayout.PREFERRED_SIZE, 208, GroupLayout.PREFERRED_SIZE)
						.addComponent(panel_15, GroupLayout.PREFERRED_SIZE, 208, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.RELATED, 23, Short.MAX_VALUE)
					.addGroup(gl_Lcard2.createParallelGroup(Alignment.TRAILING)
						.addComponent(label_4, GroupLayout.PREFERRED_SIZE, 16, GroupLayout.PREFERRED_SIZE)
						.addComponent(label_6, GroupLayout.PREFERRED_SIZE, 16, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(gl_Lcard2.createParallelGroup(Alignment.LEADING)
						.addComponent(panel_16, GroupLayout.PREFERRED_SIZE, 208, GroupLayout.PREFERRED_SIZE)
						.addComponent(panel_14, GroupLayout.PREFERRED_SIZE, 208, GroupLayout.PREFERRED_SIZE))
					.addGap(40))
		);
		gl_Lcard2.setVerticalGroup(
			gl_Lcard2.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_Lcard2.createSequentialGroup()
					.addGap(21)
					.addGroup(gl_Lcard2.createParallelGroup(Alignment.LEADING)
						.addComponent(panel_14, GroupLayout.PREFERRED_SIZE, 46, GroupLayout.PREFERRED_SIZE)
						.addComponent(panel_13, GroupLayout.PREFERRED_SIZE, 46, GroupLayout.PREFERRED_SIZE)
						.addComponent(label, GroupLayout.PREFERRED_SIZE, 27, GroupLayout.PREFERRED_SIZE)
						.addComponent(label_4, GroupLayout.PREFERRED_SIZE, 27, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(gl_Lcard2.createParallelGroup(Alignment.LEADING)
						.addComponent(label_6, GroupLayout.PREFERRED_SIZE, 27, GroupLayout.PREFERRED_SIZE)
						.addComponent(label_5, GroupLayout.PREFERRED_SIZE, 27, GroupLayout.PREFERRED_SIZE)
						.addComponent(panel_15, GroupLayout.PREFERRED_SIZE, 46, GroupLayout.PREFERRED_SIZE)
						.addComponent(panel_16, GroupLayout.PREFERRED_SIZE, 46, GroupLayout.PREFERRED_SIZE))
					.addContainerGap(17, Short.MAX_VALUE))
		);
		
		JLabel lblNewLabel_12 = new JLabel("<html>Click on <b>any class</b> to edit it's report cards. </html>");
		lblNewLabel_12.setVerticalAlignment(SwingConstants.TOP);
		lblNewLabel_12.setFont(new Font("SansSerif", Font.PLAIN, 11));
		lblNewLabel_12.setForeground(new Color(160, 82, 45));
		GroupLayout gl_panel_16 = new GroupLayout(panel_16);
		gl_panel_16.setHorizontalGroup(
			gl_panel_16.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel_12, GroupLayout.PREFERRED_SIZE, 208, GroupLayout.PREFERRED_SIZE)
		);
		gl_panel_16.setVerticalGroup(
			gl_panel_16.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel_12, GroupLayout.PREFERRED_SIZE, 46, GroupLayout.PREFERRED_SIZE)
		);
		panel_16.setLayout(gl_panel_16);
		
		JLabel lblNewLabel_11 = new JLabel("<html>Scroll the above list to enter view your created classes. </html>");
		lblNewLabel_11.setVerticalAlignment(SwingConstants.TOP);
		lblNewLabel_11.setFont(new Font("SansSerif", Font.PLAIN, 11));
		lblNewLabel_11.setForeground(new Color(160, 82, 45));
		GroupLayout gl_panel_15 = new GroupLayout(panel_15);
		gl_panel_15.setHorizontalGroup(
			gl_panel_15.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel_11, GroupLayout.PREFERRED_SIZE, 208, GroupLayout.PREFERRED_SIZE)
		);
		gl_panel_15.setVerticalGroup(
			gl_panel_15.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel_11, GroupLayout.PREFERRED_SIZE, 46, GroupLayout.PREFERRED_SIZE)
		);
		panel_15.setLayout(gl_panel_15);
		
		JLabel lblNewLabel_10 = new JLabel("<html>Click on <b>Add a Class</b> to add a new class to your class list. </html>");
		lblNewLabel_10.setVerticalAlignment(SwingConstants.TOP);
		lblNewLabel_10.setFont(new Font("SansSerif", Font.PLAIN, 11));
		lblNewLabel_10.setForeground(new Color(160, 82, 45));
		GroupLayout gl_panel_14 = new GroupLayout(panel_14);
		gl_panel_14.setHorizontalGroup(
			gl_panel_14.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel_10, GroupLayout.PREFERRED_SIZE, 208, GroupLayout.PREFERRED_SIZE)
		);
		gl_panel_14.setVerticalGroup(
			gl_panel_14.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel_10, GroupLayout.PREFERRED_SIZE, 46, GroupLayout.PREFERRED_SIZE)
		);
		panel_14.setLayout(gl_panel_14);
		
		JLabel lblNewLabel_8 = new JLabel("<html>Click on <b>Class Number</b> to precise the number of classes in your institution.</html>");
		lblNewLabel_8.setVerticalAlignment(SwingConstants.TOP);
		lblNewLabel_8.setFont(new Font("SansSerif", Font.PLAIN, 11));
		lblNewLabel_8.setForeground(new Color(160, 82, 45));
		GroupLayout gl_panel_13 = new GroupLayout(panel_13);
		gl_panel_13.setHorizontalGroup(
			gl_panel_13.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel_8, GroupLayout.PREFERRED_SIZE, 208, GroupLayout.PREFERRED_SIZE)
		);
		gl_panel_13.setVerticalGroup(
			gl_panel_13.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel_8, GroupLayout.PREFERRED_SIZE, 46, GroupLayout.PREFERRED_SIZE)
		);
		panel_13.setLayout(gl_panel_13);
		Lcard2.setLayout(gl_Lcard2);
		
		Lcard3 = new JPanel();
		Lcard3.setBackground(SystemColor.menu);
		LowCards.add(Lcard3, "Lcard_3");
		
		JPanel panel_17 = new JPanel();
		
		JPanel panel_18 = new JPanel();
		
		JLabel label_7 = new JLabel("");
		Image imgmainsp1 = new ImageIcon(this.getClass().getResource("/tip.png")).getImage();
		label_7.setIcon(new ImageIcon(imgmainsp1));
		
		JLabel label_8 = new JLabel("");
		Image imgmainsp2 = new ImageIcon(this.getClass().getResource("/tip.png")).getImage();
		label_8.setIcon(new ImageIcon(imgmainsp2));
		
		GroupLayout gl_Lcard3 = new GroupLayout(Lcard3);
		gl_Lcard3.setHorizontalGroup(
			gl_Lcard3.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_Lcard3.createSequentialGroup()
					.addGap(43)
					.addComponent(label_7, GroupLayout.PREFERRED_SIZE, 16, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(panel_17, GroupLayout.PREFERRED_SIZE, 208, GroupLayout.PREFERRED_SIZE)
					.addGap(14)
					.addComponent(label_8, GroupLayout.PREFERRED_SIZE, 16, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(panel_18, GroupLayout.PREFERRED_SIZE, 208, GroupLayout.PREFERRED_SIZE)
					.addContainerGap(54, Short.MAX_VALUE))
		);
		gl_Lcard3.setVerticalGroup(
			gl_Lcard3.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_Lcard3.createSequentialGroup()
					.addGap(21)
					.addGroup(gl_Lcard3.createParallelGroup(Alignment.LEADING)
						.addComponent(label_8, GroupLayout.PREFERRED_SIZE, 27, GroupLayout.PREFERRED_SIZE)
						.addComponent(label_7, GroupLayout.PREFERRED_SIZE, 27, GroupLayout.PREFERRED_SIZE)
						.addComponent(panel_18, GroupLayout.PREFERRED_SIZE, 46, GroupLayout.PREFERRED_SIZE)
						.addComponent(panel_17, GroupLayout.PREFERRED_SIZE, 46, GroupLayout.PREFERRED_SIZE))
					.addContainerGap(65, Short.MAX_VALUE))
		);
		
		JLabel lblNewLabel_14 = new JLabel("<html>Click on <b>School Profile</b> to enter the School's information.</html>");
		lblNewLabel_14.setVerticalAlignment(SwingConstants.TOP);
		lblNewLabel_14.setFont(new Font("SansSerif", Font.PLAIN, 11));
		lblNewLabel_14.setForeground(new Color(160, 82, 45));
		GroupLayout gl_panel_18 = new GroupLayout(panel_18);
		gl_panel_18.setHorizontalGroup(
			gl_panel_18.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel_14, GroupLayout.PREFERRED_SIZE, 208, GroupLayout.PREFERRED_SIZE)
		);
		gl_panel_18.setVerticalGroup(
			gl_panel_18.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel_14, GroupLayout.PREFERRED_SIZE, 46, GroupLayout.PREFERRED_SIZE)
		);
		panel_18.setLayout(gl_panel_18);
		
		JLabel lblNewLabel_13 = new JLabel("<html>Click on <b>User Profile</b> to enter the profile and permission of users.</html>");
		lblNewLabel_13.setVerticalAlignment(SwingConstants.TOP);
		lblNewLabel_13.setFont(new Font("SansSerif", Font.PLAIN, 11));
		lblNewLabel_13.setForeground(new Color(160, 82, 45));
		GroupLayout gl_panel_17 = new GroupLayout(panel_17);
		gl_panel_17.setHorizontalGroup(
			gl_panel_17.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel_13, GroupLayout.PREFERRED_SIZE, 208, GroupLayout.PREFERRED_SIZE)
		);
		gl_panel_17.setVerticalGroup(
			gl_panel_17.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel_13, GroupLayout.PREFERRED_SIZE, 46, GroupLayout.PREFERRED_SIZE)
		);
		panel_17.setLayout(gl_panel_17);
		Lcard3.setLayout(gl_Lcard3);
		
		Lcard4 = new JPanel();
		Lcard4.setBackground(SystemColor.menu);
		LowCards.add(Lcard4, "Lcard_4");
		
		JPanel panel_19 = new JPanel();
		
		JPanel panel_20 = new JPanel();
		
		JPanel panel_21 = new JPanel();
		
		JLabel label_9 = new JLabel("");
		Image imgmainsp8 = new ImageIcon(this.getClass().getResource("/tip.png")).getImage();
		label_9.setIcon(new ImageIcon(imgmainsp8));
		
		
		JLabel label_10 = new JLabel("");
		Image imgmainsp9 = new ImageIcon(this.getClass().getResource("/tip.png")).getImage();
		label_10.setIcon(new ImageIcon(imgmainsp9));
		
		
		JLabel label_11 = new JLabel("");
		Image imgmainsp10 = new ImageIcon(this.getClass().getResource("/tip.png")).getImage();
		label_11.setIcon(new ImageIcon(imgmainsp10));
		GroupLayout gl_Lcard4 = new GroupLayout(Lcard4);
		gl_Lcard4.setHorizontalGroup(
			gl_Lcard4.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_Lcard4.createSequentialGroup()
					.addGap(43)
					.addGroup(gl_Lcard4.createParallelGroup(Alignment.TRAILING)
						.addComponent(label_9, GroupLayout.PREFERRED_SIZE, 16, GroupLayout.PREFERRED_SIZE)
						.addComponent(label_11, GroupLayout.PREFERRED_SIZE, 16, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(gl_Lcard4.createParallelGroup(Alignment.LEADING)
						.addComponent(panel_21, GroupLayout.PREFERRED_SIZE, 208, GroupLayout.PREFERRED_SIZE)
						.addGroup(gl_Lcard4.createSequentialGroup()
							.addComponent(panel_19, GroupLayout.PREFERRED_SIZE, 208, GroupLayout.PREFERRED_SIZE)
							.addGap(14)
							.addComponent(label_10, GroupLayout.PREFERRED_SIZE, 16, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.RELATED)
							.addComponent(panel_20, GroupLayout.PREFERRED_SIZE, 208, GroupLayout.PREFERRED_SIZE)))
					.addGap(39))
		);
		gl_Lcard4.setVerticalGroup(
			gl_Lcard4.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_Lcard4.createSequentialGroup()
					.addGap(21)
					.addGroup(gl_Lcard4.createParallelGroup(Alignment.LEADING)
						.addComponent(panel_20, GroupLayout.PREFERRED_SIZE, 46, GroupLayout.PREFERRED_SIZE)
						.addComponent(label_10, GroupLayout.PREFERRED_SIZE, 27, GroupLayout.PREFERRED_SIZE)
						.addGroup(gl_Lcard4.createSequentialGroup()
							.addGroup(gl_Lcard4.createParallelGroup(Alignment.LEADING)
								.addComponent(panel_19, GroupLayout.PREFERRED_SIZE, 46, GroupLayout.PREFERRED_SIZE)
								.addComponent(label_9, GroupLayout.PREFERRED_SIZE, 27, GroupLayout.PREFERRED_SIZE))
							.addPreferredGap(ComponentPlacement.RELATED)
							.addGroup(gl_Lcard4.createParallelGroup(Alignment.LEADING)
								.addComponent(label_11, GroupLayout.PREFERRED_SIZE, 27, GroupLayout.PREFERRED_SIZE)
								.addComponent(panel_21, GroupLayout.PREFERRED_SIZE, 46, GroupLayout.PREFERRED_SIZE))))
					.addContainerGap(14, Short.MAX_VALUE))
		);
		
		JLabel lblNewLabel_5 = new JLabel("<html>Click on the <b>call</b> button to contact your supplier.</html>");
		lblNewLabel_5.setVerticalAlignment(SwingConstants.TOP);
		lblNewLabel_5.setFont(new Font("SansSerif", Font.PLAIN, 11));
		lblNewLabel_5.setForeground(new Color(160, 82, 45));
		GroupLayout gl_panel_21 = new GroupLayout(panel_21);
		gl_panel_21.setHorizontalGroup(
			gl_panel_21.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel_5, GroupLayout.PREFERRED_SIZE, 208, GroupLayout.PREFERRED_SIZE)
		);
		gl_panel_21.setVerticalGroup(
			gl_panel_21.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel_5, GroupLayout.PREFERRED_SIZE, 46, GroupLayout.PREFERRED_SIZE)
		);
		panel_21.setLayout(gl_panel_21);
		
		JLabel lblNewLabel_4 = new JLabel("<html>Click on <b>Mono User</b> guide to learn to use edibul for single users.                    </html>");
		lblNewLabel_4.setVerticalAlignment(SwingConstants.TOP);
		lblNewLabel_4.setFont(new Font("SansSerif", Font.PLAIN, 11));
		lblNewLabel_4.setForeground(new Color(160, 82, 45));
		GroupLayout gl_panel_20 = new GroupLayout(panel_20);
		gl_panel_20.setHorizontalGroup(
			gl_panel_20.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel_4, GroupLayout.PREFERRED_SIZE, 208, GroupLayout.PREFERRED_SIZE)
		);
		gl_panel_20.setVerticalGroup(
			gl_panel_20.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel_4, GroupLayout.PREFERRED_SIZE, 46, GroupLayout.PREFERRED_SIZE)
		);
		panel_20.setLayout(gl_panel_20);
		
		JLabel lblNewLabel_3 = new JLabel("<html>Click on <b>Multiuser guide</b> to learn how to use edibul for multiusers.</html>");
		lblNewLabel_3.setVerticalAlignment(SwingConstants.TOP);
		lblNewLabel_3.setFont(new Font("SansSerif", Font.PLAIN, 11));
		lblNewLabel_3.setForeground(new Color(160, 82, 45));
		GroupLayout gl_panel_19 = new GroupLayout(panel_19);
		gl_panel_19.setHorizontalGroup(
			gl_panel_19.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel_3, GroupLayout.PREFERRED_SIZE, 208, GroupLayout.PREFERRED_SIZE)
		);
		gl_panel_19.setVerticalGroup(
			gl_panel_19.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel_3, GroupLayout.PREFERRED_SIZE, 46, GroupLayout.PREFERRED_SIZE)
		);
		panel_19.setLayout(gl_panel_19);
		Lcard4.setLayout(gl_Lcard4);
		
		Lcard5 = new JPanel();
		Lcard5.setBackground(SystemColor.menu);
		LowCards.add(Lcard5, "Lcard_5");
		
		JPanel panel_22 = new JPanel();
		
		JPanel panel_23 = new JPanel();
		
		JLabel label_12 = new JLabel("");
		Image imgmainsm9 = new ImageIcon(this.getClass().getResource("/tip.png")).getImage();
		label_12.setIcon(new ImageIcon(imgmainsm9));
		
		JLabel label_13 = new JLabel("");
		Image imgmainsm10 = new ImageIcon(this.getClass().getResource("/tip.png")).getImage();
		label_13.setIcon(new ImageIcon(imgmainsm10));
		GroupLayout gl_Lcard5 = new GroupLayout(Lcard5);
		gl_Lcard5.setHorizontalGroup(
			gl_Lcard5.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_Lcard5.createSequentialGroup()
					.addGap(43)
					.addComponent(label_12, GroupLayout.PREFERRED_SIZE, 16, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(panel_22, GroupLayout.PREFERRED_SIZE, 208, GroupLayout.PREFERRED_SIZE)
					.addGap(14)
					.addComponent(label_13, GroupLayout.PREFERRED_SIZE, 16, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(panel_23, GroupLayout.PREFERRED_SIZE, 208, GroupLayout.PREFERRED_SIZE)
					.addContainerGap(38, Short.MAX_VALUE))
		);
		gl_Lcard5.setVerticalGroup(
			gl_Lcard5.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_Lcard5.createSequentialGroup()
					.addGap(21)
					.addGroup(gl_Lcard5.createParallelGroup(Alignment.LEADING)
						.addComponent(label_12, GroupLayout.PREFERRED_SIZE, 27, GroupLayout.PREFERRED_SIZE)
						.addComponent(label_13, GroupLayout.PREFERRED_SIZE, 27, GroupLayout.PREFERRED_SIZE)
						.addComponent(panel_23, GroupLayout.PREFERRED_SIZE, 46, GroupLayout.PREFERRED_SIZE)
						.addComponent(panel_22, GroupLayout.PREFERRED_SIZE, 46, GroupLayout.PREFERRED_SIZE))
					.addContainerGap(63, Short.MAX_VALUE))
		);
		
		JLabel lblNewLabel_2 = new JLabel("<html>Click on <b>About J Enterprises</b> to know more about Jordi enterprises and hire us for you works.</html>");
		lblNewLabel_2.setVerticalAlignment(SwingConstants.TOP);
		lblNewLabel_2.setFont(new Font("SansSerif", Font.PLAIN, 11));
		lblNewLabel_2.setForeground(new Color(160, 82, 45));
		GroupLayout gl_panel_23 = new GroupLayout(panel_23);
		gl_panel_23.setHorizontalGroup(
			gl_panel_23.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel_2, GroupLayout.PREFERRED_SIZE, 208, GroupLayout.PREFERRED_SIZE)
		);
		gl_panel_23.setVerticalGroup(
			gl_panel_23.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel_2, GroupLayout.PREFERRED_SIZE, 46, GroupLayout.PREFERRED_SIZE)
		);
		panel_23.setLayout(gl_panel_23);
		
		JLabel lblNewLabel_1 = new JLabel("<html>Click on <b>About Edibul</b> to learn more about edibul from our websites.</html>");
		lblNewLabel_1.setVerticalAlignment(SwingConstants.TOP);
		lblNewLabel_1.setFont(new Font("SansSerif", Font.PLAIN, 11));
		lblNewLabel_1.setForeground(new Color(139, 69, 19));
		GroupLayout gl_panel_22 = new GroupLayout(panel_22);
		gl_panel_22.setHorizontalGroup(
			gl_panel_22.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel_1, GroupLayout.PREFERRED_SIZE, 208, GroupLayout.PREFERRED_SIZE)
		);
		gl_panel_22.setVerticalGroup(
			gl_panel_22.createParallelGroup(Alignment.LEADING)
				.addComponent(lblNewLabel_1, GroupLayout.PREFERRED_SIZE, 46, GroupLayout.PREFERRED_SIZE)
		);
		panel_22.setLayout(gl_panel_22);
		Lcard5.setLayout(gl_Lcard5);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBackground(SystemColor.menu);
		GroupLayout groupLayout = new GroupLayout(frmEdibul.getContentPane());
		groupLayout.setHorizontalGroup(
			groupLayout.createParallelGroup(Alignment.LEADING)
				.addGroup(groupLayout.createSequentialGroup()
					.addComponent(panel, GroupLayout.PREFERRED_SIZE, 140, GroupLayout.PREFERRED_SIZE)
					.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
						.addComponent(cards, GroupLayout.PREFERRED_SIZE, 561, Short.MAX_VALUE)
						.addComponent(LowCards, GroupLayout.PREFERRED_SIZE, 561, Short.MAX_VALUE)))
				.addComponent(panel_1, GroupLayout.DEFAULT_SIZE, 701, Short.MAX_VALUE)
		);
		groupLayout.setVerticalGroup(
			groupLayout.createParallelGroup(Alignment.LEADING)
				.addGroup(groupLayout.createSequentialGroup()
					.addComponent(panel_1, GroupLayout.PREFERRED_SIZE, 31, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGap(0)
					.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
						.addComponent(panel, GroupLayout.DEFAULT_SIZE, 301, Short.MAX_VALUE)
						.addGroup(groupLayout.createSequentialGroup()
							.addComponent(cards, GroupLayout.PREFERRED_SIZE, 170, Short.MAX_VALUE)
							.addPreferredGap(ComponentPlacement.RELATED)
							.addGap(0)
							.addComponent(LowCards, GroupLayout.PREFERRED_SIZE, 131, Short.MAX_VALUE))))
		);
		GroupLayout gl_panel_1 = new GroupLayout(panel_1);
		gl_panel_1.setHorizontalGroup(
			gl_panel_1.createParallelGroup(Alignment.LEADING)
				.addGap(0, 701, Short.MAX_VALUE)
		);
		gl_panel_1.setVerticalGroup(
			gl_panel_1.createParallelGroup(Alignment.LEADING)
				.addGap(0, 31, Short.MAX_VALUE)
		);
		Image imgmaim = new ImageIcon(this.getClass().getResource("/icon1.png")).getImage();
		panel_1.setLayout(gl_panel_1);
		frmEdibul.getContentPane().setLayout(groupLayout);
		
		/**..............................................................Layout Setter.................................................................**/
		
		/**......................................................Dialogue box for New class button.....................................................**/
		
		NewClass = new JDialog(frmEdibul, "New_Class", true);
		NewClass.setBounds(320, 250, 290, 170);
		NewClass.setResizable(false);
		
				
		JPanel mainGui = new JPanel();
		mainGui.setBorder(new EmptyBorder(0, 0, 0, 0));
	    mainGui.setLayout(null);
	    
	    JTextField ClassName = new JTextField();
	    ClassName.setBounds(80, 20, 180, 30);
	    
	    JTextField StdNum    = new JTextField();
	    StdNum.setBounds(80, 55, 180, 30);
	    
	    mainGui.add(ClassName);
	    mainGui.add(StdNum);

	    JButton close = new JButton("Close");
	    close.setBounds(80, 95, 75, 20);
	    close.addActionListener(e->NewClass.setVisible(false));
	    
	    JButton Okay = new JButton("OK");
	    Okay.setBounds(165, 95, 75, 20);

	    mainGui.add(close);
	    mainGui.add(Okay);
	    
	    JLabel ClsNameLabel = new JLabel();
	    ClsNameLabel.setText("Class Name");
	    ClsNameLabel.setBounds(10, 20, 65, 30);
	    
	    JLabel NumOfStd = new JLabel();
	    NumOfStd.setText("Student Number");
	    NumOfStd.setBounds(10, 55, 65, 30);
	    
	    mainGui.add(ClsNameLabel);
	    mainGui.add(NumOfStd);
	    
	    NewClass.setContentPane(mainGui);
	    
	    
	    /**......................................................Dialogue box for New class button.....................................................**/
	    
	    
	}
}
