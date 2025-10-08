
package Utils;

import sql.*;

public class Config {
    public static final ApiClient API = new ApiClient("http://localhost:8080/api");
    public static final DAOBooksApiImpl DAO_LIBROS = new DAOBooksApiImpl(API);
    public static final DAOUsersApiImpl DAO_USUARIOS = new DAOUsersApiImpl(API);
    public static final DAOAdminsApiImpl DAO_ADMINS = new DAOAdminsApiImpl(API);
    public static final DAOLendingsApiImpl DAO_PRESTAMOS = new DAOLendingsApiImpl(API);
}