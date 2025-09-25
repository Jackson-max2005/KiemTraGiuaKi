package vn.iotstart.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import vn.iotstart.configs.DBConnectSQLServer;
import vn.iotstart.dao.IBookDao;
import vn.iotstart.models.BookModel;

public class BookDaoImpl extends DBConnectSQLServer implements IBookDao {

	public Connection conn = null;
	public PreparedStatement ps = null;
	public ResultSet rs = null;

	@Override
	public List<BookModel> findAll() {
		String sql = "select * from books ";
		List<BookModel> list_book = new ArrayList<>();
		try {
			conn = super.getConnection();
			ps = conn.prepareStatement(sql);
			rs = ps.executeQuery();
			while (rs.next()) {
				BookModel book = new BookModel();
				book.setBookid(rs.getInt("bookid"));
				book.setIsbn(rs.getInt("isbn"));
				book.setTitle(rs.getString("title"));
				book.setPublisher(rs.getString("publisher"));
				book.setPrice(rs.getDouble("price"));
				book.setDescription(rs.getString("description"));
				book.setPublish_date(rs.getDate("publish_date"));
				book.setCover_image(rs.getString("cover_image"));
				book.setQuantity(rs.getInt("quantity"));
				list_book.add(book);

			}
			conn.close();
			ps.close();
			rs.close();
			return list_book;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public BookModel findById(int id) {
		String sql = "Select * from books where bookid = ? ";
		try {
			conn = super.getConnection();
			ps = conn.prepareStatement(sql);
			ps.setInt(1, id);
			rs = ps.executeQuery();
			BookModel book = new BookModel();
			while (rs.next()) {
				book.setBookid(rs.getInt("bookid"));
				book.setIsbn(rs.getInt("isbn"));
				book.setTitle(rs.getString("title"));
				book.setPublisher(rs.getString("publisher"));
				book.setPrice(rs.getDouble("price"));
				book.setDescription(rs.getString("description"));
				book.setPublish_date(rs.getDate("publish_date"));
				book.setCover_image(rs.getString("cover_image"));
				book.setQuantity(rs.getInt("quantity"));
			}
			conn.close();
			ps.close();
			rs.close();
			return book;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public void insert(BookModel book) {
		String sql = "Insert into books (isbn,title,publisher,price,description,publish_date,cover_image,quantity)  values (?,?,?,?,?,?,?,?)";
		try {
			conn=super.getConnection();
			ps=conn.prepareStatement(sql);
			ps.setInt(1, book.getIsbn() );
			ps.setString(2, book.getTitle());
			ps.setString(3, book.getPublisher());
			ps.setDouble(4, book.getPrice());
			ps.setString(5, book.getDescription());
			ps.setDate(6, book.getPublish_date());
			ps.setString(7, book.getCover_image());
			ps.setInt(8, book.getQuantity());
			
			ps.executeUpdate();
			ps.close();
			conn.close();
		}catch(Exception e) {
			e.printStackTrace();
		}

	}

	@Override
	public void update(BookModel book) {
		String sql = "UPDATE books SET isbn = ?, title = ?, publisher = ? price = ? description = ? publish_date = ? cover_image = ? quantity = ?  WHERE bookid = ?";
		try {
		    conn = super.getConnection();
		    ps = conn.prepareStatement(sql);
		    ps.setInt(1, book.getIsbn() );
			ps.setString(2, book.getTitle());
			ps.setString(3, book.getPublisher());
			ps.setDouble(4, book.getPrice());
			ps.setString(5, book.getDescription());
			ps.setDate(6, book.getPublish_date());
			ps.setString(7, book.getCover_image());
			ps.setInt(8, book.getQuantity());
		    ps.executeUpdate();
		    ps.close();
		    conn.close();
		} catch (Exception e) {
		    e.printStackTrace();
		}

	}

	@Override
	public void delete(int id) {
		String sql = "delete from books where bookid = ?";
		try {
			conn= super.getConnection();
			ps=conn.prepareStatement(sql);
			ps.setInt(1, id);
			ps.executeUpdate();
			ps.close();
			conn.close();
					
		}catch(Exception e ) {
			e.printStackTrace();
		}

	}

	@Override
	public List<BookModel> findName(String keyword) {
		String sql = "Select * from categories where categoryname like ? ";
		List<BookModel> list_book = new ArrayList<>();
		try {
			conn=super.getConnection();
			ps=conn.prepareStatement(sql);
			ps.setString(1, keyword);
			rs= ps.executeQuery();
			while(rs.next()) {
				BookModel book = new BookModel();
				
				book.setBookid(rs.getInt("bookid"));
				book.setIsbn(rs.getInt("isbn"));
				book.setTitle(rs.getString("title"));
				book.setPublisher(rs.getString("publisher"));
				book.setPrice(rs.getDouble("price"));
				book.setDescription(rs.getString("description"));
				book.setPublish_date(rs.getDate("publish_date"));
				book.setCover_image(rs.getString("cover_image"));
				book.setQuantity(rs.getInt("quantity"));
				list_book.add(book);
				
			}
			conn.close();
			ps.close();
			rs.close();
			return list_book;
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;	}

}
