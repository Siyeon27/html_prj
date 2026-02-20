package day0908.exam0908;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Exam0908FontEvent implements ActionListener {
	private Exam0908FontDesign exf;
	private Exam0908Design exd;
	private String font;
	private String style;
	private String size;
	
	public Exam0908FontEvent(Exam0908Design exd, Exam0908FontDesign exf) {
		this.exd = exd;
		this.exf = exf;
	}
	
	@Override
	public void actionPerformed(ActionEvent ae) {
		int idxF = 0;
		int idxSt = 0;
		int idxSi = 0;
		
		idxF = exf.getJcbFont().getSelectedIndex();
		font = exf.getDcbmFont().getElementAt(idxF);
		
		idxSt = exf.getJcbStyle().getSelectedIndex();
		style = exf.getDcbmStyle().getElementAt(idxSt);
		
		idxSi = exf.getJcbSize().getSelectedIndex();
		size = exf.getDcbmSize().getElementAt(idxSi);
		
		if(style.equals("보통")) {
			exf.getJlFontDisplay().setFont(new Font(font, Font.PLAIN, Integer.parseInt(size)));
		} else if(style.equals("기울임")) {
			exf.getJlFontDisplay().setFont(new Font(font, Font.ITALIC, Integer.parseInt(size)));
		} else if(style.equals("굵게")) {
			exf.getJlFontDisplay().setFont(new Font(font, Font.BOLD, Integer.parseInt(size)));
		} else if(style.equals("굵은 기울임꼴")) {
			exf.getJlFontDisplay().setFont(new Font(font, Font.BOLD|Font.ITALIC, Integer.parseInt(size)));
		}
		
		if(ae.getSource() == exf.getJbtnConfirm()) {
			exd.getJtaMemo().setFont(exf.getJlFontDisplay().getFont());
			
			exf.dispose();
		}
	}
	
}
