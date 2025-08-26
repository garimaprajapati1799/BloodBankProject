

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.BloodDonorRegisterationDao;

/**
 * Servlet implementation class deleteRequest
 */
@WebServlet("/deleteRequest")
public class deleteRequest extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public deleteRequest() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 BloodDonorRegisterationDao.deleteRequestData(Integer.parseInt(request.getParameter("id")));
		int uid = Integer.parseInt(request.getParameter("uid"));
			response.sendRedirect("viewRaiseRequest?uid="+uid);
		
		
	}

	
}
