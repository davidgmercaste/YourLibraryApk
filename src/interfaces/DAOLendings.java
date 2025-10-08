
package interfaces;

import models.lendings;
import java.util.List;
import models.Books;
import models.Users;

public interface DAOLendings {
    public void registrar(lendings lending) throws Exception;
    public void modificar(lendings lending) throws Exception;
    public lendings getLending(Users user, Books book) throws Exception;
    // public void eliminar(Lendings user) throws Exception;
    public List<lendings> listar() throws Exception;
}
