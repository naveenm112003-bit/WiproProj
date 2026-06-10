package com.wip.foodordermanagement.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.wip.foodordermanagement.model.OrderItem;
import com.wip.foodordermanagement.util.DBUtil;

public class OrderItemDAO {
	
	public void insertItem(OrderItem item) throws Exception{
		
		Connection con = DBUtil.getConnection();
		String sql= "insert into OrderItems(orderId, itemName,quantity,price)values (?,?,?,?)";
		
		PreparedStatement ps= con.prepareStatement(sql);
		ps.setInt(1, item.getOrderId());
		ps.setString(2,item.getItemName());
		ps.setInt(3, item.getQuantity());
		ps.setDouble(4, item.getPrice());
		
		ps.executeUpdate();
		
		con.close();
	}

}
