
package sql;

import interfaces.DAOBooks;
import Utils.ApiClient;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.List;
import models.Books;

public class DAOBooksApiImpl implements DAOBooks {

    private final ApiClient api;
    private final Gson gson = new Gson();

    public DAOBooksApiImpl(ApiClient api) {
        this.api = api;
    }

    public List<Object> listar() throws Exception {
        String json = api.get("/libros");
        Type listType = new TypeToken<List<Object>>(){}.getType();
        return gson.fromJson(json, listType);
    }

    public Object obtenerPorId(int id) throws Exception {
        String json = api.get("/libros/" + id);
        return gson.fromJson(json, Object.class);
    }

    public Object crear(Object libro) throws Exception {
        String body = gson.toJson(libro);
        String resp = api.post("/libros", body);
        return gson.fromJson(resp, Object.class);
    }

    public Object actualizar(int id, Object libro) throws Exception {
        String body = gson.toJson(libro);
        String resp = api.put("/libros/" + id, body);
        return gson.fromJson(resp, Object.class);
    }

    @Override
    public void eliminar(int id) throws Exception {
        api.delete("/libros/" + id);
    }

    @Override
    public void registrar(Books book) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void modificar(Books book) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Books> listar(String title) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Books getBookById(int bookId) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}