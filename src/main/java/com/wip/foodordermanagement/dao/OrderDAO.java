package com.wip.foodordermanagement.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.wip.foodordermanagement.model.Order;
import com.wip.foodordermanagement.util.DBUtil;

public class OrderDAO {
	
	public int insertOrder(Order order) throws Exception{
		
		Connection con = DBUtil.getConnection();
		String sql= "insert into Orders(CustomerName,OrderDate,Status)values (?,?,?)";
		
		PreparedStatement ps= con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
		
		
		ps.setString(1, order.getCustomerName());
		ps.setString(2, order.getOrderDate());
		ps.setString(3,order. getStatus());
		
		ps.executeUpdate();
		
		ResultSet rs = ps.getGeneratedKeys();
		if(rs.next()) {
			return rs.getInt(1);
		}
		return 0;
	}

}
