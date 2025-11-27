package servlet;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.Customer;
import services.customerService;

/**
 * Servlet implementation class singleDataButton
 */
@WebServlet("/singleDataButton")
public class singleDataButton extends HttpServlet {
	private static final long serialVersionUID = 1L;

    public singleDataButton() {
        super();
        // TODO Auto-generated constructor stub
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
  
		Customer cus= new Customer();
		cus.setEmail(request.getParameter("email"));
		
		customerService service=new  customerService();
		Customer customerDetails = service.singleDataButton(cus);
		RequestDispatcher dispatcher=request.getRequestDispatcher("customer/profile2.jsp");
		request.setAttribute("customer", customerDetails);
		dispatcher.forward(request, response);
	}

}
