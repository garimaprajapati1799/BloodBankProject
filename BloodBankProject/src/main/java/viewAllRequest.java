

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
 * Servlet implementation class viewAllRequest
 */
@WebServlet("/viewAllRequest")
public class viewAllRequest extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public viewAllRequest() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		List<Raiserequestpojo> list = BloodDonorRegisterationDao.viewAllRaiseRequest(Integer.parseInt(request.getParameter("uid")));
		request.setAttribute("list2", list);
		request.setAttribute("uid",Integer.parseInt(request.getParameter("uid")));
		request.setAttribute("d", BloodDonorRegisterationDao.fetchById(Integer.parseInt(request.getParameter("uid"))));
		RequestDispatcher rs = request.getRequestDispatcher("viewAllRequestRaised.jsp");
		rs.forward(request, response);
	}


}
