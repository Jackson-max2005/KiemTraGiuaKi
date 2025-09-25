package vn.iotstart.services;

import vn.iotstart.models.UserModel;

public interface IUserService {
	void insert(UserModel user);
	boolean register(String username,String email,String fullname,String password, String phone);
	boolean checkExistEmail(String email);
	boolean checkExistUsername(String username);
	boolean checkExistPhone(String phone);
	UserModel login(String username, String password);
	UserModel getbyusername(String username);
	void resetPassword(String username, String password );

}
