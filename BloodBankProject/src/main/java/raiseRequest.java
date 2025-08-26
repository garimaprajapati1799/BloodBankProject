

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.BloodDonorRegisterationDao;
import com.pojo.Donordetails;
import com.pojo.Raiserequestpojo;

/**
 * Servlet implementation class raiseRequest
 */
@WebServlet("/raiseRequest")
public class raiseRequest extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public raiseRequest() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		Raiserequestpojo r = new Raiserequestpojo();
		r.setUid(Integer.parseInt(request.getParameter("userid")));
		r.setPname(request.getParameter("pname"));
		r.setPmob(request.getParameter("pmobile"));
		r.setBgroup(request.getParameter("Bgroup"));
		r.setpAge(Integer.parseInt( request.getParameter("age")));
		int i = BloodDonorRegisterationDao.saveRaiseData(r);
		if(i>0)
		{
			
			System.out.println("request raised");
		}
		Donordetails d= BloodDonorRegisterationDao.fetchById(Integer.parseInt(request.getParameter("userid")));
		
		
		
//		List<Raiserequestpojo> list1= BloodDonorRegisterationDao.raiseRequestByID(Integer.parseInt(request.getParameter("userid")));
		request.setAttribute("d", d);
		RequestDispatcher rs = request.getRequestDispatcher("userDashboard.jsp");
		rs.forward(request, response);
		
		

	}


}
