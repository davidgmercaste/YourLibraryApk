
package sql;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.List;
import Utils.ApiClient;
import interfaces.DAOUsers; // ajusta
import models.Users; // ajusta

public class DAOUsersApiImpl implements DAOUsers {
    private final ApiClient api;
    private final Gson gson = new Gson();

    public DAOUsersApiImpl(ApiClient api) { this.api = api; }

    public void insertar(Users u) {
        try { api.post("users", gson.toJson(u)); } catch (IOException e) { throw new RuntimeException(e); }
    }

    @Override
    public void modificar(Users u) {
        try { api.put("users/" + u.getId(), gson.toJson(u)); } catch (IOException e) { throw new RuntimeException(e); }
    }

    @Override
    public void eliminar(int id) {
        try { api.delete("users/" + id); } catch (IOException e) { throw new RuntimeException(e); }
    }

    
    public Users obtenerPorId(int id) {
        try {
            String resp = api.get("users/" + id);
            return gson.fromJson(resp, Users.class);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void registrar(Users user) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void sancionar(Users user) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Users> listar(String name) throws Exception {
        try {
            String resp = api.get("users");
            Type t = new TypeToken<List<Users>>(){}.getType();
            return gson.fromJson(resp, t);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Users getUserById(int userId) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}