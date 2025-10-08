
package sql;

import adminviews.adminlogin;
import interfaces.DAOBooks;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import models.Books;

public class DAOBooksImpl extends adminlogin implements DAOBooks{
    
    @Override
    public void registrar(Books book) throws Exception {
        try {
            this.conectar();
            PreparedStatement st = this.cx.prepareStatement("INSERT INTO libros (title, date, author, category, edit, lang, pages, description, stock, available) VALUES(?,?,?,?,?,?,?,?,?,?);");
            st.setString(1, book.getTitle());
            st.setString(2, book.getDate());
            st.setString(3, book.getAuthor());
            st.setString(4, book.getCategory());
            st.setString(5, book.getEdit());
            st.setString(6, book.getLang());
            st.setString(7, book.getPages());
            st.setString(8, book.getDescription());
            st.setInt(9, book.getStock());
            st.setInt(10, book.getAvailable());
            st.executeUpdate();
            st.close();
        }catch(SQLException e){
            throw e;
        }finally{
            this.desconectar();
        }
    }

    @Override
    public void modificar(Books book) throws Exception {
        try {
            this.conectar();
            PreparedStatement st = this.cx.prepareStatement("UPDATE libros SET title = ?, date = ?, author = ?, category = ?, edit = ?, lang = ?, pages = ?, description = ?, stock = ?, available = ? WHERE id = ?");
            st.setString(1, book.getTitle());
            st.setString(2, book.getDate());
            st.setString(3, book.getAuthor());
            st.setString(4, book.getCategory());
            st.setString(5, book.getEdit());
            st.setString(6, book.getLang());
            st.setString(7, book.getPages());
            st.setString(8, book.getDescription());
            st.setInt(9, book.getStock());
            st.setInt(10, book.getAvailable());
            st.setInt(11, book.getId());
            st.executeUpdate();
            st.close();
        }catch(SQLException e){
            throw e;
        }finally{
            this.desconectar();
        }
    }

    @Override
    public void eliminar(int bookId) throws Exception {
        try {
            this.conectar();
            PreparedStatement st = this.cx.prepareStatement("DELETE FROM libros WHERE id = ?;");
            st.setInt(1, bookId);
            st.executeUpdate();
            st.close();
        }catch(SQLException e){
            throw e;
        }finally{
            this.desconectar();
        }
    }

    @Override
    public List<Books> listar(String title) throws Exception {
        List<Books> lista = null;
        try {
            this.conectar();
            String Query = title.isEmpty() ? "SELECT * FROM libros;" : "SELECT * FROM libros WHERE title LIKE '%" + title + "%';";
            PreparedStatement st = this.cx.prepareStatement(Query);
            
            lista = new ArrayList();
            ResultSet rs = st.executeQuery();
            while(rs.next()) {
                Books book = new Books();
                book.setId(rs.getInt("id"));
                book.setTitle(rs.getString("title"));
                book.setDate(rs.getString("date"));
                book.setAuthor(rs.getString("author"));
                book.setCategory(rs.getString("category"));
                book.setEdit(rs.getString("edit"));
                book.setLang(rs.getString("lang"));
                book.setPages(rs.getString("pages"));
                book.setDescription(rs.getString("description"));
                book.setStock(rs.getInt("stock"));
                book.setAvailable(rs.getInt("available"));
                lista.add(book);
            }
            rs.close();
            st.close();
        }catch (SQLException e){
            throw e;
        }finally {
            this.desconectar();
        }
        return lista;
    }

    @Override
    public Books getBookById(int bookId) throws Exception {
        Books book = null;
        
        try {
            this.conectar();
            PreparedStatement st = this.cx.prepareStatement("SELECT * FROM libros WHERE id = ? LIMIT 1;");
            st.setInt(1, bookId);
            
            ResultSet rs = st.executeQuery();
            while(rs.next()) {
                book = new Books();
                book.setId(rs.getInt("id"));
                book.setTitle(rs.getString("title"));
                book.setDate(rs.getString("date"));
                book.setAuthor(rs.getString("author"));
                book.setCategory(rs.getString("category"));
                book.setEdit(rs.getString("edit"));
                book.setLang(rs.getString("lang"));
                book.setPages(rs.getString("pages"));
                book.setDescription(rs.getString("description"));
                book.setStock(rs.getInt("stock"));
                book.setAvailable(rs.getInt("available"));
            }
            rs.close();
            st.close();
        } catch(Exception e) {
            throw e;
        } finally {
            this.desconectar();
        }
        return book;
    }

}
