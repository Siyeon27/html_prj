package day1118;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class CallServlet
 */

public class CallServlet extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html;charset=UTF-8");
	   	PrintWriter out=response.getWriter();
	   	
	  	out.println("<!DOCTYPE html>");
	  	out.println("<html>");
	  	out.println("<head>");
		out.println("<title>GET 방식의 요청에 대한 응답</title>");
		out.println("<style type='text/css'>span{ color:#FF0000; font-weight: bold; }</style>");
		out.println("</head>");
	  	out.println("<body>");
	 	out.println("<span>GET 방식의 요청 응답 페이지</span>");
	 	out.println("<a href='javascript:history.back()'>뒤로</a>");
	 	out.println("</body>");
	  	out.println("</html>");
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html;charset=UTF-8");
		PrintWriter out=response.getWriter();
	      
	  	out.println("<!DOCTYPE html>");
	  	out.println("<html>");
	  	out.println("<head>");
		out.println("<title>POST 방식의 요청에 대한 응답</title>");
		out.println("<style type='text/css'>span{ color:#0000FF; font-weight: bold; }</style>");
		out.println("<script type='text/javascript'>");
		out.println("function back(){");
		out.println("	history.back();");
		out.println("}");
		out.println("</script>");
		out.println("</head>");
	  	out.println("<body>");
	 	out.println("<span>POST 방식의 요청 응답 페이지</span>");
	 	out.println("<input type='button' value='뒤로' onclick='back' />");
	 	out.println("</body>");
	  	out.println("</html>");
	}

}
