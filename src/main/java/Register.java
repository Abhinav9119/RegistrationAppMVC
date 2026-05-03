

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;


@WebServlet("/Register")
public class Register extends HttpServlet {

	public void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	System.out.println("Starting servlet");
	String uname = request.getParameter("uname");
	String emailId = request.getParameter("email");
	String upassword = request.getParameter("password");
	String ucity = request.getParameter("ucity");
	
	Model model = new Model();
	model.setName(uname);
	model.setEmailId(emailId);
	model.setUcity(ucity);
	model.setUpassword(upassword);
	
	HttpSession session =request.getSession();
	session.setAttribute("name", uname);
	
	int row = model.register();
	
	if (row==0) {
		response.sendRedirect("failure.jsp");
	}
	else {
		response.sendRedirect("success.jsp");
	}
	
	}

}
