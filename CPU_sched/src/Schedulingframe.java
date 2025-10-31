import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import com.formdev.flatlaf.*;
import javax.swing.*;
import com.formdev.flatlaf.FlatClientProperties;

public class Schedulingframe extends JFrame implements ActionListener {
	
	private JPanel homepanel;
	private JButton firstfitbtn, bestfitbtn,  backbtn;	
	private FirstFit firstfitpanel;
	private BestFit bestfitpanel;

	Schedulingframe() {
		setTitle("CPU SCHEDULING");
		setSize(1000, 700);
		getContentPane().setBackground(new Color(0x343434));
		getContentPane().setLayout(null);
		
		welcome();
		add(homepanel);
		CardLayout cardlayout = new CardLayout();
		JPanel mainpanel = new JPanel(cardlayout);
		
		setVisible(true);
		back();
	}
	
	void font(JLabel text) {
		text.setFont(new Font("Segoe UI", Font.BOLD | Font.ITALIC, 48));
		text.setForeground(Color.white);
	}
	
	void btndesign(JButton button) {
		button.setFont(new Font("Segoe UI", Font.BOLD | Font.ITALIC, 18));
		button.putClientProperty(FlatClientProperties.STYLE, "arc: 50");
		button.setForeground(Color.WHITE);
		button.setBorderPainted(false);
		button.setFocusPainted(false);
		button.setContentAreaFilled(true);
		button.setOpaque(true);
		button.addActionListener(this);
	}
	
	void welcome() {
		homepanel = new JPanel(null);
		homepanel.setBounds(50, 60, 880, 550);
		homepanel.setBackground(new Color(0x555555));
		homepanel.putClientProperty(FlatClientProperties.STYLE, "arc: 30");
		
		JLabel m1 = new JLabel("Justine D. Salcedo");
		m1.setBounds(240, 0, 500, 100);		
		font(m1);
		
		JLabel m2 = new JLabel("Aaron John M. De Mesa");
		m2.setBounds(175, 60, 550, 100);		
		font(m2);
		
		JLabel m3 = new JLabel("Paul Jeremy A. Villanueva");
		m3.setBounds(146, 120, 600, 100);		
		font(m3);
		
		JLabel m4 = new JLabel("Jad Rayly Rupert R. Cabiltes");
		m4.setBounds(122, 180, 660, 100);		
		font(m4);
		
		JLabel m5 = new JLabel("Lance Warren C. Vendiola");
		m5.setBounds(145, 240, 600, 100);
		font(m5);
		
		JLabel section = new JLabel("BSIT 2-5   COMSCI 2101");
		section.setBounds(180, 340, 600, 100);
		font(section);
		
		firstfitbtn = new JButton("FIRST FIT");
		firstfitbtn.setBounds (127, 470, 250, 50);
		firstfitbtn.setBackground(new Color(0xFF6B6B));
		btndesign(firstfitbtn);

		bestfitbtn = new JButton("BEST FIT");
		bestfitbtn.setBounds(504, 470, 250, 50);
		bestfitbtn.setBackground(new Color(0x4ECDC4));
		btndesign(bestfitbtn);

		homepanel.add(m5);
		homepanel.add(bestfitbtn);
		homepanel.add(firstfitbtn);
		homepanel.add(section);
		homepanel.add(m4);
		homepanel.add(m3);
		homepanel.add(m2);
		homepanel.add(m1);
	}
	
	void back() {
		backbtn = new JButton("←");
		backbtn.setBounds(15, 15, 100, 30);
		backbtn.setFont(new Font("Roboto", Font.BOLD, 40));
		backbtn.setBorder(null);
		backbtn.setVisible(false);
		backbtn.setContentAreaFilled(false);
		backbtn.addActionListener(this);
		backbtn.setForeground(Color.WHITE);
		
		add(backbtn);
	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == firstfitbtn) {
			homepanel.setVisible(false);
			firstfitpanel = new FirstFit(this);
			backbtn.setVisible(true);
		}
		
		if (e.getSource() == bestfitbtn) { 
			homepanel.setVisible(false);
			bestfitpanel = new BestFit(this);
			backbtn.setVisible(true);
		}
		
		if (e.getSource() == backbtn) {
			homepanel.setVisible(true);
			backbtn.setVisible(false);
			 if (firstfitpanel != null) {
				 remove(firstfitpanel.firstfitpanel);
			 }		 
			 if (bestfitpanel != null) {
				 remove(bestfitpanel.bestfitpanel);
		      }
		}
		
	}
}
