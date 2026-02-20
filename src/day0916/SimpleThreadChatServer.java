package day0916;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.TitledBorder;

@SuppressWarnings("serial")
public class SimpleThreadChatServer extends JFrame implements ActionListener, Runnable {
	
	private JTextArea jtaTalkDisplay;
	private JScrollPane jspJtaTalkDisplay;
	private JTextField jtfTalk;
	
	private ServerSocket server;
	private Socket client;
	private DataInputStream disReadStream;
	private DataOutputStream dosWriteStream;
	
	public SimpleThreadChatServer() {
		super(":::::::::채팅 서버:::::::::");
		
		jtaTalkDisplay=new JTextArea();
		jspJtaTalkDisplay=new JScrollPane(jtaTalkDisplay);
		jtfTalk=new JTextField();
		
		jtaTalkDisplay.setEditable(false);
		
		jspJtaTalkDisplay.setBorder(new TitledBorder("대화"));
		jtfTalk.setBorder(new TitledBorder("대화입력"));
		
		add("Center",jspJtaTalkDisplay);
		add("South", jtfTalk);
		
		setBounds(100, 100, 400, 600);
//		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setVisible(true);
		//디자인 끝
		
		//서버 실행
		try {
			openServer();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		//이벤트 등록
		jtfTalk.addActionListener(this);
		
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				try {
					if(disReadStream != null) { disReadStream.close(); }
					if(dosWriteStream != null) { dosWriteStream.close(); }
					if(client != null) { client.close(); }
					if(server != null) { server.close(); }
				} catch (IOException e1) {
					e1.printStackTrace();
				} finally{
					System.exit(0);//JVM에서 동작중인 모든 인스턴스를 종료시킴
				}//end finally
			}//windowClosing
		});
		
		jtfTalk.requestFocus();
		
	}//SimpleChatServer
	
	@Override
	public void actionPerformed(ActionEvent e) {
		try {
			sendMsg();
		} catch (IOException e1) {
			JOptionPane.showMessageDialog(this, "대화 상대가 접속 상태가 아닙니다");
			jtaTalkDisplay.append("대화 상대가 접속 중이 아닙니다\n");
			e1.printStackTrace();
		}
	}//actionPerformed
	
	/**
	 * 서버 소켓을 생성하여 포트를 열고 접속자 소켓이 들어오면 메시지를 무한루프로 읽어들이는 코드 실행
	 */
	private void openServer() throws IOException {
		//1. 서버 소켓 생성
		server = new ServerSocket(50000);
		jtaTalkDisplay.setText("서버 가동 중입니다.\n접속자 대기중...\n");
		//3. 접속자 소켓을 받는다
		client = server.accept();
		
		//4. 메시지를 보내고 읽기 위한 스트림을 소켓에서 얻기
		disReadStream = new DataInputStream(client.getInputStream());
		dosWriteStream = new DataOutputStream(client.getOutputStream());
		
//		revMsg();
		//thread로 메시지 읽기를 동시에 실행시켜야된다
		//Thread와 has a 관계를 설정
		Thread t = new Thread(this);
		//start() -> run() 호출
		t.start();
	}//openServer
	
	/**
	 * 메시지 읽기: 대화 상대가 메시지를 몇 건이나 보낼 지 알 수 없지만 읽는 행동은 계속해야한다
	 * 메시지 보내기와 동시에 실행되어야 한다.Thread와 동시동작
	 */
	@Override
	public void run() {
		try {
			while(true) {
				jtaTalkDisplay.append(disReadStream.readUTF() + "\n");
			}
		} catch (IOException e) {
			JOptionPane.showMessageDialog(this, "접속자가 접속을 종료하였습니다");
			scrollMove();
		}
	}//revMsg
	
	/**
	 * 메시지 보내기: JTF에서 이벤트가 발생하면 입력된 메시지를 내 대화창에 올리고, 접속자에게 보냄
	 * @throws IOException 
	 */
	public void sendMsg() throws IOException {
		String sendMsg = "[ 시연 ] : " + jtfTalk.getText();
		if(dosWriteStream != null) {
			jtaTalkDisplay.append(sendMsg + "\n"); //내 대화창에 메시지를 올리고
			scrollMove();
			dosWriteStream.writeUTF(sendMsg);//스트림에 대화를 기록
			dosWriteStream.flush();//스트림에 남아있는 데이터를 목적지 소켓으로 분출한다
		}//end if
		
		jtfTalk.setText("");//대화창 초기화
	}//sendMsg
	
	private void scrollMove() {
		jspJtaTalkDisplay.getVerticalScrollBar().setValue(
				jspJtaTalkDisplay.getVerticalScrollBar().getMaximum());
	}//scrollMove

	public static void main(String[] args) {
		new SimpleThreadChatServer();
	}//main

}//class
