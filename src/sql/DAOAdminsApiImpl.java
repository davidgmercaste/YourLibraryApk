
package sql;

import interfaces.DAOAdmins;
import Utils.ApiClient;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.List;
import models.Admins;

public class DAOAdminsApiImpl implements DAOAdmins {

    private final ApiClient api;
    private final Gson gson = new Gson();

    public DAOAdminsApiImpl(ApiClient api) {
        this.api = api;
    }

    public List<Admins> listar() throws Exception {
        String json = api.get("/admin");
        Type listType = new TypeToken<List<Object>>(){}.getType();
        return gson.fromJson(json, listType);
    }

    public Object obtenerPorId(int id) throws Exception {
        String json = api.get("/admin/" + id);
        return gson.fromJson(json, Object.class);
    }

    public Object crear(Object admin) throws Exception {
        String body = gson.toJson(admin);
        String resp = api.post("/admin", body);
        return gson.fromJson(resp, Object.class);
    }

    public Object actualizar(int id, Object admin) throws Exception {
        String body = gson.toJson(admin);
        String resp = api.put("/admin/" + id, body);
        return gson.fromJson(resp, Object.class);
    }

    @Override
    public void eliminar(int id) throws Exception {
        api.delete("/admin/" + id);
    }

    @Override
    public void registrar(Admins admin) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void modificar(Admins admin) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Admins> listar(String name) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Admins getAdminById(int adminId) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}