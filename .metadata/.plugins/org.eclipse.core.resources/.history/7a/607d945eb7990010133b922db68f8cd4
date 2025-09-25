package vn.iotstart.services.impl;

import java.sql.Date;


import vn.iotstart.dao.impl.*;
import vn.iotstart.models.UserModel;
import vn.iotstart.services.IUserService;

public class UserServiceImpl implements IUserService {
	UserDaoImpl userDao = new UserDaoImpl();

	@Override
	public void insert(UserModel user) {
		userDao.insert(user);	
	}

	@Override
	public boolean register(String username,String email,String fullname,String password, String phone) {
		if(userDao.checkExistEmail(email)|| userDao.checkExistPhone(phone)|| userDao.checkExistUsername(username)) {
			return false;
		}
		Date createdate = new Date(System.currentTimeMillis());
		userDao.insert(new UserModel(username,email,password,fullname,null,3,phone,createdate));
		
		return true;
		
	}

	@Override
	public boolean checkExistEmail(String email) {
		
		return userDao.checkExistEmail(email);
	}

	@Override
	public boolean checkExistUsername(String username) {
		
		return userDao.checkExistUsername(username);
	}

	@Override
	public boolean checkExistPhone(String phone) {
		
		return userDao.checkExistPhone(phone);
	}

	@Override
	public UserModel login(String username, String password) {
		UserModel user = this.getbyusername(username);
		if (user != null && password.equals(user.getPassword())) {
			return user;
			}
		return null;
	}

	@Override
	public UserModel getbyusername(String username) {
		return userDao.get_user(username);
		
	}

	@Override
	public void resetPassword(String username, String password) {
		userDao.updatePassword(username, password);
	}

}
