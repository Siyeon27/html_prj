package day1118;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * 서블렛은 최초 접속자에 의해 객체가 하나만 생성(init)되고, 요청처리 method(doGet, doPost, service)
 * 가 모든 접속자에게 여러번 호출되고, WAS가 정상종료될 때 destroy가 호출된다
 */
@WebServlet("/LifeCycle")
public class LifeCycle extends HttpServlet {
	
	@Override
	public void init() {
		System.out.println("최초 접속자에 의해 한 번만 호출");
	}//init
	
	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("doGet, doPost, service 모든 접속자에 의해 여러번 호출되는 method");
		System.out.println(request.getRemoteAddr());
	}//service
	
	@Override
	public void destroy() {
		System.out.println("WAS가 정상 종료되면 한 번만 호출");
	}

}
