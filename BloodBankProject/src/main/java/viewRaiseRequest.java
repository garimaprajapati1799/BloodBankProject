

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.BloodDonorRegisterationDao;
import com.pojo.Raiserequestpojo;

/**
 * Servlet implementation class viewRaiseRequest
 */
@WebServlet("/viewRaiseRequest")
public class viewRaiseRequest extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public viewRaiseRequest() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		List<Raiserequestpojo> list1= BloodDonorRegisterationDao.raiseRequestByID(Integer.parseInt(request.getParameter("uid")));
		request.setAttribute("list1", list1);
		request.setAttribute("uid",Integer.parseInt(request.getParameter("uid")));
		RequestDispatcher rs = request.getRequestDispatcher("viewRequestByYou.jsp");
		rs.forward(request, response);
	}

	

}
