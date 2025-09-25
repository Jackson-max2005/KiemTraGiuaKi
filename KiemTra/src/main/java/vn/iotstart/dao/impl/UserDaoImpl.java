package vn.iotstart.dao.impl;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import vn.iotstart.configs.DBConnectSQLServer;
import vn.iotstart.dao.IUserDao;

import vn.iotstart.models.UserModel;

public class UserDaoImpl extends DBConnectSQLServer implements IUserDao {
	public Connection conn = null;
	public PreparedStatement ps = null;
	public ResultSet rs = null;

	@Override
	public List<UserModel> findAll() {
		String sql = "select * from [USER] ";
		List<UserModel> list_user = new ArrayList<>();
		try {
			conn = super.getConnection();
			ps = conn.prepareStatement(sql);
			rs = ps.executeQuery();
			while (rs.next()) {
				UserModel user = new UserModel();
				user.setEmail(rs.getString("email"));
				user.setFullname(rs.getString("fullname"));
				user.setPhone(rs.getString("phone"));
				user.setId(rs.getInt("id"));
				user.setPassword(rs.getString("passwd"));
				user.setRoleid(rs.getBoolean("is_admin"));
				user.setLast_login(rs.getDate("last_login"));
				user.setSignup_date(rs.getDate("signup_date"));
				list_user.add(user);	
				
			}
			return list_user;

		} catch (Exception ex) {
			ex.printStackTrace();
		}

		return null;
	}

	@Override
	public UserModel findbyId(int id) {
		String sql = "Select * from [users] where id = ?";
		UserModel user = new UserModel();
		try {
			conn = super.getConnection();
			ps = conn.prepareStatement(sql);
			ps.setInt(1, id);
			rs = ps.executeQuery();
			if (rs.next()) {
				user.setEmail(rs.getString("email"));
				user.setFullname(rs.getString("fullname"));
				user.setPhone(rs.getString("phone"));
				user.setId(rs.getInt("id"));
				user.setPassword(rs.getString("passwd"));
				user.setRoleid(rs.getBoolean("is_admin"));
				user.setLast_login(rs.getDate("last_login"));
				user.setSignup_date(rs.getDate("signup_date"));	
			}
			return user;
		} catch (Exception e) {
			e.printStackTrace();
		}

		return null;
	}

	@Override
	public void insert(UserModel user) {
		String sql = "insert into [users] (email,fullname,phone,passwd,signup_date,last_login,is_admin) values (?,?,?,?,?,?,?,?)";
		try {
			conn = super.getConnection();
			ps = conn.prepareStatement(sql);

			ps.setString(1, user.getEmail());
			ps.setString(2, user.getFullname());
			ps.setString(3, user.getPhone());

			ps.setString(4, user.getPassword());
			ps.setDate(5, user.getSignup_date());
			ps.setDate(6, user.getLast_login());
			ps.setBoolean(7, user.getRoleid());
			
			ps.executeUpdate();

		} catch (Exception ex) {
			ex.printStackTrace();
		}

	}

	public static void main(String[] args) {
		

	}

	@Override
	public boolean checkExistEmail(String email) {
		boolean duplicate = false;
		String query = "select * from [users] where email = ?";
		try {
			conn = super.getConnection();
			ps = conn.prepareStatement(query);
			ps.setString(1, email);
			rs = ps.executeQuery();
			if (rs.next()) {
				duplicate = true;
			}
			ps.close();
			conn.close();
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return duplicate;
	}

	

	@Override
	public boolean checkExistPhone(String phone) {
		boolean duplicate = false;
		String query = "Select * from [users] where phone = ? ";
		try {
			conn = super.getConnection();
			ps = conn.prepareStatement(query);
			rs = ps.executeQuery();
			if (rs.next()) {
				duplicate = true;
			}
			ps.close();
			conn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return duplicate;
	}

	@Override
	public UserModel get_user(String email) {
		String query = "Select * from [USER] where username = ?";
		try {
			conn = super.getConnection();
			ps = conn.prepareStatement(query);
			ps.setString(1, email);
			rs = ps.executeQuery();
			if (rs.next()) {
				UserModel user = new UserModel();
				user.setEmail(rs.getString("email"));
				user.setFullname(rs.getString("fullname"));
				user.setPhone(rs.getString("phone"));
				user.setId(rs.getInt("id"));
				user.setPassword(rs.getString("passwd"));
				user.setRoleid(rs.getBoolean("is_admin"));
				user.setLast_login(rs.getDate("last_login"));
				user.setSignup_date(rs.getDate("signup_date"));	
				return user;
			}
			ps.close();
			conn.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public void updatePassword(String email, String password) {
		String query = "Update [users] set password = ? where email = ?";
		try {
			conn = super.getConnection();
			ps = conn.prepareStatement(query);
			ps.setString(1, password);
			ps.setString(2, email );
			ps.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	

}
