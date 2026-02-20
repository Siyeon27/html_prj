package day0916;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.net.UnknownHostException;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.TitledBorder;

@SuppressWarnings("serial")
public class SimpleThreadChatClient extends JFrame implements ActionListener, Runnable {
	
	private JTextArea jtaTalkDisplay;
	private JScrollPane jspJtaTalkDisplay;
	private JTextField jtfTalk;
	
	private Socket client; //서버에 접속하기 위한 소켓: TCP/IP 사용
	private DataInputStream disReadStream; //접속자의 메시지를 읽기 위한 스트림
	private DataOutputStream dosWriteStream; //접속자에게 메시지를 보내기 위한 스트림
	
	public SimpleThreadChatClient() {
		super(":::::::::채팅 클라이언트:::::::::");
		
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
			connectToServer();
		} catch (UnknownHostException e) {
			e.printStackTrace();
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
				} catch (IOException e1) {
					e1.printStackTrace();
				} finally{
					System.exit(0);//JVM에서 동작중인 모든 인스턴스를 종료시킴
				}//end finally
			}//windowClosing
		});
		
		
		jtfTalk.requestFocus();
		
	}//SimpleChatServer
	
	/**
	 * 소켓을 생성하여 서버에 연결하고 대화를 읽거나 보내기 위한 스트림을 생성한다
	 * 메시지를 무한루프로 읽어들리는 일
	 * @throws IOException 
	 * @throws UnknownHostException 
	 */
	public void connectToServer() throws UnknownHostException, IOException {
		String ip = JOptionPane.showInputDialog("서버의 ip 주소를 입력해주세요", "192.168.10.");
		client = new Socket(ip, 50000); //소켓 생성
		disReadStream = new DataInputStream(client.getInputStream());
		dosWriteStream = new DataOutputStream(client.getOutputStream());
		jtaTalkDisplay.setText(ip + " 서버에 접속하였습니다.\n");
		
		//현재 객체와 Thread 클래스를 has a 관계로 설정 후 객체화
		Thread t = new Thread(this);
		//start() -> run()asfd
		t.start();
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		try {
			sendMsg();
		} catch (IOException e1) {
			jtaTalkDisplay.append("대화 상대가 접속중이 아닙니다. \n");
			scrollMove();
			e1.printStackTrace();
		}//end catch
	}//actionPerformed
	
	/**
	 * 메시지 읽기(Thread로 동작): 메시지를 계속 읽어들인다
	 * @throws IOException 
	 */
	@Override
	public void run() {
			try {
				while(true) {
					jtaTalkDisplay.append(disReadStream.readUTF() + "\n");
					scrollMove();
				}
			}catch (IOException e) {
				JOptionPane.showMessageDialog(this, "대화 상대가 접속을 종료하였습니다");
			}
	}//revMsg
	
	/**
	 * 메시지 보내기
	 * @throws IOException 
	 */
	public void sendMsg() throws IOException {
		String msg = "[ 클라이언트시연 ] : " + jtfTalk.getText();
		
		if(dosWriteStream != null) {
			jtaTalkDisplay.append(msg + "\n");
			scrollMove();
			dosWriteStream.writeUTF(msg);
			dosWriteStream.flush();
		}//end if
		
		jtfTalk.setText("");
	}//sendMsg
	
	private void scrollMove() {
		jspJtaTalkDisplay.getVerticalScrollBar().setValue(
				jspJtaTalkDisplay.getVerticalScrollBar().getMaximum());
	}//scrollMove

	public static void main(String[] args) {
		new SimpleThreadChatClient();
	}//main

}//class
