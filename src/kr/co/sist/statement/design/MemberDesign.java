package kr.co.sist.statement.design;

import java.awt.GridLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;

import kr.co.sist.statement.event.MemberEvent;

public class MemberDesign extends JFrame {
	private MemberLeftPanel mlp;
	private MemberRightPanel mrp;
	private MemberSouthPanel msp;
	
	public MemberDesign() {
		super("회원 관리");
		
		
		JPanel jpCenter = new JPanel();

		mlp = new MemberLeftPanel();
		msp = new MemberSouthPanel();
		mrp = new MemberRightPanel();
		
		MemberEvent me = new MemberEvent(this);
		
		msp.setMemberEvent(me); //South Panel 이벤트 등록
		mrp.setMemberEvent(me); //Right Panel 이벤트 등록
		msp.addEvent();
		
		
		jpCenter.setLayout(new GridLayout(1, 2));
		jpCenter.add(mlp);
		jpCenter.add(mrp);
		
		JPanel jpLeft = new JPanel();
		JPanel jpSouth = new JPanel();
		
		add("Center", jpCenter);
		add("South", msp);
		
		addWindowListener(me);
		setBounds(100, 100, 600, 300);
		setVisible(true);
		
	}//MemberDesign

	public MemberLeftPanel getMlp() { return mlp; }

	public MemberRightPanel getMrp() { return mrp; }

	public MemberSouthPanel getMsp() { return msp; }
	
	
}//class
