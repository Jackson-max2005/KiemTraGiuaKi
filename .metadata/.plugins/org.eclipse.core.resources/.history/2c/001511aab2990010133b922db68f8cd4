package vn.iotstart.dao;

import java.util.List;

import vn.iotstart.models.UserModel;

public interface IUserDao {
	List<UserModel> findAll();
	UserModel findbyId(int id);
	void insert(UserModel user);
	boolean checkExistEmail(String email);
	boolean checkExistUsername(String username);
	boolean checkExistPhone(String phone);
	UserModel get_user(String username);
	void updatePassword(String username, String password);
	
	

}
