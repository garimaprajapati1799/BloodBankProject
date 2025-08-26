

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.BloodDonorRegisterationDao;
import com.pojo.Donordetails;
import com.pojo.Loginpojo;

/**
 * Servlet implementation class login
 */
@WebServlet("/login")
public class login extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public login() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Loginpojo lp = new Loginpojo();
		lp.setD_mail(request.getParameter("email"));
		lp.setPswrd(request.getParameter("password"));
		 Donordetails d = BloodDonorRegisterationDao.LoginData(lp);
		if(d!=null) {
			request.setAttribute("d", d);
			RequestDispatcher rs = request.getRequestDispatcher("userDashboard.jsp");
			rs.forward(request, response);
			
		}
		else {
			String message = "Invalid username or password";
			RequestDispatcher rs = request.getRequestDispatcher("login.jsp");
			request.setAttribute("message", message);
			rs.forward(request, response);
		}
		
	}

	

}
