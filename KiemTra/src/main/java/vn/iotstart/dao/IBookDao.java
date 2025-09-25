package vn.iotstart.dao;
import java.util.List;

import vn.iotstart.models.BookModel;

public interface IBookDao {
	List<BookModel> findAll();
	BookModel findById(int id);
	void insert(BookModel book);
	void update(BookModel book);
	void delete(int id);
	List<BookModel> findName(String keyword);

}
