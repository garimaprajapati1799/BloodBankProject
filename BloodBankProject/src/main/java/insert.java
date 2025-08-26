

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.BloodDonorRegisterationDao;
import com.pojo.Donordetails;

/**
 * Servlet implementation class insert
 */
@WebServlet("/insert")
public class insert extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public insert() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Donordetails d = new Donordetails();
			d.setDonorName(request.getParameter("donorName"));
			d.setAge(Integer.parseInt(request.getParameter("age")));
			d.setDonorMob(request.getParameter("donorMob"));
			d.setDonorBloodGroup(request.getParameter("donorBloodGroup"));
			d.setdMail(request.getParameter("dMail"));
			d.setDateOfRegiteration(request.getParameter("dateOfRegiteration"));
			d.setPassword(request.getParameter("passsword"));
			BloodDonorRegisterationDao.saveDonorsDetails(d);
			List<Donordetails> dl= BloodDonorRegisterationDao.allData();
			request.setAttribute("list", dl);
			RequestDispatcher rs = request.getRequestDispatcher("view.jsp");
			rs.forward(request, response);
			
		
		
	}

	
}
