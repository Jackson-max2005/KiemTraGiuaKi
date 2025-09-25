package vn.iotstart.services;

import vn.iotstart.models.UserModel;

public interface IUserService {
	void insert(UserModel user);
	boolean register(String email,String fullname,String password, String phone);
	boolean checkExistEmail(String email);
	
	boolean checkExistPhone(String phone);
	UserModel login(String email, String password);
	UserModel getbyemail(String email);
	

}
