package com.wip.foodordermanagement.servlet;

import java.io.IOException;

import com.wip.foodordermanagement.dao.OrderDAO;
import com.wip.foodordermanagement.dao.OrderItemDAO;
import com.wip.foodordermanagement.model.Order;
import com.wip.foodordermanagement.model.OrderItem;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/order")
public class OrderServlet extends HttpServlet {
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res)throws ServletException, IOException{
		try {
			
			String customer= req.getParameter("customer");
			String date= req.getParameter("date");
			String status= req.getParameter("status");
			
			String itemName= req.getParameter("itemName");
			int quantity = Integer.parseInt(req.getParameter("quantity"));
			double price = Double.parseDouble(req.getParameter("price"));
			
			Order order = new Order();
			order.setCustomerName(customer);
			order.setOrderDate(date);
			order.setStatus(status);
			
			OrderDAO dao= new OrderDAO();
			int orderId = dao.insertOrder(order);
			
			OrderItem item= new OrderItem(orderId,itemName,quantity,price);
			
			OrderItemDAO itemDao= new OrderItemDAO();
			itemDao.insertItem(item);
			
			res.getWriter().print("Saved");
			
		} catch(Exception e) {
			e.printStackTrace();
		}
	}

}
