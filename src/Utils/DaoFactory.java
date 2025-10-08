
package Utils;

import interfaces.DAOBooks;
import interfaces.DAOUsers;
import interfaces.DAOLendings;
import interfaces.DAOAdmins;
import sql.DAOBooksApiImpl;
import sql.DAOUsersApiImpl;
import sql.DAOLendingsApiImpl;
import sql.DAOAdminsApiImpl;

public class DaoFactory {

    private static ApiClient apiClient;
    private static boolean useApi = true; // cambia a false para usar DAOs locales

    public static void init(String apiBaseUrl, boolean usarApi) {
        apiClient = new ApiClient(apiBaseUrl);
        useApi = usarApi;
    }

    public static DAOBooks getBooksDao() {
        if (useApi) return new DAOBooksApiImpl(apiClient);
        // return new DAOBooksImpl(); // descomenta si tienes implementación JDBC
        throw new UnsupportedOperationException("No JDBC implementation provided");
    }

    public static DAOUsers getUsersDao() {
        if (useApi) return new DAOUsersApiImpl(apiClient);
        // return new DAOUsersImpl();
        throw new UnsupportedOperationException("No JDBC implementation provided");
    }

    public static DAOLendings getLendingsDao() {
        if (useApi) return new DAOLendingsApiImpl(apiClient);
        // return new DAOLendingsImpl();
        throw new UnsupportedOperationException("No JDBC implementation provided");
    }

    public static DAOAdmins getAdminsDao() {
        if (useApi) return new DAOAdminsApiImpl(apiClient);
        // return new DAOAdminsImpl();
        throw new UnsupportedOperationException("No JDBC implementation provided");
    }
}