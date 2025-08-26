

import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.BloodDonorRegisterationDao;
import com.pojo.Donordetails;

/**
 * Servlet implementation class update
 */
@WebServlet("/update")
public class update extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public update() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		int id = Integer.parseInt(request.getParameter("dId"));
		Donordetails d = BloodDonorRegisterationDao.fetchById(id);
		request.setAttribute("d",d);
		request.setAttribute("uid", request.getParameter("uid"));
		RequestDispatcher rs = request.getRequestDispatcher("update.jsp");
		rs.forward(request, response);
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Donordetails d = new Donordetails();
		int uid=Integer.parseInt(request.getParameter("uid"));
		int id = Integer.parseInt(request.getParameter("dId"));
		d.setdId(id);
		d.setDonorName(request.getParameter("donorName"));
		d.setDonorMob(request.getParameter("donorMob"));
		d.setdMail(request.getParameter("dMail"));
		d.setDonorBloodGroup(request.getParameter("donorBloodGroup"));
		int age = Integer.parseInt(request.getParameter("age"));
		d.setAge(age);
		d.setDateOfRegiteration(request.getParameter("dateOfRegiteration"));
		BloodDonorRegisterationDao.updateData(d);
		response.sendRedirect("view?uid="+uid);
		
	}

}
