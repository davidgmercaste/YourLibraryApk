
package sql;

import interfaces.DAOLendings;
import Utils.ApiClient;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Map;
import models.Books;
import models.Users;
import models.lendings;

public class DAOLendingsApiImpl implements DAOLendings {

    private final ApiClient api;
    private final Gson gson = new Gson();

    public DAOLendingsApiImpl(ApiClient api) {
        this.api = api;
    }

    public Object crear(Object prestamo) throws Exception {
        String body = gson.toJson(prestamo);
        String resp = api.post("/reporte", body);
        return gson.fromJson(resp, Object.class);
    }

    public void eliminar(int id) throws Exception {
        api.delete("/reporte/" + id);
    }

    public Object obtenerPorId(int id) throws Exception {
        String json = api.get("/reporte/" + id);
        return gson.fromJson(json, Object.class);
    }

    @Override
    public java.util.List<lendings> listar() throws Exception {
        String json = api.get("/reporte");
        java.lang.reflect.Type listType = new com.google.gson.reflect.TypeToken<java.util.List<Object>>(){}.getType();
        return gson.fromJson(json, listType);
    }

    @Override
    public void registrar(lendings lending) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void modificar(lendings lending) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public lendings getLending(Users user, Books book) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}