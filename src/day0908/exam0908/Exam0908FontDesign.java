package day0908.exam0908;

import java.awt.Font;
import java.awt.event.ActionListener;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Exam0908FontDesign extends JDialog {
	private JDialog jdFont;
	
	private DefaultComboBoxModel<String> dcbmFont;
	private DefaultComboBoxModel<String> dcbmStyle;
	private DefaultComboBoxModel<String> dcbmSize;
	
	private JComboBox<String> jcbFont;
	private JComboBox<String> jcbStyle;
	private JComboBox<String> jcbSize;
	
	private JLabel jlFontDisplay;
	private JButton jbtnConfirm;
	
	public Exam0908FontDesign(Exam0908Design exd) {
		super(exd, "폰트", true);
		
		jlFontDisplay = new JLabel("LoremIpsum");
		jbtnConfirm = new JButton("확인");
		
		dcbmFont = new DefaultComboBoxModel<String>();
		dcbmStyle = new DefaultComboBoxModel<String>();
		dcbmSize = new DefaultComboBoxModel<String>();
		
		jcbFont = new JComboBox<String>(dcbmFont);
		jcbStyle = new JComboBox<String>(dcbmStyle);
		jcbSize = new JComboBox<String>(dcbmSize);
		
		dcbmFont.addElement("고딕체");
		dcbmFont.addElement("궁서체");
		dcbmFont.addElement("Consolas");
		dcbmFont.addElement("새굴림");
		dcbmFont.addElement("맑은 고딕");
		
		dcbmStyle.addElement("보통");
		dcbmStyle.addElement("기울임");
		dcbmStyle.addElement("굵게");
		dcbmStyle.addElement("굵은 기울임꼴");
		
		dcbmSize.addElement("8");
		dcbmSize.addElement("9");
		dcbmSize.addElement("10");
		dcbmSize.addElement("11");
		dcbmSize.addElement("12");
		dcbmSize.addElement("14");
		dcbmSize.addElement("16");
		dcbmSize.addElement("18");
		
		JPanel jpNorth = new JPanel();
		JPanel jpFont = new JPanel();
		jpNorth.add(jcbFont);
		jpNorth.add(jcbStyle);
		jpNorth.add(jcbSize);
		
		add("Center", jlFontDisplay);
		jpFont.add(jbtnConfirm);
		
		add("North", jpNorth);
		add("South", jpFont);
		
		Exam0908FontEvent exf = new Exam0908FontEvent(exd, this);
		jcbFont.addActionListener(exf);
		jcbStyle.addActionListener(exf);
		jcbSize.addActionListener(exf);
		jbtnConfirm.addActionListener(exf);
		
		setBounds(100, 100, 300, 500);
		setVisible(true);
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
	}

	public JDialog getJdFont() {
		return jdFont;
	}
	public DefaultComboBoxModel<String> getDcbmFont() {
		return dcbmFont;
	}
	public DefaultComboBoxModel<String> getDcbmStyle() {
		return dcbmStyle;
	}
	public DefaultComboBoxModel<String> getDcbmSize() {
		return dcbmSize;
	}
	public JComboBox<String> getJcbFont() {
		return jcbFont;
	}
	public JComboBox<String> getJcbStyle() {
		return jcbStyle;
	}
	public JComboBox<String> getJcbSize() {
		return jcbSize;
	}
	public JLabel getJlFontDisplay() {
		return jlFontDisplay;
	}
	public JButton getJbtnConfirm() {
		return jbtnConfirm;
	}
}
