//package ServletFilters.WEB-INF.src;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

//import javax.servlet.Filter;
import jakarta.servlet.Filter;

//import javax.servlet.FilterChain;
import jakarta.servlet.FilterChain;

//import javax.servlet.FilterConfig;
import jakarta.servlet.FilterConfig;

//import javax.servlet.ServletException;
import jakarta.servlet.ServletException;

//import javax.servlet.ServletRequest;
import jakarta.servlet.ServletRequest;

//import javax.servlet.ServletResponse;
import jakarta.servlet.ServletResponse;

//import javax.servlet.UnavailableException;
import jakarta.servlet.UnavailableException;

public class FiltroBaseDatos implements Filter {

    private Connection conn = null;

    @Override
    public void init(FilterConfig fc) throws ServletException {
        // Abrimos la conexion a la base de datos y la guardamos en el contexto de la
        // aplicacion
        conn = (Connection) fc.getServletContext().getAttribute("conn");
        if (conn == null) {
            /*
             * La conexión no está disponible aún, arrojamos una excepción indicando
             * que queremos esperar 5 segundos
             */
            throw new UnavailableException("Conexión a la base de datos no disponible", 5);
        }
    }

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        try {
            if (conn.isClosed()) {
                throw new UnavailableException("No hay conexion a la base de datos");
            }
        } catch (SQLException e) {
            throw new ServletException("Error al comprobar la conexion a la base de datos", e);
        }
        req.setAttribute("conexión", conn);
        chain.doFilter(req, res);
    }

    @Override
    public void destroy() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
