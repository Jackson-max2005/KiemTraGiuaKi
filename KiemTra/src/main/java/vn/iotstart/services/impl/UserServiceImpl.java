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
	public boolean register(String email,String fullname,String password, String phone) {
		if(userDao.checkExistEmail(email)|| userDao.checkExistPhone(phone)) {
			return false;
		}
		Date createdate = new Date(System.currentTimeMillis());
		UserModel user = new UserModel();
		user.setFullname(fullname);
		user.setEmail(email);
		user.setSignup_date(createdate);
		user.setRoleid(false);
		user.setPassword(password);
		user.setPhone(phone);
		userDao.insert(user);
		return true;
		
	}

	@Override
	public boolean checkExistEmail(String email) {
		
		return userDao.checkExistEmail(email);
	}

	

	@Override
	public boolean checkExistPhone(String phone) {
		
		return userDao.checkExistPhone(phone);
	}

	@Override
	public UserModel login(String email, String password) {
		UserModel user = this.getbyemail(email);
		if (user != null && password.equals(user.getPassword())) {
			return user;
			}
		return null;
	}

	@Override
	public UserModel getbyemail(String email) {
		
		return userDao.get_user(email);
	}

}
